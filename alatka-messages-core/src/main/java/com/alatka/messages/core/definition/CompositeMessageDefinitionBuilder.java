package com.alatka.messages.core.definition;

import com.alatka.messages.core.context.MessageDefinitionContext;
import com.alatka.messages.core.context.MessageDefinitionSnapshot;

import java.util.ArrayList;
import java.util.List;

/**
 * {@link MessageDefinitionBuilder}组合
 *
 * @author ybliu
 */
public class CompositeMessageDefinitionBuilder implements MessageDefinitionBuilder {

    private final List<AbstractMessageDefinitionBuilder<?, ?>> builders = new ArrayList<>();

    @Override
    public synchronized void build() {
        MessageDefinitionSnapshot snapshot = this.builders.stream()
                .map(AbstractMessageDefinitionBuilder::buildSnapshot)
                .reduce(MessageDefinitionSnapshot::merge)
                .orElseThrow(() -> new IllegalStateException("No builder found"));
        MessageDefinitionContext.getInstance().setSnapshot(snapshot);
    }

    @Override
    public synchronized void refresh() {
        this.build();
    }

    @Override
    public synchronized void fallback() {
        MessageDefinitionContext.getInstance().toggle();
    }

    public void addBuilder(AbstractMessageDefinitionBuilder<?, ?> builder) {
        this.builders.add(builder);
    }
}
