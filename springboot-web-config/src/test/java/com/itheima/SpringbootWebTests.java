package com.itheima;

import com.example.TokenParser;
import com.itheima.utils.AliyunOSSOperator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
class SpringbootWebTests {
    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @Autowired
    private TokenParser tokenParser;

    @Test
    public void testTokenParser() {
        tokenParser.parse();
    }

    @Test
    public void testScope() {
        for (int i = 0; i < 1000; i++) {
            Object deptController = applicationContext.getBean("deptController");
            System.out.println(deptController);

        }
    }

    @Test
    public void testAliyunOSSOperator() throws Exception {
        aliyunOSSOperator.upload(new byte[0], "test.txt");
    }


}
