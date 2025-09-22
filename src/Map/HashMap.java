package Map;

import Member.Member;

public class HashMap {

    public static void main(String[] args) {
        MapDao dao = new MapDao();

        dao.addMember(new Member(1001,"ash"));
        dao.addMember(new Member(1002,"ray"));
        dao.addMember(new Member(1003,"rio"));

        System.out.println("-------------------");

        dao.showAllMember();

        dao.deleteMember(1002);

        System.out.println("-------------------");

        dao.showAllMember();

    }

}
