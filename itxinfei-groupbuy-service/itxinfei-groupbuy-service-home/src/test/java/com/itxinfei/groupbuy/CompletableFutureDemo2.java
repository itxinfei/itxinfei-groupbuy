package com.itxinfei.groupbuy;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// supplyAsync可以支持返回值
public class CompletableFutureDemo2 {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(CompletableFutureDemo2.class);

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        //创建线程池
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        log.info("main begin....");
        //CompletableFuture创建异步对象
        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
            log.info("当前线程："+Thread.currentThread().getName());
            int value = 1024;
            log.info("value: "+value);
            return value;
        }, executorService);
        Integer value = future.get();
        log.info("main over :"+value);
    }

}
