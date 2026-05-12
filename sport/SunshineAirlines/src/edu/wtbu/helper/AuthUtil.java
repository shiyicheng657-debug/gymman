package edu.wtbu.helper;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AuthUtil {
    private AuthUtil() {
    }

    public static boolean isLoggedIn(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        return session != null && session.getAttribute("role") != null;
    }

    public static boolean hasRole(HttpServletRequest req, String role) {
        HttpSession session = req.getSession(false);
        return session != null && role.equals(session.getAttribute("role"));
    }

    public static String getRole(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        return session == null ? null : (String) session.getAttribute("role");
    }

    public static String getMemberId(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        return session == null ? null : (String) session.getAttribute("memberId");
    }

    public static void writeUnauthorized(HttpServletResponse resp, String message) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        Map<String, Object> result = new HashMap<>();
        result.put("success", false);
        result.put("message", message);
        resp.getWriter().write(JsonUtil.toJson(result));
    }
}
