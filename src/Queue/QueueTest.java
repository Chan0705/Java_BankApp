package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class QueueTest {

    public static void main(String[] args) {

        // 은행 대기줄 구현
        Queue<String> queue = new LinkedList<>();

        // 고객 정보 저장
        queue.offer("joy");
        queue.offer("max");
        queue.offer("leo");

        // 맨 앞 요소 출력 - front 출력
        System.out.println(queue.peek()); // 맨 앞에 있는 고객 출력 - joy

        System.out.println("----------------");

        // 객체 꺼내기
        while (!queue.isEmpty()){ // queue의 내용이 비어있지 않는 동안
            System.out.println(queue.peek() + " is doing work"); // 맨 앞에 있는 객체를 꺼내서 행동
            queue.poll(); // poll() = remove(), 앞선 행동이 종료된 객체 삭제.
        }

        System.out.println("----------------");

        System.out.println("everyone is done");

        System.out.println("----------------");

        // 맨 뒤 요소 출력


    }

}