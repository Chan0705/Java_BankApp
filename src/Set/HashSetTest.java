package Set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetTest {

    public static void main(String[] args) {

        //문자열 저장할 HashSet 객체 생성 - 중복 체크가 필요하면 Set
        // set => 인터페이스
        Set<String> set = new HashSet<>();

        //요소 추가
        set.add("a");
        set.add("c");
        set.add("b");
        set.add("a");

        // 객체 출력
        System.out.println(set);
        // [a, b, c] 출력(배열)
        // 중복값(a) 저장 안됨, a c b 순이지만 출력은 abc 순 => 저장 순서 관계 x

        // 인덱싱 - 사용 불가(직접접근이 불가능함)
//        set[2]; => 불가능

        System.out.println("-----------------------");


        // 특정 요소 검색
        // set이 a를 포함하고 있다면, a를 출력해라
        if (set.contains("a")) {
            System.out.println("a"); // a
        }

        System.out.println("-----------------------");


        // 전체요소 출력 - Iterator
        Iterator<String> ir = set.iterator();
        while (ir.hasNext()) { // 해당 요소가 존재 시,
            String element = ir.next(); // 헤당 요소를 호출해서
            System.out.println("\t" + element); // 출력 => a b c
        }

        System.out.println("-----------------------");

        // 요소 삭제 - remove();
        if (set.contains("a")) // 특정 요소를 가지고 있으면
        {
            set.remove("a"); // 해당 요소를 삭제
            System.out.println(set); // [b, c]
        }

        // 향상된 for문 - remove
        for(String element : set)
            System.out.println("\t" + element); // b c

    }
}
