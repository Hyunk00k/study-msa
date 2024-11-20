package com.gosh.dev.api;

import lombok.extern.log4j.Log4j2;

@Log4j2
public class Worker implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            int rand = (int) (Math.random() * 1000) + 1;

            try {
                Thread.sleep(rand);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log.error("Thread was interrupted during sleep", e);
                break;
            }

            log.info("Run {} times, delay {} ms", i + 1, rand);
        }

    }
}