package Member.list;

import Member.Member;

public class ListTest {

    public static void main(String[] args) {
        // dao 인스턴스 생성
        MemberDao dao = new MemberDao();

        //회원등록
        dao.addMember(new Member(1001,"ash"));
        dao.addMember(new Member(1002, "ray"));

        //회원검색
        dao.showAllMember();

        // 회원 삭제
        dao.deleteMember(1001);

        System.out.println("----------------------");

        //
        dao.showAllMember();
    }
}
