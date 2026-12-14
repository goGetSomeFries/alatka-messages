package com.alatka.messages;

import com.alatka.messages.core.support.Constant;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.Ordered;
import org.springframework.core.env.ConfigurableEnvironment;

public class AlatkaMessagesEnvironmentPostProcessor implements EnvironmentPostProcessor, Ordered {

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        String enabled = environment.getProperty(Constant.REFRESH_CONSISTENCY_ENABLED);
        if (enabled != null) {
            System.setProperty(Constant.REFRESH_CONSISTENCY_ENABLED, enabled);
        }
    }

    @Override
    public int getOrder() {
        return Ordered.LOWEST_PRECEDENCE;
    }
}
