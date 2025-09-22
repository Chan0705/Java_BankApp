package list;

import java.util.ArrayList;
import java.util.List;


public class ArrayListTest2 {

    public static void main(String[] args) {
        //문자를 저장할 Array 생성
        List<String> myList = new ArrayList<>();

        //요소 추가
        myList.add("a");
        myList.add("b");
        myList.add("d");

        //객체 출력
        System.out.println(myList); // [a, b, d]

        System.out.println("--------------");

        // 배열 내 특정 위치에 새로운 index value 추가
        myList.add(2, "c"); // (들어갈 index 위치, value 값);
        System.out.println(myList); // [a, b, c, d]

        System.out.println("--------------");

        // 배열 내 요소 삭제
        if ( myList.contains("c")){
        myList.remove("c");
        } 
        // 삭제는 인덱스 위치 지정 x
        // 안전하게 삭제하기 위해서 if문으로 조건 지정 후 진행하는 것이 좋음
        System.out.println(myList); // [a, b, d]

        System.out.println("--------------");

        // 순서대로 출력
        for (int i = 0; i < myList.size(); i++) {
            String element = myList.get(i);
            System.out.println("순서대로 출력은 " + "\n" + element);
//            System.out.println(element + "");
        }

        System.out.println("--------------");

        // 범위로 출력
        for (String element : myList) {
            System.out.println("범위 출력은 \n" + element);
        }

    }
}
