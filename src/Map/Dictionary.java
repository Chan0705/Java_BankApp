package Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Dictionary {

    public static void main(String[] args) {
        // 사전만들기
        Map<String, String> dict = new HashMap<>();
        
        // 용어 저장
        dict.put("空", "Sky");
        dict.put("海", "Sea");
        dict.put("地", "Land");

        // 사용자 입력
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("searching,,,");
            String word = scanner.nextLine(); // 사용자 단어 입력

            System.out.println("-----------------");
            System.out.println("종료는 exit 입력");
            System.out.println("-----------------");

            // 종료 조건
            if(word.equals("Exit") || word.equals("exit")){
                System.out.println("종료");
                break;
            }
            
//            if (word.toLowerCase().equals("exit"){}
// toLowerCase를 이용해서 종료문 생성
            
            String definition = dict.get(word); // 단어 검색 후 정의 출력

           if ( definition == null){
            System.out.println(word + " 는 없는단어");
        }else{
               System.out.println(word + "의 뜻은 " + definition + "입니다.");
           }
        }
        scanner.close();
    }

}
