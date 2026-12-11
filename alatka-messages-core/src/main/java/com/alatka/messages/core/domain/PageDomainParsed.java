package com.alatka.messages.core.domain;

import com.alatka.messages.core.context.FieldDefinition;
import com.alatka.messages.core.context.MessageDefinition;
import com.alatka.messages.core.holder.MessageValueAccessor;
import com.alatka.messages.core.support.ExecutionContext;
import com.alatka.messages.core.util.BytesUtil;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * 分页域解析器
 *
 * @author ybliu
 * @see AbstractDomainParsed
 * @see DomainParsed
 */
public class PageDomainParsed extends AbstractDomainParsed implements MessageValueAccessor {

    @Override
    public int getOrder() {
        return 10;
    }

    @Override
    public boolean matched(MessageDefinition messageDefinition, FieldDefinition fieldDefinition) {
        return !fieldDefinition.getFixed() && fieldDefinition.getSubdomainType() == MessageDefinition.DomainType.PAGE;
    }

    @Override
    public byte[] pack(byte[] bytes, FieldDefinition fieldDefinition) {
        return bytes;
    }

    @Override
    public byte[] unpack(byte[] bytes, FieldDefinition fieldDefinition, AtomicInteger counter) {
        int elementLength = fieldDefinition.getLength();
        int pageSize = this.getByName(ExecutionContext.instance().getMessageHolder(), fieldDefinition.getPageSizeName());
        return BytesUtil.copyOfRange(bytes, counter.get(), counter.addAndGet(elementLength * pageSize));
    }

}
