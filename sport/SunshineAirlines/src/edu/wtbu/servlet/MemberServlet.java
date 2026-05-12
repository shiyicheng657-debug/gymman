package edu.wtbu.servlet;

import edu.wtbu.helper.AuthUtil;
import edu.wtbu.helper.JsonUtil;
import edu.wtbu.pojo.Member;
import edu.wtbu.service.MemberService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/member")
public class MemberServlet extends HttpServlet {
    private final MemberService memberService = new MemberService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AuthUtil.hasRole(req, "admin")) {
            AuthUtil.writeUnauthorized(resp, "请先使用管理员账号登录。");
            return;
        }
        resp.setContentType("application/json;charset=UTF-8");
        Map<String, Object> result = new HashMap<>();
        try {
            result.put("success", true);
            result.put("data", memberService.listMembers());
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        resp.getWriter().write(JsonUtil.toJson(result));
    }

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
            Member m = new Member();
            m.setMemberId(req.getParameter("memberId"));
            m.setName(req.getParameter("name"));
            m.setGender(req.getParameter("gender"));
            m.setBirthDate(req.getParameter("birthDate"));
            m.setPhone(req.getParameter("phone"));
            m.setEmail(req.getParameter("email"));
            m.setRegisterDate(LocalDate.now().toString());
            m.setMemberLevel(req.getParameter("memberLevel"));
            m.setMemberStatus(req.getParameter("memberStatus"));
            m.setEmergencyContact(req.getParameter("emergencyContact"));
            m.setOtherInfo(req.getParameter("otherInfo"));
            result.put("success", memberService.addMember(m));
            result.put("message", "会员信息录入成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        resp.getWriter().write(JsonUtil.toJson(result));
    }
}
