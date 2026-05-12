package edu.wtbu.servlet;

import edu.wtbu.helper.JsonUtil;
import edu.wtbu.pojo.AdminAccount;
import edu.wtbu.pojo.Member;
import edu.wtbu.service.AuthService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/auth")
public class AuthServlet extends HttpServlet {
    private final AuthService authService = new AuthService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        Map<String, Object> result = new HashMap<>();
        HttpSession session = req.getSession(false);
        boolean loggedIn = session != null && session.getAttribute("role") != null;
        result.put("success", true);
        result.put("loggedIn", loggedIn);
        if (loggedIn) {
            result.put("role", session.getAttribute("role"));
            result.put("displayName", session.getAttribute("displayName"));
            result.put("memberId", session.getAttribute("memberId"));
        }
        resp.getWriter().write(JsonUtil.toJson(result));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");
        Map<String, Object> result = new HashMap<>();
        String action = req.getParameter("action");
        try {
            if ("adminLogin".equals(action)) {
                AdminAccount admin = authService.adminLogin(req.getParameter("username"), req.getParameter("password"));
                HttpSession session = req.getSession(true);
                session.setAttribute("role", "admin");
                session.setAttribute("displayName", admin.getDisplayName());
                session.removeAttribute("memberId");
                result.put("success", true);
                result.put("message", "管理员登录成功");
                result.put("role", "admin");
            } else if ("memberLogin".equals(action)) {
                Member member = authService.memberLogin(req.getParameter("memberId"), req.getParameter("phone"));
                HttpSession session = req.getSession(true);
                session.setAttribute("role", "member");
                session.setAttribute("displayName", member.getName());
                session.setAttribute("memberId", member.getMemberId());
                result.put("success", true);
                result.put("message", "会员登录成功");
                result.put("role", "member");
                result.put("memberId", member.getMemberId());
            } else if ("logout".equals(action)) {
                HttpSession session = req.getSession(false);
                if (session != null) {
                    session.invalidate();
                }
                result.put("success", true);
                result.put("message", "已退出登录");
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
