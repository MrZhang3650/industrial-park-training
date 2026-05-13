package cn.cjxy.web.servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： ZhangChenMing
 * @date： 周六 2025-9-27
 * @description：
 * @modifiedBy：
 * @version:
 */
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 获取表单参数
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 验证逻辑
        if ("zhangsan".equals(username) && "123456".equals(password)) {
            // 保存用户信息到请求域
            request.setAttribute("username", username);
            // 转发到成功页面
            request.getRequestDispatcher("/success.jsp").forward(request, response);
        } else {
            // 重定向到失败页面
            response.sendRedirect(request.getContextPath() + "/error.html");
        }
    }
}