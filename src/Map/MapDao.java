package Map;

import Member.Member;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class MapDao {
    private Map<Integer, Member> hashMap;

    public MapDao() {
        hashMap = new HashMap<>();
    }


    // add
    public void addMember(Member member) {
        hashMap.put(member.getMemberId(), member);
    
    }
    
    //show all
    public void showAllMember() {
            // Iterator 선언
            Iterator<Member> it = hashMap.values().iterator();
        while (it.hasNext()){ // 자료가 있으면 
            Member member = it.next(); // key 값호출
            System.out.println(member);
            }
    }

    //delete
    public boolean deleteMember(int memberId) {

        if(hashMap.containsKey(memberId))
        {
        hashMap.remove(memberId);
        return true;
        }
        System.out.println("error");
        return false;
    }
}
