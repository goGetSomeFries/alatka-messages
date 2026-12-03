package com.alatka.messages.core;

import com.alatka.messages.core.context.MessageDefinition;
import com.alatka.messages.core.context.MessageDefinitionContext;
import com.alatka.messages.core.definition.IsoXmlMessageDefinitionBuilder;
import com.alatka.messages.core.holder.MessageHolder;
import com.alatka.messages.core.message.BitmapSubdomainMessageBuilder;
import com.alatka.messages.core.message.MessageBuilder;
import com.alatka.messages.core.util.BytesUtil;
import org.junit.jupiter.api.*;

@Disabled
public class MessageVisaXmlTest {

    @BeforeAll
    public static void beforeAll() {
        new IsoXmlMessageDefinitionBuilder("messages").build();
    }

    private void doTest(String hex, String identity) {
        MessageHolder holder = MessageBuilder.init(identity).unpack(hex);
        System.out.println(holder);
        byte[] pack = MessageBuilder.init(identity).pack(holder);
        Assertions.assertEquals(BytesUtil.bytesToHex(pack), hex.toUpperCase());

        MessageHolder holder1 = MessageBuilder.init(identity).unpack(pack);
        Assertions.assertEquals(holder1, holder);
    }

    @Test
    @DisplayName("F63")
    public void test01() {
        String hex = "0100000000000000000224F580000002012000009001C6D3C1C7F0F0F100001234FFFFFFFFFFFFFFFFFFFFFF";
        this.doTest(hex, "iso:visa:common:payload");
    }

    @Test
    public void test03() {
        MessageHolder payload = MessageHolder.newInstance("iso:visa:common:header");
        payload.put(1, 20);
        payload.put(14, 6610);

        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        MessageDefinition definition = context.messageDefinition("iso:visa:common:header");
        byte[] pack = new BitmapSubdomainMessageBuilder(definition).pack(payload);
        System.out.println(BytesUtil.bytesToHex(pack));
        MessageHolder unpack = new BitmapSubdomainMessageBuilder(definition).unpack(pack);
        System.out.println(unpack);
    }


}
