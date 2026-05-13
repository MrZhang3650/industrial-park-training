package cn.cjxy.web.servlet;

import javax.servlet.ServletConfig;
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
@WebServlet("/life")
public class ServletLifeCycle_methods  extends HttpServlet {
    //构造方法
    public ServletLifeCycle_methods(){
        System.out.println("servlet is created------");
    }

    //初始化方法
    @Override
    public void init(ServletConfig config) throws ServletException {
        System.out.println("servlet is invited------");
    }

    /**
     * 方法	        作用	                运行次数
     * 构造方法	在对象实例化的时候执行	        1次
     * void init(ServletConfig config)	在初始化的时候执行	1次
     * void service(ServletRequest req, ServletResponse res)	每次请求都会执行	n次
     * void destroy()	在服务器关闭的时候	1次
     * @param req
     * @param resp
     */
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //设置响应编码
        resp.setContentType("text/html;charset=utf-8");
        //往网页输出信息
        //获取打印流对象
        resp.getWriter().print("<h1>servlet的生命周期</h1>");
        System.out.println("servlet is servicing------");
    }
    //销毁方法   在服务器关闭的时候	1次
    @Override
    public void destroy() {
        System.out.println("servlet is destroyed------");
    }
}