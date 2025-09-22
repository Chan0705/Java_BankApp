package Map;


// Hash = 정보 저장, 정보 검색을 위한 자료 구조
// Hash 단독으로도 존재하지만, map이랑 같이 묶어서 HashMap으로 자주 사용
// MAP = KEY/ VALUE 값으로 구성되 원소를 저장하는 자료 구조
// => map으로 저장되는 값은 순서 존재 x, 중복 저장 x

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HashMapTest {

    public static void main(String[] args) {
        // 이름 및 점수 저장 MAP
        Map<String, Integer> scoreMap = new HashMap<>();


        //요소 저장
        scoreMap.put("ash", 523);
        scoreMap.put("kim", 442);
        scoreMap.put("lee", 331);

        
        // 요소 검색
        // 인스턴스 객체 이름.get(key);
        System.out.println("점수는 " + scoreMap.get("kim"));

        System.out.println("---------------------");

        // 전체 요소 출력 - Iterator 반복자 class
        Iterator<String> it = scoreMap.keySet().iterator();
        while (it.hasNext()) { // 요소가 있으면 반복
            String name = it.next(); // key 값 호출

//            System.out.println(name);

//            System.out.println("---------------------");

            Integer score = scoreMap.get(name);
            System.out.println(name + " : " + score);
        }
    }

}
