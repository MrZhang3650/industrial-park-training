package cn.cjxy.web.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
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
@WebServlet("/reqParam")
public class RequestParamMethods extends HelloServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //设置编码格式
        req.setCharacterEncoding("UTF-8");
        //获取请求参数
        String name = req.getParameter("name");
        String gender = req.getParameter("gender");
        String city = req.getParameter("city");
        String[] hobbies = req.getParameterValues("hobby");
        System.out.println(name+gender+city);
        for (String hobby : hobbies) {
            System.out.println(hobby);
        }
    }
}
