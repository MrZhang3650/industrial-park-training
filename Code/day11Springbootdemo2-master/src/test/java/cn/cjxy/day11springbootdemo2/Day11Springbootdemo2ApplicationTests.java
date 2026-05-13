package cn.cjxy.day11springbootdemo2;

import org.junit.jupiter.api.Test;//junit 5
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest//SpringBoot查找带 @SpringBootApplication 注解的主配置类，并使用该类启动 Spring 应用程序上下文，这样我们就可以使用SpringBoot的一些核心功能了
class Day11Springbootdemo2ApplicationTests {

    @Test
    void contextLoads() {
        System.out.println("这是一个测试类");
    }

}
