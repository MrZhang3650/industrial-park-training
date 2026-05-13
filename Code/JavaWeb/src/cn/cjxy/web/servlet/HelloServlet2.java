package cn.cjxy.web.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Created with IntelliJ IDEA.
 * 基于注解配置
 * @author： ZhangChenMing
 * @date： 周五 2025-9-26
 * @description：
 * @modifiedBy：
 * @version:
 */
@WebServlet(name = "helloServlet2",urlPatterns = "/hello2")
public class HelloServlet2 extends HelloServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //设置响应编码
        resp.setContentType("text/html;charset=utf-8");
        //输出响应
        resp.getWriter().print("<h1>hello tomcat----基于注解配置</h1>");
    }
}
