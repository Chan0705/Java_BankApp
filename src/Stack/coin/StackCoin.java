package Stack.coin;

import java.util.Stack;

public class StackCoin {

    public static void main(String[] args) {

        // coin 저장 인스턴스 객체 생성
        Stack<Coin> coinBox = new Stack<>();

        // 동전 객체 생성
        Coin coin1 = new Coin(100);
        Coin coin2 = new Coin(500);
        Coin coin3 = new Coin(1000);
        Coin coin4 = new Coin(2000);

        // 생성한 동전 객체 push
        coinBox.push(coin4);
        coinBox.push(coin3);
        coinBox.push(coin2);
        coinBox.push(coin1);

        // 맨 위 요소 출력
        Coin coin = coinBox.peek();
        System.out.println(coin.getValue()); // 100

        System.out.println("===============");

        // 코인 빼기
        while(!coinBox.isEmpty()) { // isEmpty => 빈 값이 될 때까지 반복
           Coin anyCoin = coinBox.pop(); // 맨 위의 요소 뽑기
            System.out.println(anyCoin.getValue() + "원"); // anyCoin.getValue()=> pop으로 호출한 요소의 value값
        }

    }

}
