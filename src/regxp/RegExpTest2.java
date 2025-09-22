package regxp;

public class RegExpTest2 {
    public static void main(String[] args) {

        // String의 replaceAll(정규 표현식, 대체문자)
        // Password 마스킹 처리
        String pw = "qwer1234!";

        // 영문명 또는 숫자가 아닌 글자를 "*"로 대체 => 마스킹 처리
        String masking = pw.replaceAll("[^a-zA-Z0-9]", "*"); // []안에 ^가 들어갈 경우 => !
//        String masking = pw.replaceAll("[^0-9]", "*"); // 숫자가 아닌 경우만 *로 대체
//        String masking = pw.replaceAll("[^a-zA-Z]", "*"); // 영어가 아닌 경우만 *로 대체
        System.out.println(masking); // qwer1234* => 영문 또는 숫자가 아닌 '!' 만 '*' 로 대체됨
        // [^a-zA-Z0-9] => a-z A-Z : 알파벳, 0-9 : 숫자가 아닐경우를 뜻함

        System.out.println("----------------");

        // 게시글 금칙어 처리
        String text = "하이@@ #스팸";

        // 한글과 공백을 제외한 문자를 '*' 로 필터링
        // \\s => 공백을 뜻함
        String filterWord = text.replaceAll("[^ㄱ-힣\\s]", "*"); // [ㄱ-힣] : 모든 한글
        
        // 금칙어 필터링 하는 법
//        String text = "안녕 바보야";
//        String filtered = text.replaceAll("안녕|바보", "***"); // |를 통해서 or 연산자를 해야됨
//        System.out.println(filtered); // *** ***야

        System.out.println(filterWord);

    }
}
