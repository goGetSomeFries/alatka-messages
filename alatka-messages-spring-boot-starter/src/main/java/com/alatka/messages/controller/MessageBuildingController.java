package com.alatka.messages.controller;

import com.alatka.common.admin.model.ResMessage;
import com.alatka.messages.core.definition.MessageDefinitionBuilder;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "报文构建")
@RestController
@RequestMapping("/message")
public class MessageBuildingController {

    private MessageDefinitionBuilder messageDefinitionBuilder;

    @Operation(summary = "部署")
    @PostMapping("/deploy")
    public ResMessage<Void> deploy() {
        return ResMessage.success(() -> messageDefinitionBuilder.refresh());
    }

    @Operation(summary = "回退")
    @PostMapping("/fallback")
    public ResMessage<Void> fallback() {
        return ResMessage.success(() -> messageDefinitionBuilder.fallback());
    }

    @Autowired
    public void setMessageDefinitionBuilder(MessageDefinitionBuilder messageDefinitionBuilder) {
        this.messageDefinitionBuilder = messageDefinitionBuilder;
    }
}
