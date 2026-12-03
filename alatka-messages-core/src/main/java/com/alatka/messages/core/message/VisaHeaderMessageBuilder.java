package com.alatka.messages.core.message;

import com.alatka.messages.core.context.FieldDefinition;
import com.alatka.messages.core.context.MessageDefinition;

/**
 * Visa 报文头 MessageBuilder，包含13域位图
 */
public class VisaHeaderMessageBuilder extends MessageBuilder {

    private final MessageBuilder messageBuilder;

    public VisaHeaderMessageBuilder(MessageDefinition definition) {
        super.definition = definition;
        this.messageBuilder = new BitmapSubdomainMessageBuilder(definition);
    }

    @Override
    protected boolean filter(FieldDefinition fieldDefinition) {
        return this.messageBuilder.filter(fieldDefinition);
    }

    @Override
    protected void postProcess(FieldDefinition fieldDefinition, Object value, boolean packed) {
        this.messageBuilder.postProcess(fieldDefinition, value, packed);
    }

    @Override
    protected void postProcess() {
        this.messageBuilder.postProcess();
    }
}
