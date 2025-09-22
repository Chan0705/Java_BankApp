package BankAppTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AccountNum {

    // 전역 관리 => Scanner
    static Scanner scan = new Scanner(System.in);
    static List<BankAccount> accountsList = new ArrayList<>();

    public static void main(String[] args) {

        // 사용자 입력
        boolean run = true; // 토글 변수

        // 사용자 입력
        // 메뉴 화면
        while(run) {
            System.out.println("=============================================================");
            System.out.println("1. 계좌 개설 || 2. 예금 || 3. 출금 || 4. 계좌 검색 || 5. 나가기");
            System.out.println("=============================================================");
            System.out.println("선택 > ");

            // 선택한 번호(문자열)을 정수로 변환
            try {
                int choice = Integer.parseInt(scan.nextLine());
                switch (choice) {
                    case 1:
                        createAccount();
                        break;
                    case 2:
                        desposit();
                        break;
                    case 3:
                        withdraw();
                        break;
                    case 4:
                        selectAccount();
                        break;
                    case 5:
                        System.out.println("이전 화면으로 돌아갑니다.");
                        run = false; // 상태 변경
                        break; // = return
                    default:
                        System.out.println("오류");
                        break;
                }
            } catch (NumberFormatException e) {
//                e.printStackTrace();
                System.out.println("숫자로 표시된 항목을 클릭해주세요");
            }

        }

        scan.close();
    }

    // 계좌 개설
    private static void createAccount() {

        // nextLine()은 Java의 Scanner 클래스에서 한 줄 전체를 입력받을 때 사용하는 메서드.
        // 사용자가 엔터를 칠 때까지 입력한 모든 문자열을 그대로 가져오는 방식.
        while (true) {
            try {
                System.out.println("계좌번호 입력: ");
                String accNum = scan.nextLine();

                if (searchAccount(accNum) != null) {
                    System.out.println("이미 존재하는 계좌입니다.");
                } else {
                    System.out.println("예금주 명: ");
                    String name = scan.nextLine();

                    // 신규 계좌 개설 => arrayList를 생성, 신규 계좌를 담을 class를 만든다.
                    BankAccount newAccount = new BankAccount(accNum, name);
                    // 신규 계좌를 list에 저장
                    accountsList.add(newAccount);
                    System.out.println(name + "님" + "계좌가 생성되었습니다." + "(계좌번호: " + accNum + ")");
                    break;
                }


            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // 계좌 검색
    private static BankAccount searchAccount(String accNum) {
        BankAccount account = null;
        //리스트에 있는 계좌번호(accNum)와의 일치여부 반복진행 후 계좌(account) 반환
        for (int i = 0; i < accountsList.size(); i++) {
                // 기등록 계좌 호출
                String dbAccNum = accountsList.get(i).getAccountNumber();
                if (dbAccNum.equals(accNum)) { // 등록된 계좌번호와 입력 계좌번호가 일치 시
                    account = accountsList.get(i); // 해당 계좌번호를 반환함
                    break;
                }
            }

        return account;
    }

    // 예금
    private static void desposit() {
        System.out.println("계좌번호 입력: ");
        String accNum = scan.nextLine();

        // 예금 계좌검색
        if (searchAccount(accNum) != null){ // 검색 계좌가 null이 아닐 시
            BankAccount account = searchAccount(accNum);
            System.out.println("입금하실 금액을 입력해주세요: ");
            int amount = Integer.parseInt(scan.nextLine()); // 압금액 입력

            if (amount < 0){
                System.out.println("예금은 1000원 이상부터 가능합니다.");
            } else if (amount > 0){
                // 입금처리
              account.setBalance(account.getBalance() + amount);
                System.out.println("입금이 완료되었습니다." + "현재 잔액은 " + account.getBalance() + "원 입니다.");
            } else {
                System.out.println("계좌 검색 불가");
            }  
            // 거래 추가 메서드 호출
            account.addTransaction(TransactionType.입금, amount);
        }
      
    }

    // 출금
    private static void withdraw() {
        System.out.println("계좌번호 입력: ");
        String accNum = scan.nextLine();

        // 출금 계좌검색
        if (searchAccount(accNum) != null){ // 검색 계좌가 null이 아닐 시
            BankAccount account = searchAccount(accNum);
            System.out.println("출금하실 금액을 입력해주세요: ");
            int amount = Integer.parseInt(scan.nextLine()); // 압금액 입력

            if (amount < 0){
                System.out.println("예금은 1000원 이상부터 가능합니다.");
            } else if (account.getBalance() < amount){
                System.out.println("잔액이 부족합니다.");
            } else if (amount > 0){
                // 출금 처리
                account.setBalance(account.getBalance() - amount);
                System.out.println("출금이 완료되었습니다." + "현재 잔액은 " + account.getBalance() + "원 입니다.");
            } else {
                System.out.println("계좌 검색 불가");
            }
            account.addTransaction(TransactionType.출금, amount);
        }
    }

    // 계좌 검색
    private static void selectAccount() {
    
        while (true){
            System.out.println("검색하실 계좌번호를 입력해주세요: ");
            String accNum = scan.nextLine();
            
            if (searchAccount(accNum) != null){
                BankAccount account = searchAccount(accNum);
                
                // 계좌정보, 거래 내역 메서드 호출
                account.showAccountInfo();
                account.showTransaction();

                break;
            } else {
                System.out.println("계좌검색 불가");
            }
        }
    }


}
