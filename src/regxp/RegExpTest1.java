package regxp;


// 정규 표현식 => 특정한 규칙을 가진 문자열을 표현하고 처리하는 것
// Pattern Class => 문자열이 정규 표현식에 매칭되는지에 대한 여부를 반환함


import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegExpTest1 {

    public static void main(String[] args) {

        // '+' 는 a가 1번 이상 반복되어야 함
        // '*' 는 a가 0번 이상 반복되어야 함
        Pattern pat = Pattern.compile("a+b");
        // compile(정규표현식)
//        - a+ → 문자 a가 1번 이상 반복
//                - b → 그 뒤에 문자 b가 정확히 1번 등장해야됨

        Matcher mat = pat.matcher("ab");
        // matcher => 패턴과 문자열을 비교하는 역할
        // "ab"라는 문자열이 "a+b" 패턴과 일치하는지 검사
        System.out.println(mat.matches()); // true

        System.out.println("-----------------");

        // 숫자만 허용하는 패턴 검사
        String pattern = "^[0-9]*$";
        //- ^ : 문자열의 시작
        //- [0-9] : 0부터 9까지의 숫자 중 하나
        //- * : 해당 숫자가 0번 이상 반복
        //- $ : 문자열의 끝
        String str = "2025ai"; // 검사할 문자열

        //matches(정규표현식, 문자열)
        boolean bool = Pattern.matches(pattern, str);
        System.out.println(bool);

        System.out.println("-----------------");

        // 한글 이름 검사
        String name = "이순신";

        //{2,5} => 2글자에서 5글자인지 검사
        boolean name_check = Pattern.matches("[가-힣]{2,5}", name);
        System.out.println( name_check); // 이순신은 3글자이기 때문에 2~5글자안에 포함 => true
        
        System.out.println("-----------------");
        
        // 전화번호 검사
        String tel = "010-1234-5678";
        boolean tel_check = Pattern.matches("010[-](\\d{3}|\\d{4})[-]\\d{4}", tel);
        //"010[-](\\d{3}||\\d{4})[-]\\d{4}" => 정규 표현식
        // 010 : 010은 무조건 포함
        // [-] : - 문자
        // (\\d{3}||\\d{4}) : 중간이 3자리 혹은(||) 4자리 => |
        // => ||(or) 은 정규표현식에서 | 하나로만 작성
        // \\d{4} : 마지막은 4자리

        System.out.println( tel_check);

        System.out.println("-------------------");

        // 한글명 유효성 검사(사용자 입력 시)
        Scanner sc = new Scanner(System.in);
        System.out.println("한글로 입력: ");
        String name_input = sc.nextLine();

        // 정규 표현식 사용
        if(!Pattern.matches("^[가-힣]{2,5}$", name_input)){
            System.out.println("한글 국문이 아님");
        }
        System.out.println("이름: " + name_input);

        sc.close();
    }
}
