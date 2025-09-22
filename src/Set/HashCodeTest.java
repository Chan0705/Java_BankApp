package Set;

// 인스턴스 주소 => 해키지이름.클래스이름@메모리주소(= HashCode)

public class HashCodeTest {

    public static void main(String[] args) {

        Employee emp1 = new Employee(1001,"ash");
        Employee emp2 = new Employee(1001,"ash");

        System.out.println(emp1); // Set.Employee@3b07d329 => toString : 1001, ash
        System.out.println(emp2);

        System.out.println("-------------------");

        // hashcode는 물리적인 주소이므로 서로 다름
        System.out.println(emp1.hashCode()); // 2129789493 : hashcode
        System.out.println(emp2.hashCode()); // 668386784 : hashcode

        System.out.println("-------------------");

        // 일치 여부 비교
        System.out.println(emp1 == emp2); // false

        // 논리적으로 문자열이 일치하는지에 대한 여부 확인 - 재정의 필요
        System.out.println(emp1.equals(emp2)); // false => 재정의 시 true

        System.out.println("--------------------");

        // 물리적인 메모리 주소 비교 - hashcode 비교
        System.out.println(System.identityHashCode(emp1));
        System.out.println(System.identityHashCode(emp2));

        System.out.println("--------------------");

        // String과 비교
        String str1 = new String("ash");
        String str2 = new String("ash");

        System.out.println(str1.equals(str2)); // true

    }

}
