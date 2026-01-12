package com.ai.ainative.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController//方法返回值会自动序列化为 JSON 或 XML 格式并响应给客户端
//专门用于构建 REST API 接口
public class ThreadTestController {
    @GetMapping("/test/thread")
    public String testInfo(){
        return Thread.currentThread().toString();//获取当前线程信息
    }

}
