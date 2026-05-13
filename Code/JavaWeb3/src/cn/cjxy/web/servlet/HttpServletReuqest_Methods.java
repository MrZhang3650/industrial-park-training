package cn.cjxy.web.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： ZhangChenMing
 * @date： 周五 2025-9-26
 * @description：
 * @modifiedBy：
 * @version:
 */
@WebServlet("/HttpServletReuqest_Methods")
public class HttpServletReuqest_Methods extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //设置响应编码
        resp.setContentType("text/html;charset=utf-8");
        //输出到网页
        String method = req.getMethod();
        String requestURI = req.getRequestURI();
        String date =req.getHeader("Connection");
        //获取打印流对象
        resp.getWriter().println("method:"+method);
        resp.getWriter().println("requestURI:"+requestURI);
        resp.getWriter().println("date:"+date);
        System.out.println("servlet is servicing————————");
    }
}
