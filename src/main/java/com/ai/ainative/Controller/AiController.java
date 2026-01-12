package com.ai.ainative.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

//使用虚拟线程池
@RestController
public class AiController {
    @Autowired
    private ExecutorService virtualExecutor;

    public AiController(@Qualifier("virtualExecutor") ExecutorService virtualExecutor) {
        this.virtualExecutor = virtualExecutor;
    }

    @GetMapping("/ai/chat")
    public String chat(@RequestParam String prompt) throws Exception {
        //把任务提交给虚拟线程池执行
        Future<String> future = virtualExecutor.submit(() -> {
            //模拟调用AI模型
            Thread.sleep(2000);
            return "AI response for: " + prompt;
        });
        return future.get();
    }

}
