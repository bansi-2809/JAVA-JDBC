package dao;

import model.Member;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {
    private List<Member> members = new ArrayList<>();

    public void addMember(Member member) {
        members.add(member);
        System.out.println("Member added successfully!");
    }

    public void viewMembers() {
        if (members.isEmpty()) {
            System.out.println("No members found.");
        } else {
            for (Member m : members) {
                System.out.println(m);
            }
        }
    }
}
