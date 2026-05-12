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

@WebServlet("/course")
public class CourseServlet extends HttpServlet {
    private final CourseService courseService = new CourseService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AuthUtil.isLoggedIn(req)) {
            AuthUtil.writeUnauthorized(resp, "请先登录后再查询课程。");
            return;
        }
        resp.setContentType("application/json;charset=UTF-8");
        Map<String, Object> result = new HashMap<>();
        try {
            String keyword = req.getParameter("keyword");
            String bookingStatus = req.getParameter("bookingStatus");
            result.put("success", true);
            result.put("data", courseService.queryCourses(keyword, bookingStatus));
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        resp.getWriter().write(JsonUtil.toJson(result));
    }
}
