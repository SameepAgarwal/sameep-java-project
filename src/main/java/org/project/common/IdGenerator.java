package org.project.common;

import java.util.concurrent.atomic.AtomicLong;

public class IdGenerator {
    private final String prefix;
    private final AtomicLong counter;

    public IdGenerator(String prefix, long start){
        if(prefix == null || prefix.isBlank() || start < 1) throw new IllegalArgumentException("Invalid prefix: " + prefix + " or start: " + start);
        this.prefix = prefix;
        this.counter = new AtomicLong(start-1);
    }
    public String next(){
        long n = this.counter.incrementAndGet();
        return String.format("%s%04d", prefix, n);
    }
    public void continueFrom(long lastUsed){
        this.counter.accumulateAndGet(lastUsed, Math::max);
    }
}
