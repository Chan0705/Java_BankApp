package Queue;

import java.util.LinkedList;
import java.util.List;

public class LinkedListTest {

    public static void main(String[] args) {

        //문자를 저장할 LinkedList 객체 생성
        List<String> myList = new LinkedList<>();
        
        // 요소 추가
        myList.add("a");
        myList.add("b");
        myList.add("c");

        System.out.println(myList); // [a, b, c]

        System.out.println("------------------");

        //특정 위치에 요소 추가 - add(index, value)
        myList.add(1, "d");
        System.out.println(myList); // [a, d, b, c]

        System.out.println("------------------");

        // 요소 삭제 - remove(index) => ()안에 제거하려고 하는 value의 index(위치) 삽입
        myList.remove(1);
        System.out.println(myList); // [a, b, c]

//        // 요소 삭제 - if문을 통해 안전하게 제거
//        if (myList.contains("d")) { // d가 있으면
//            myList.remove("d"); // d를 삭제
//        }
//        System.out.println(myList);
//

        
    }
}
