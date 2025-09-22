package BankAppTest;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    TransactionType type; // 거래 유형
    int amount; // 거래 금액
    LocalDateTime timeStamp; // 거래일자

    
    // 생성자
    public Transaction(TransactionType type, int amount) {
        this.type = type;
        this.amount = amount;
        this.timeStamp = LocalDateTime.now();
    }

    // 날짜 형식 변환
    public String getFormattedTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return timeStamp.format(formatter);
    }

}
