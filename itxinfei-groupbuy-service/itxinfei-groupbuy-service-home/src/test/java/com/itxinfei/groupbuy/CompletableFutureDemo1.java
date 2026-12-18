package com.itxinfei.groupbuy;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// runAsync方法不支持返回值
public class CompletableFutureDemo1 {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(CompletableFutureDemo1.class);

    public static void main(String[] args) {
        //创建线程池
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        log.info("main begin....");
        //CompletableFuture创建异步对象
        CompletableFuture<Void> completableFuture = CompletableFuture.runAsync(() -> {
            log.info("当前线程："+Thread.currentThread().getName());
            int result = 1024;
            log.info("result:"+result);
        }, executorService);
        log.info("main over....");
    }

}
