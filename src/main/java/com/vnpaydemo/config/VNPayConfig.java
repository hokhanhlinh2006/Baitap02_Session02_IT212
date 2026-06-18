package com.vnpaydemo.config;

public class VNPayConfig {

    public static String getHashSecret() {
        String secret = System.getenv("VNPAY_HASH_SECRET");

        if (secret == null || secret.trim().isEmpty()) {
            throw new IllegalStateException(
                    "Environment variable VNPAY_HASH_SECRET is missing."
            );
        }

        return secret;
    }

    public static String getPaymentUrl() {
        return "";
    }
}