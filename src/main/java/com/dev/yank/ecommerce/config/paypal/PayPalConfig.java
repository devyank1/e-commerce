package com.dev.yank.ecommerce.config.paypal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;


@Configuration
public class PayPalConfig {

    @Value("${PAYPAL_CLIENT_ID}")
    private String clientId;

    @Value("${PAYPAL_SECRET_KEY}")
    private String secret;

    public String getClientId() {
        return clientId;
    }

    public String getSecret() {
        return secret;
    }
}
