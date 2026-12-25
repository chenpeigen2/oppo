package io.grpc.internal;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AtomicLongCounter implements LongCounter {
    public AtomicLong counter;

    @Override // io.grpc.internal.LongCounter
    public final void add() {
        this.counter.getAndAdd(1L);
    }

    @Override // io.grpc.internal.LongCounter
    public final long value() {
        return this.counter.get();
    }
}
