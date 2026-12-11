package com.alatka.messages.core.holder;

import com.alatka.messages.core.util.ClassUtil;

/**
 * @author ybliu
 */
@SuppressWarnings("unchecked")
public interface MessageValueAccessor {

    default <T> T getByName(Object instance, String name) {
        if (instance instanceof MessageHolder) {
            return ((MessageHolder) instance).getByName(name);
        }
        return (T) ClassUtil.getFieldValue(instance, name);
    }
}
