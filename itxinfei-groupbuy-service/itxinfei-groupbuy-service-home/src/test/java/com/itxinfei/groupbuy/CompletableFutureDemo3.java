package com.itxinfei.groupbuy;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// 计算完成回调
public class CompletableFutureDemo3 {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(CompletableFutureDemo3.class);

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        //创建线程池
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        log.info("main begin....");
        //CompletableFuture创建异步对象
        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
            log.info("当前线程："+Thread.currentThread().getName());
            int value = 1024/0;
            log.info("value: "+value);
            return value;
        }, executorService).whenComplete((rs,exception)->{
            log.info("whenComplete: "+rs);
            log.info("exception: "+exception);
        });

        log.info("main over ....");
    }

}
