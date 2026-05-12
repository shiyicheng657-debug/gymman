package edu.wtbu.service;

import edu.wtbu.dao.AuthDao;
import edu.wtbu.pojo.AdminAccount;
import edu.wtbu.pojo.Member;

public class AuthService {
    private final AuthDao authDao = new AuthDao();

    public AdminAccount adminLogin(String username, String password) throws Exception {
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("请输入管理员用户名和密码。");
        }
        AdminAccount admin = authDao.findAdmin(username.trim(), password.trim());
        if (admin == null) {
            throw new IllegalArgumentException("管理员账号或密码错误。");
        }
        return admin;
    }

    public Member memberLogin(String memberId, String phone) throws Exception {
        if (memberId == null || memberId.trim().isEmpty() || phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("请输入会员ID和手机号。");
        }
        Member member = authDao.findMemberForLogin(memberId.trim(), phone.trim());
        if (member == null) {
            throw new IllegalArgumentException("会员ID或手机号错误。");
        }
        if ("注销".equals(member.getMemberStatus())) {
            throw new IllegalArgumentException("该会员已注销，无法登录系统。");
        }
        return member;
    }
}
