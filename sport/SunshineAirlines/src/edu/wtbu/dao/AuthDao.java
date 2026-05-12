package edu.wtbu.dao;

import edu.wtbu.helper.DBUtil;
import edu.wtbu.pojo.AdminAccount;
import edu.wtbu.pojo.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AuthDao {
    public AdminAccount findAdmin(String username, String password) throws Exception {
        String sql = "SELECT * FROM admin_account WHERE username = ? AND password = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    AdminAccount admin = new AdminAccount();
                    admin.setAdminId(rs.getString("admin_id"));
                    admin.setUsername(rs.getString("username"));
                    admin.setPassword(rs.getString("password"));
                    admin.setDisplayName(rs.getString("display_name"));
                    admin.setContact(rs.getString("contact"));
                    return admin;
                }
            }
        }
        return null;
    }

    public Member findMemberForLogin(String memberId, String phone) throws Exception {
        String sql = "SELECT * FROM member WHERE member_id = ? AND phone = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, memberId);
            ps.setString(2, phone);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Member member = new Member();
                    member.setMemberId(rs.getString("member_id"));
                    member.setName(rs.getString("name"));
                    member.setGender(rs.getString("gender"));
                    member.setBirthDate(String.valueOf(rs.getDate("birth_date")));
                    member.setPhone(rs.getString("phone"));
                    member.setEmail(rs.getString("email"));
                    member.setRegisterDate(String.valueOf(rs.getDate("register_date")));
                    member.setMemberLevel(rs.getString("member_level"));
                    member.setMemberStatus(rs.getString("member_status"));
                    member.setEmergencyContact(rs.getString("emergency_contact"));
                    member.setOtherInfo(rs.getString("other_info"));
                    return member;
                }
            }
        }
        return null;
    }
}
