package com.vnpaydemo.service;

import com.vnpaydemo.config.VNPayConfig;

public class VNPayPaymentService {

    /**
     * Tạo URL thanh toán VNPay
     */
    public String createPaymentUrl(String orderId, long amount) {

        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Order ID must not be empty."
            );
        }

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero."
            );
        }

        // Lấy Secret Key từ Environment Variable
        String secretKey = VNPayConfig.getHashSecret();

        // Mô phỏng tạo Secure Hash
        String secureHash = generateSecureHash(secretKey);

        return VNPayConfig.getPaymentUrl()
                + "?vnp_TxnRef=" + orderId
                + "&vnp_Amount=" + amount
                + "&vnp_SecureHash=" + secureHash;
    }

    /**
     * Hàm mô phỏng sinh chữ ký bảo mật.
     * Trong thực tế VNPay sử dụng HMAC SHA512.
     */
    private String generateSecureHash(String secretKey) {
        return Integer.toHexString(secretKey.hashCode());
    }
}