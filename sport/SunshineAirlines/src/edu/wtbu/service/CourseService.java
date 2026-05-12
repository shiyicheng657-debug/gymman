package edu.wtbu.service;

import edu.wtbu.dao.BookingDao;
import edu.wtbu.dao.CourseDao;
import edu.wtbu.dao.MemberDao;
import edu.wtbu.pojo.Booking;
import edu.wtbu.pojo.FitnessCourse;
import edu.wtbu.pojo.Member;

import java.util.List;

public class CourseService {
    private final CourseDao courseDao = new CourseDao();
    private final BookingDao bookingDao = new BookingDao();
    private final MemberDao memberDao = new MemberDao();

    public List<FitnessCourse> queryCourses(String keyword, String bookingStatus) throws Exception {
        return courseDao.queryCourses(keyword, bookingStatus);
    }

    public boolean bookCourse(String memberId, String courseId) throws Exception {
        Member member = memberDao.findById(memberId);
        if (member == null) {
            throw new IllegalArgumentException("会员ID不存在，无法预约课程。");
        }
        if (!"活跃".equals(member.getMemberStatus())) {
            throw new IllegalArgumentException("只有活跃状态会员可以预约课程。");
        }

        FitnessCourse course = courseDao.findByCourseId(courseId);
        if (course == null) {
            throw new IllegalArgumentException("课程ID不存在，无法完成预约。");
        }
        if (bookingDao.existsActiveBooking(memberId, courseId)) {
            throw new IllegalArgumentException("该会员已预约该课程，请勿重复预约。");
        }
        if (course.getBookedCount() != null && course.getCourseCapacity() != null
                && course.getBookedCount() >= course.getCourseCapacity()) {
            throw new IllegalArgumentException("该课程预约人数已满，请选择其他课程。");
        }
        return bookingDao.bookCourse(memberId, courseId) > 0;
    }

    public boolean cancelBooking(String bookingId) throws Exception {
        return bookingDao.cancelBooking(bookingId) > 0;
    }

    public boolean confirmBooking(String bookingId) throws Exception {
        return bookingDao.confirmBooking(bookingId) > 0;
    }

    public List<Booking> listBookings(String memberId, String bookingStatus) throws Exception {
        return bookingDao.listBookings(memberId, bookingStatus);
    }

    public boolean isBookingOwnedByMember(String bookingId, String memberId) throws Exception {
        return bookingDao.isBookingOwnedByMember(bookingId, memberId);
    }
}
