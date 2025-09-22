package Set;

public class Employee {

    int emId; // 사번
    String emName; // 사원명

    Employee(int emId, String emName) {
        this.emId = emId;
        this.emName = emName;
    }

    @Override
    public String toString() {
        return emId + "," + emName;
    }

    // 1. 객체의 동일 여부 재정의 - equals()
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Employee) {
            Employee e = (Employee) obj; // 명시적 형변환
             if(this.emId == e.emId)
                return true;
        }
        return false;
    }

    // 2. 객체 동일 여부 - hashcode() 재정의
    @Override
    public int hashCode() {
        return emId; // string 타입일 경우, 형변환 필수
//        return super.hashCode();
    }

}
