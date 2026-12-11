package com.alatka.messages.core.context;

import com.alatka.messages.core.support.Constant;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/**
 * 报文/报文域定义 Context，维护 {@link MessageDefinitionSnapshot}，保证其原子发布（写一致）及使用一致性（读一致）。<br>
 * 配置在线刷新默认保证写一致性（refresh() 同步调用实现），但不保证读写一致性；如需在线刷新读写一致性，需要做一下配置：<br>
 * 1. {@link Constant#REFRESH_CONSISTENCY_ENABLED} 设置为 true（默认 false）<br>
 * 2. 解析报文处理结束时调用{@link #clear()}方法
 * <pre>
 *     try {
 *         MessageHolder messageHolder = messageBuilder.unpack(hex);
 *         // 其他操作...
 *         byte[] bytes = messageBuilder.pack(messageHolder);
 *         // 其他操作...
 *     } finally {
 *         MessageDefinitionContext.getInstance().clear();
 *     }
 * </pre>
 *
 * @author ybliu
 */
public class MessageDefinitionContext {

    private final AtomicReference<SnapshotHolder> holderRef = new AtomicReference<>(new SnapshotHolder(null, null));

    private final ThreadLocal<MessageDefinitionSnapshot> threadLocal = new ThreadLocal<>();

    private final boolean refreshConsistencyEnabled = Boolean.getBoolean(Constant.REFRESH_CONSISTENCY_ENABLED);

    private MessageDefinitionContext() {
    }

    /**
     * 原子发布 {@link MessageDefinitionSnapshot}
     */
    public void setSnapshot(MessageDefinitionSnapshot snapshot) {
        holderRef.updateAndGet(old -> new SnapshotHolder(snapshot, old.current));
    }

    /**
     * 使用 {@link ThreadLocal} 定义 {@link MessageDefinitionSnapshot} 的生命周期为当前线程，写一致性内部实现
     */
    public MessageDefinitionSnapshot getSnapshot() {
        if (refreshConsistencyEnabled) {
            if (threadLocal.get() == null) {
                threadLocal.set(holderRef.get().current);
            }
            return threadLocal.get();
        }
        return holderRef.get().current;
    }

    public void clear() {
        if (refreshConsistencyEnabled) {
            this.threadLocal.remove();
        }
    }

    /**
     * 版本切换，用于发布异常时的回退场景
     */
    public void toggle() {
        holderRef.updateAndGet(old -> {
            if (old.previous == null) {
                throw new IllegalStateException("不存在可回退的规则版本");
            }
            return new SnapshotHolder(old.previous, old.current);
        });
    }

    private class SnapshotHolder {

        private final MessageDefinitionSnapshot current;
        private final MessageDefinitionSnapshot previous;

        private SnapshotHolder(MessageDefinitionSnapshot current, MessageDefinitionSnapshot previous) {
            this.current = current;
            this.previous = previous;
        }
    }

    public MessageDefinition messageDefinition(Class<?> clazz) {
        return this.getSnapshot().messageDefinition(clazz);
    }

    public MessageDefinition messageDefinition(MessageDefinition condition) {
        return this.messageDefinition(condition.identity());
    }

    public MessageDefinition messageDefinition(String identity) {
        return this.getSnapshot().messageDefinition(identity);
    }

    public List<FieldDefinition> fieldDefinitions(MessageDefinition definition) {
        return this.getSnapshot().fieldDefinitions(definition);
    }

    public static MessageDefinitionContext getInstance() {
        return Inner.INSTANCE;
    }

    private static class Inner {
        private static final MessageDefinitionContext INSTANCE = new MessageDefinitionContext();
    }
}
