package edu.wtbu.dao;

import edu.wtbu.helper.DBUtil;
import edu.wtbu.pojo.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MemberDao {
    public int add(Member member) throws Exception {
        String sql = "INSERT INTO member(member_id,name,gender,birth_date,phone,email,register_date,member_level,member_status,emergency_contact,other_info) "
                + "VALUES(?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, member.getMemberId());
            ps.setString(2, member.getName());
            ps.setString(3, member.getGender());
            ps.setString(4, member.getBirthDate());
            ps.setString(5, member.getPhone());
            ps.setString(6, member.getEmail());
            ps.setString(7, member.getRegisterDate());
            ps.setString(8, member.getMemberLevel());
            ps.setString(9, member.getMemberStatus());
            ps.setString(10, member.getEmergencyContact());
            ps.setString(11, member.getOtherInfo());
            return ps.executeUpdate();
        }
    }

    public List<Member> listAll() throws Exception {
        String sql = "SELECT * FROM member ORDER BY register_date DESC";
        List<Member> result = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Member m = new Member();
                m.setMemberId(rs.getString("member_id"));
                m.setName(rs.getString("name"));
                m.setGender(rs.getString("gender"));
                m.setBirthDate(String.valueOf(rs.getDate("birth_date")));
                m.setPhone(rs.getString("phone"));
                m.setEmail(rs.getString("email"));
                m.setRegisterDate(String.valueOf(rs.getDate("register_date")));
                m.setMemberLevel(rs.getString("member_level"));
                m.setMemberStatus(rs.getString("member_status"));
                m.setEmergencyContact(rs.getString("emergency_contact"));
                m.setOtherInfo(rs.getString("other_info"));
                result.add(m);
            }
        }
        return result;
    }

    public Member findById(String memberId) throws Exception {
        String sql = "SELECT * FROM member WHERE member_id = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, memberId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Member m = new Member();
                    m.setMemberId(rs.getString("member_id"));
                    m.setName(rs.getString("name"));
                    m.setGender(rs.getString("gender"));
                    m.setBirthDate(String.valueOf(rs.getDate("birth_date")));
                    m.setPhone(rs.getString("phone"));
                    m.setEmail(rs.getString("email"));
                    m.setRegisterDate(String.valueOf(rs.getDate("register_date")));
                    m.setMemberLevel(rs.getString("member_level"));
                    m.setMemberStatus(rs.getString("member_status"));
                    m.setEmergencyContact(rs.getString("emergency_contact"));
                    m.setOtherInfo(rs.getString("other_info"));
                    return m;
                }
            }
        }
        return null;
    }

    public int deleteInactiveMembers() throws Exception {
        String deleteBookingSql = "DELETE FROM booking WHERE member_id IN (SELECT member_id FROM member WHERE member_status IN ('注销','过期'))";
        String deleteMemberSql = "DELETE FROM member WHERE member_status IN ('注销','过期')";
        try (Connection conn = DBUtil.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement bookingPs = conn.prepareStatement(deleteBookingSql);
                 PreparedStatement memberPs = conn.prepareStatement(deleteMemberSql)) {
                bookingPs.executeUpdate();
                int deletedRows = memberPs.executeUpdate();
                conn.commit();
                return deletedRows;
            } catch (Exception e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
}
