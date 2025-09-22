package Member;

// Member = DTO(DATA TRANSFER OBJECT) CLASS => 자료형으로 참조되는 클래스

public class Member {

    private int memberId; // 회원아이디
    private String memberName; // 회원이름

    //생성자
    public Member(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }

    //getter, setter
    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public int getMemberId() {
        return this.memberId;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }
    public String getMemberName() {
        return this.memberName;
    }

    @Override
    public String toString() { // toString => 문자열로 볼 수 있도록 치환
        return "회원번호: " + memberId + ", 이름: " + memberName;
    }

}
