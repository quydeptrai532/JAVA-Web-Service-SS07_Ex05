package com.example.ex05.aspect;

import com.example.ex05.exception.HighRiskException;
import com.example.ex05.exception.InvalidAddressException;
import com.example.ex05.exception.InvalidAmountException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionMonitoringAspect {

    // Đánh chặn phương thức performTransaction trong CryptoTransactionService
    @Before("execution(* com.example.ex05.service.CryptoTransactionService.performTransaction(..))")
    public void inspectTransaction(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        String walletAddress = (String) args[0];
        double amount = (Double) args[1];

        // 1. Ghi log tập trung
        System.out.println("[MONITORING] Đang giám sát giao dịch: Gửi " + amount + " USD tới ví " + walletAddress);

        // 2. Validate bẫy dữ liệu: Tiền âm
        if (amount <= 0) {
            throw new InvalidAmountException("Số lượng tiền gửi phải lớn hơn 0!");
        }

        // 3. Validate bẫy dữ liệu: Ví ngắn
        if (walletAddress == null || walletAddress.length() < 5) {
            throw new InvalidAddressException("Địa chỉ ví nhận không hợp lệ (độ dài phải từ 5 ký tự trở lên).");
        }

        // 4. Kiểm soát rủi ro: Cảnh báo cá mập (> 10k USD)
        if (amount > 10000) {
            throw new HighRiskException("Giao dịch rủi ro cao: Vượt quá 10,000 USD. Yêu cầu phê duyệt thủ công!");
        }

        System.out.println("[MONITORING] Hợp lệ. Cho phép Service thực thi...");
    }
}