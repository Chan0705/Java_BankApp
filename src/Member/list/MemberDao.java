package Member.list;


// DAO(DATA ACCESS OBJECT) = 자료형(DTO, MEMBER)을 사용해서 삽입, 검색, 삭제하는 관리자형 클래스

import Member.Member;

import java.util.ArrayList;

public class MemberDao {

    // Member를 저장할 ArrayList 객체 선언
    private ArrayList<Member> arrayList;

    public MemberDao() {
        arrayList = new ArrayList<>();
    }

    // 회원 추가(저장)
    // 매게변수로 전달된 인스턴스(객체)를 arrayList에 저장
    public void addMember(Member member) {
        arrayList.add(member);
    }

    //회원 전체 검색
    public void showAllMember() {
        for (int i = 0; i < arrayList.size(); i++) {
            System.out.println(arrayList.get(i));
        }
    }

    // 회원 삭제 - 등록된 key값 삭제
    public boolean deleteMember(int memberId) {
        for (int i = 0; i < arrayList.size(); i++) {
            // 내부 id 와 외부 id 비교
            int dbId = arrayList.get(i).getMemberId();
            if (dbId == memberId) { //일치시 삭제
                arrayList.remove(i);
                return true;
            }
        }
        System.out.println("아이디 미존재");
        return false;
    }
}
