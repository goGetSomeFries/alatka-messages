package com.alatka.messages.core.context;

import com.alatka.messages.core.annotation.MessageMeta;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class MessageDefinitionSnapshot {

    /**
     * {@link MessageDefinition} context
     */
    private final Map<String, MessageDefinition> messageDefinitionMap = new ConcurrentHashMap<>();

    /**
     * {@link FieldDefinition} context
     */
    private final Map<MessageDefinition, List<FieldDefinition>> fieldDefinitionsMap = new ConcurrentHashMap<>();

    public void messageDefinition(String identity, MessageDefinition definition) {
        this.messageDefinitionMap.put(identity, definition);
    }

    public MessageDefinition messageDefinition(Class<?> clazz) {
        if (!clazz.isAnnotationPresent(MessageMeta.class)) {
            throw new IllegalArgumentException("class: '" + clazz + "' is not annotation by '@MessageMeta'");
        }
        MessageMeta annotation = clazz.getAnnotation(MessageMeta.class);
        MessageDefinition definition = new MessageDefinition();
        definition.setType(annotation.type());
        definition.setGroup(annotation.group());
        definition.setCode(annotation.code());
        definition.setKind(annotation.kind());
        definition.setDomain(annotation.domain());
        definition.setUsage(annotation.usage());
        return this.messageDefinition(definition.identity());
    }

    public MessageDefinition messageDefinition(String identity) {
        return this.messageDefinitionMap.get(identity);
    }

    public List<MessageDefinition> childrenMessageDefinitions(MessageDefinition messageDefinition, FieldDefinition fieldDefinition) {
        MessageDefinition condition = messageDefinition.copy();
        condition.setKind(MessageDefinition.Kind.subPayload);
        String domain = messageDefinition.getKind() == MessageDefinition.Kind.subPayload ?
                messageDefinition.getDomain()
                        .concat(messageDefinition.getUsage().isEmpty() ? "" : "$".concat(messageDefinition.getUsage()))
                        .concat("_F").concat(fieldDefinition.getDomainNo().toString()) :
                "F".concat(fieldDefinition.getDomainNo().toString());
        condition.setDomain(domain);
        condition.setUsage("");

        return this.messageDefinitionMap.values().stream()
                .filter(md -> md.getType() == condition.getType()
                        && md.getGroup().equals(condition.getGroup())
                        && md.getCode().equals(condition.getCode())
                        && md.getKind() == condition.getKind()
                        && md.getDomain().equals(condition.getDomain()))
                .collect(Collectors.toList());
    }

    public void fieldDefinitions(MessageDefinition definition, List<FieldDefinition> list) {
        this.fieldDefinitionsMap.put(definition, list);
    }

    public List<FieldDefinition> fieldDefinitions(MessageDefinition definition) {
        return this.fieldDefinitionsMap.get(definition);
    }

    public MessageDefinitionSnapshot merge(MessageDefinitionSnapshot other) {
        MessageDefinitionSnapshot merged = new MessageDefinitionSnapshot();
        merged.messageDefinitionMap.putAll(this.messageDefinitionMap);
        merged.messageDefinitionMap.putAll(other.messageDefinitionMap);
        merged.fieldDefinitionsMap.putAll(this.fieldDefinitionsMap);
        merged.fieldDefinitionsMap.putAll(other.fieldDefinitionsMap);
        return merged;
    }
}
