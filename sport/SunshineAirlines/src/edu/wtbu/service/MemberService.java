package edu.wtbu.service;

import edu.wtbu.dao.MemberDao;
import edu.wtbu.pojo.Member;

import java.util.List;

public class MemberService {
    private final MemberDao memberDao = new MemberDao();

    public boolean addMember(Member member) throws Exception {
        return memberDao.add(member) > 0;
    }

    public List<Member> listMembers() throws Exception {
        return memberDao.listAll();
    }

    public Member getMember(String memberId) throws Exception {
        return memberDao.findById(memberId);
    }

    public int deleteInactiveMembers() throws Exception {
        return memberDao.deleteInactiveMembers();
    }
}
