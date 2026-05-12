package edu.wtbu.dao;

import edu.wtbu.helper.DBUtil;
import edu.wtbu.pojo.Coach;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CoachDao {
    public List<Coach> listAll() throws Exception {
        List<Coach> result = new ArrayList<>();
        String sql = "SELECT * FROM coach";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Coach coach = new Coach();
                coach.setCoachId(rs.getString("coach_id"));
                coach.setName(rs.getString("name"));
                coach.setGender(rs.getString("gender"));
                coach.setContact(rs.getString("contact"));
                coach.setQualification(rs.getString("qualification"));
                coach.setAvailableTime(rs.getString("available_time"));
                coach.setOtherInfo(rs.getString("other_info"));
                result.add(coach);
            }
        }
        return result;
    }
}
