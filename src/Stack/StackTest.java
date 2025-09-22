package Stack;

import java.util.Stack;

public class StackTest {

    public static void main(String[] args) {

    // 정수 저장 스택 객체
    Stack<Integer> stk = new Stack<>();

    // 요소 추가
    stk.push(10);
    stk.push(20);
    stk.push(30);
    stk.push(40);

    // 맨 위 요소 출력 - peek()
        System.out.println(stk.peek()); // 40
    // 맨 위 요소 삭제 - pop()
        stk.pop();
        System.out.println(stk.peek()); // 30 => pop으로 맨 위의 있는 40이 삭제
        stk.pop();
        System.out.println(stk.peek()); // 20 => pop으로 맨 위의 있는 30이 삭제
        stk.pop();
        System.out.println(stk.peek()); // 10 => pop으로 맨 위의 있는 20이 삭제

        System.out.println("-------------");
//
//        stk.pop();
//        System.out.println(stk.peek()); // 예외 발생
//
//        System.out.println("-------------");

        // 안전한 삭제
        while (!stk.isEmpty()) { // 비어있지 않으면
            System.out.println(stk.peek()); // 맨 위의 요소 출력
            stk.pop();
        }

    }}
