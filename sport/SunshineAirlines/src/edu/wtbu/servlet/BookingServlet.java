package edu.wtbu.servlet;

import edu.wtbu.helper.AuthUtil;
import edu.wtbu.helper.JsonUtil;
import edu.wtbu.service.CourseService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/booking")
public class BookingServlet extends HttpServlet {
    private final CourseService courseService = new CourseService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AuthUtil.isLoggedIn(req)) {
            AuthUtil.writeUnauthorized(resp, "请先登录后再查看预约信息。");
            return;
        }
        resp.setContentType("application/json;charset=UTF-8");
        Map<String, Object> result = new HashMap<>();
        try {
            String memberId = AuthUtil.hasRole(req, "member") ? AuthUtil.getMemberId(req) : req.getParameter("memberId");
            result.put("success", true);
            result.put("data", courseService.listBookings(memberId, req.getParameter("bookingStatus")));
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        resp.getWriter().write(JsonUtil.toJson(result));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AuthUtil.isLoggedIn(req)) {
            AuthUtil.writeUnauthorized(resp, "请先登录后再操作预约信息。");
            return;
        }
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");
        Map<String, Object> result = new HashMap<>();
        String action = req.getParameter("action");
        try {
            if ("book".equals(action)) {
                String memberId = AuthUtil.hasRole(req, "member") ? AuthUtil.getMemberId(req) : req.getParameter("memberId");
                result.put("success", courseService.bookCourse(memberId, req.getParameter("courseId")));
                result.put("message", "课程预约成功");
            } else if ("cancel".equals(action)) {
                if (AuthUtil.hasRole(req, "member")
                        && !courseService.isBookingOwnedByMember(req.getParameter("bookingId"), AuthUtil.getMemberId(req))) {
                    throw new IllegalArgumentException("只能取消当前会员自己的预约记录。");
                }
                result.put("success", courseService.cancelBooking(req.getParameter("bookingId")));
                result.put("message", "课程预约已取消");
            } else if ("confirm".equals(action)) {
                if (!AuthUtil.hasRole(req, "admin")) {
                    throw new IllegalArgumentException("只有管理员可以确认预约。");
                }
                result.put("success", courseService.confirmBooking(req.getParameter("bookingId")));
                result.put("message", "预约已确认");
            } else {
                result.put("success", false);
                result.put("message", "未知操作");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        resp.getWriter().write(JsonUtil.toJson(result));
    }
}
