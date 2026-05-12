package edu.wtbu.servlet;

import edu.wtbu.helper.AuthUtil;
import edu.wtbu.helper.JsonUtil;
import edu.wtbu.service.MemberService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private final MemberService memberService = new MemberService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AuthUtil.hasRole(req, "admin")) {
            AuthUtil.writeUnauthorized(resp, "请先使用管理员账号登录。");
            return;
        }
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");
        Map<String, Object> result = new HashMap<>();
        try {
            int rows = memberService.deleteInactiveMembers();
            result.put("success", true);
            result.put("message", "删除完成");
            result.put("deletedCount", rows);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        resp.getWriter().write(JsonUtil.toJson(result));
    }
}
