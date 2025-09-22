package BankAppTest;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class BankAccount {

    private String accountNumber; // 계좌번호
    private String owner; // 예금주
    private int balance; // 잔고
    List<Transaction> transactions; // 거래

    // 계좌번호 유호성 검사
    private static final String ACCOUNT_NUMBER_PATTERN =
            "^[0-9]{2,4}-[0-9]{2,4}-[0-9]{4,8}$";

    // 생성자
    public BankAccount(String accountNumber, String owner) {
        
        if (!isValidAccountNumber(accountNumber)){
            throw new IllegalArgumentException("잘못된 계좌번호");
        }
        this.accountNumber = accountNumber;
        this.owner = owner;
        int balance = 0;
        transactions = new ArrayList<>();
    }

    private boolean isValidAccountNumber(String accountNumber) {
        return Pattern.matches(ACCOUNT_NUMBER_PATTERN, accountNumber);
    }

    public String getAccountNumber() {
       return accountNumber;
    }

    public String getOwner() {
        return owner;
    }

    public void setAccountNumber (String accountNumber){
        this.accountNumber = accountNumber;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    // 계좌정보 출력
    public void showAccountInfo() {
        System.out.println("검색하신 계좌정보는 다음과 같습니다.");
        System.out.println("계좌번호: " + accountNumber);
        System.out.println("예금주: " + owner);
        System.out.println("잔액: " + balance + "원" );
    }

    //거래추가
    public void addTransaction(TransactionType type, int amount){
        // 거래내역 1건 생성
        Transaction transaction1 = new Transaction(type, amount);
        // tran list에 저장
        transactions.add(transaction1);
    }

    // 거래내역 조회
    public void showTransaction() {
        if (transactions.isEmpty()) {
            System.out.println("없음");
            return;
        }

        for (Transaction transaction : transactions) {
            String typeStr = (transaction.type == TransactionType.입금) ? "입금" : "출금";
            System.out.println("[" + transaction.getFormattedTimestamp() + "]" +
                    "\n| " + typeStr + " | " + transaction.amount + " 원|");
        }
    }


}
