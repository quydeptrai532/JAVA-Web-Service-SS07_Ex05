package com.example.ex05.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CryptoTransactionService {

    public Map<String, Object> performTransaction(String walletAddress, double amount) {
        // Tầng này mặc định hiểu rằng dữ liệu ĐÃ SẠCH VÀ AN TOÀN.
        // Chỉ chứa đúng logic cốt lõi ghi nhận DB.

        System.out.println("SERVICE CORE: Đã cập nhật database - Chuyển " + amount + " USD tới " + walletAddress);

        Map<String, Object> result = new java.util.HashMap<>();
        result.put("status", 200);
        result.put("message", "Giao dịch thành công");
        result.put("txHash", "0x" + System.currentTimeMillis());
        return result;
    }
}