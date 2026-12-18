package com.itxinfei.groupbuy;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// 组合
public class CompletableFutureDemo5 {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(CompletableFutureDemo5.class);

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        //创建线程池
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        //1 任务1 返回结果 1024
        CompletableFuture<Integer> futureA = CompletableFuture.supplyAsync(() -> {
            log.info("{} :begin..", Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            int value = 1024;
            log.info("任务1：{}", value);
            log.info("{} :end..", Thread.currentThread().getName());
            return value;
        }, executorService);

        //2 任务2 返回结果 200
        CompletableFuture<Integer> futureB = CompletableFuture.supplyAsync(() -> {
            log.info("{} :begin..", Thread.currentThread().getName());
            int value = 200;
            log.info("任务2：{}", value);
            log.info("{} :end..", Thread.currentThread().getName());
            return value;
        }, executorService);

        CompletableFuture<Void> all = CompletableFuture.allOf(futureA, futureB);
        all.get();
        log.info("over......");
    }

}
