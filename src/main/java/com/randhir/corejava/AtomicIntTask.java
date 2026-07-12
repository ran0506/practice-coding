package com.randhir.corejava;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public class AtomicIntTask implements Callable {

    private static AtomicInteger counter = new AtomicInteger(0);

    @Override
    public Integer call() throws Exception {
        return counter.incrementAndGet();
    }
}
