package edu.wtbu.dao;

import edu.wtbu.helper.DBUtil;
import edu.wtbu.pojo.FitnessCourse;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CourseDao {
    public List<FitnessCourse> queryCourses(String keyword, String bookingStatus) throws Exception {
        String sql = "SELECT c.course_id, c.course_name, c.course_desc, c.course_time, c.course_location, "
                + "c.coach_id, coach.name AS coach_name, c.course_price, c.course_capacity, "
                + "SUM(CASE WHEN b.booking_status IN ('已确认','待确认') THEN 1 ELSE 0 END) AS booked_count "
                + "FROM fitness_course c "
                + "LEFT JOIN coach ON c.coach_id = coach.coach_id "
                + "LEFT JOIN booking b ON c.course_id = b.course_id "
                + "WHERE c.course_name LIKE ? "
                + "AND (? = '' OR EXISTS (SELECT 1 FROM booking bx WHERE bx.course_id = c.course_id AND bx.booking_status = ?)) "
                + "GROUP BY c.course_id, c.course_name, c.course_desc, c.course_time, c.course_location, "
                + "c.coach_id, coach.name, c.course_price, c.course_capacity "
                + "ORDER BY c.course_time";
        List<FitnessCourse> result = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + (keyword == null ? "" : keyword.trim()) + "%");
            String status = bookingStatus == null ? "" : bookingStatus.trim();
            ps.setString(2, status);
            ps.setString(3, status);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    FitnessCourse c = new FitnessCourse();
                    c.setCourseId(rs.getString("course_id"));
                    c.setCourseName(rs.getString("course_name"));
                    c.setCourseDesc(rs.getString("course_desc"));
                    c.setCourseTime(String.valueOf(rs.getTimestamp("course_time")));
                    c.setCourseLocation(rs.getString("course_location"));
                    c.setCoachId(rs.getString("coach_id"));
                    c.setCoachName(rs.getString("coach_name"));
                    c.setCoursePrice(rs.getBigDecimal("course_price"));
                    c.setCourseCapacity(rs.getInt("course_capacity"));
                    c.setBookedCount(rs.getInt("booked_count"));
                    result.add(c);
                }
            }
        }
        return result;
    }

    public FitnessCourse findByCourseId(String courseId) throws Exception {
        String sql = "SELECT c.course_id, c.course_name, c.course_desc, c.course_time, c.course_location, "
                + "c.coach_id, coach.name AS coach_name, c.course_price, c.course_capacity, "
                + "SUM(CASE WHEN b.booking_status IN ('已确认','待确认') THEN 1 ELSE 0 END) AS booked_count "
                + "FROM fitness_course c "
                + "LEFT JOIN coach ON c.coach_id = coach.coach_id "
                + "LEFT JOIN booking b ON c.course_id = b.course_id "
                + "WHERE c.course_id = ? "
                + "GROUP BY c.course_id, c.course_name, c.course_desc, c.course_time, c.course_location, "
                + "c.coach_id, coach.name, c.course_price, c.course_capacity";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, courseId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    FitnessCourse c = new FitnessCourse();
                    c.setCourseId(rs.getString("course_id"));
                    c.setCourseName(rs.getString("course_name"));
                    c.setCourseDesc(rs.getString("course_desc"));
                    c.setCourseTime(String.valueOf(rs.getTimestamp("course_time")));
                    c.setCourseLocation(rs.getString("course_location"));
                    c.setCoachId(rs.getString("coach_id"));
                    c.setCoachName(rs.getString("coach_name"));
                    c.setCoursePrice(rs.getBigDecimal("course_price"));
                    c.setCourseCapacity(rs.getInt("course_capacity"));
                    c.setBookedCount(rs.getInt("booked_count"));
                    return c;
                }
            }
        }
        return null;
    }
}
