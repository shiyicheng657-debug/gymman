package edu.wtbu.dao;

import edu.wtbu.helper.DBUtil;
import edu.wtbu.pojo.Booking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BookingDao {
    public int bookCourse(String memberId, String courseId) throws Exception {
        String sql = "INSERT INTO booking(booking_id,member_id,course_id,booking_date,booking_status) VALUES(?,?,?,?,?)";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, createBookingId());
            ps.setString(2, memberId);
            ps.setString(3, courseId);
            ps.setTimestamp(4, new java.sql.Timestamp(System.currentTimeMillis()));
            ps.setString(5, "待确认");
            return ps.executeUpdate();
        }
    }

    private String createBookingId() {
        return "B" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
    }

    public int confirmBooking(String bookingId) throws Exception {
        String sql = "UPDATE booking SET booking_status='已确认' WHERE booking_id=? AND booking_status='待确认'";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bookingId);
            return ps.executeUpdate();
        }
    }

    public int cancelBooking(String bookingId) throws Exception {
        String sql = "UPDATE booking SET booking_status='取消' WHERE booking_id=?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bookingId);
            return ps.executeUpdate();
        }
    }

    public boolean existsActiveBooking(String memberId, String courseId) throws Exception {
        String sql = "SELECT COUNT(*) FROM booking WHERE member_id = ? AND course_id = ? AND booking_status IN ('已确认','待确认')";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, memberId);
            ps.setString(2, courseId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public List<Booking> listBookings(String memberId, String bookingStatus) throws Exception {
        StringBuilder sql = new StringBuilder("SELECT booking_id, member_id, course_id, booking_date, booking_status FROM booking WHERE 1=1");
        List<String> params = new ArrayList<>();
        if (memberId != null && !memberId.trim().isEmpty()) {
            sql.append(" AND member_id = ?");
            params.add(memberId.trim());
        }
        if (bookingStatus != null && !bookingStatus.trim().isEmpty()) {
            sql.append(" AND booking_status = ?");
            params.add(bookingStatus.trim());
        }
        sql.append(" ORDER BY booking_date DESC");

        List<Booking> result = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setString(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Booking booking = new Booking();
                    booking.setBookingId(rs.getString("booking_id"));
                    booking.setMemberId(rs.getString("member_id"));
                    booking.setCourseId(rs.getString("course_id"));
                    booking.setBookingDate(String.valueOf(rs.getTimestamp("booking_date")));
                    booking.setBookingStatus(rs.getString("booking_status"));
                    result.add(booking);
                }
            }
        }
        return result;
    }

    public boolean isBookingOwnedByMember(String bookingId, String memberId) throws Exception {
        String sql = "SELECT COUNT(*) FROM booking WHERE booking_id = ? AND member_id = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bookingId);
            ps.setString(2, memberId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
}
