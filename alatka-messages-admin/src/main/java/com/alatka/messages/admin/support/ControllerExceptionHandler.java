package com.alatka.messages.admin.support;

import com.alatka.common.admin.model.ResMessage;
import com.alatka.common.admin.support.AbstractControllerExceptionHandler;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Component("messagesControllerExceptionHandler")
@RestControllerAdvice(basePackages = "com.alatka.messages.admin")
public class ControllerExceptionHandler extends AbstractControllerExceptionHandler {

    @ExceptionHandler(DebugException.class)
    public ResMessage<Void> handleDebugException(DebugException e) {
        logger.error(e.getMessage(), e);
        return ResMessage.error(ExceptionUtils.getStackTrace(e));
    }

}
