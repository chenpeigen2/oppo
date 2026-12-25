package io.grpc.internal;

import io.grpc.internal.BackoffPolicy;
import java.util.Random;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ExponentialBackoffPolicy implements BackoffPolicy {
    public double jitter;
    public long maxBackoffNanos;
    public double multiplier;
    public long nextBackoffNanos;
    public Random random;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Provider implements BackoffPolicy.Provider {
        @Override // io.grpc.internal.BackoffPolicy.Provider
        public BackoffPolicy get() {
            ExponentialBackoffPolicy exponentialBackoffPolicy = new ExponentialBackoffPolicy();
            exponentialBackoffPolicy.random = new Random();
            exponentialBackoffPolicy.maxBackoffNanos = 120000000000L;
            exponentialBackoffPolicy.multiplier = 1.6d;
            exponentialBackoffPolicy.jitter = 0.2d;
            exponentialBackoffPolicy.nextBackoffNanos = 1000000000L;
            return exponentialBackoffPolicy;
        }
    }

    public ExponentialBackoffPolicy setInitialBackoffNanos(long j) {
        return this;
    }

    public ExponentialBackoffPolicy setJitter(double d) {
        this.jitter = d;
        return this;
    }

    public ExponentialBackoffPolicy setMaxBackoffNanos(long j) {
        this.maxBackoffNanos = j;
        return this;
    }

    public ExponentialBackoffPolicy setMultiplier(double d) {
        this.multiplier = d;
        return this;
    }

    public ExponentialBackoffPolicy setRandom(Random random) {
        this.random = random;
        return this;
    }
}
