package cn.cjxy.web.servlet.demo1;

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
@WebServlet("/one")
public class OneServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //往作用域存值
        req.setAttribute("user","jack");
        //转发到另一个TwoServlet
        req.getRequestDispatcher("/two").forward(req,resp);
        /*
        RequestDispatcher中的方法
        ● forward(ServletRequest request, ServletResponse Response)：将请求跳转到分发器指定的地方；
        ● include(ServletRequest request, ServletResponse Response)：收集分发器指定的请求的响应结果；
         */
    }
}