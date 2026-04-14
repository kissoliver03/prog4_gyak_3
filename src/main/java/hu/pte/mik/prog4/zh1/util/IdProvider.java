package hu.pte.mik.prog4.zh1.util;

import java.util.concurrent.atomic.AtomicLong;

public class IdProvider {
    private final static IdProvider instance = new IdProvider();

    private final AtomicLong id = new AtomicLong(0L);

    public static IdProvider getInstance(){
        return instance;
    }

    public Long getNewId(){
        return this.id.incrementAndGet();
    }
}
