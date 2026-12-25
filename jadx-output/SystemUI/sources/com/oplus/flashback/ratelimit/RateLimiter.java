package com.oplus.flashback.ratelimit;

import com.oplus.flashback.base.Preconditions;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class RateLimiter {
    public static final Companion Companion = new Companion();
    private final ReentrantLock mutex = new ReentrantLock();
    private final TimeCalculator timeCalculator;

    public RateLimiter(TimeCalculator timeCalculator) {
        this.timeCalculator = timeCalculator;
    }

    public static final RateLimiter create(double d, double d2, TimeCalculator timeCalculator) {
        return Companion.create(d, d2, timeCalculator);
    }

    public abstract double doGetRate();

    public abstract void doSetRate(long j, double d);

    public final double getRate() {
        double dDoGetRate;
        synchronized (this.mutex) {
            dDoGetRate = doGetRate();
        }
        return dDoGetRate;
    }

    public final TimeCalculator getTimeCalculator() {
        return this.timeCalculator;
    }

    public abstract long queryEarliestAvailable();

    public abstract long reserveEarliestAvailable(int i, long j);

    public final void setRate(double d) {
        long jNanoTime;
        Preconditions.INSTANCE.checkArgument(d > 0.0d && !Double.isNaN(d), "rate must be positive");
        synchronized (this.mutex) {
            TimeCalculator timeCalculator = this.timeCalculator;
            if (timeCalculator.isRunning) {
                TimeCalculator.Companion.getClass();
                jNanoTime = (System.nanoTime() - timeCalculator.startTick) + timeCalculator.elapsedNanos;
            } else {
                jNanoTime = timeCalculator.elapsedNanos;
            }
            doSetRate(jNanoTime / 1000, d);
        }
    }

    public String toString() {
        return String.format(Locale.ROOT, "RateLimiter[stableRate=%3.1f qps]", Arrays.copyOf(new Object[]{Double.valueOf(getRate())}, 1));
    }

    public final boolean tryAcquire(int i, long j, TimeUnit timeUnit) {
        long jNanoTime;
        Companion.getClass();
        Preconditions.INSTANCE.checkArgument(i > 0, "Requested permits (" + i + ") must be positive");
        long jMax = Long.max(timeUnit.toMicros(j), 0L);
        synchronized (this.mutex) {
            TimeCalculator timeCalculator = this.timeCalculator;
            if (timeCalculator.isRunning) {
                TimeCalculator.Companion.getClass();
                jNanoTime = (System.nanoTime() - timeCalculator.startTick) + timeCalculator.elapsedNanos;
            } else {
                jNanoTime = timeCalculator.elapsedNanos;
            }
            long j2 = jNanoTime / 1000;
            if (queryEarliestAvailable() - jMax > j2) {
                return false;
            }
            this.timeCalculator.sleepUninterrupted(Long.max(reserveEarliestAvailable(i, j2) - j2, 0L), timeUnit);
            return true;
        }
    }

    public static final RateLimiter create(double d, double d2) {
        return Companion.create(d, d2);
    }

    public static final RateLimiter create(double d) {
        return Companion.create(d);
    }

    public static final RateLimiter create(double d, TimeCalculator timeCalculator) {
        return Companion.create(d, timeCalculator);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final RateLimiter create(double d, double d2) {
            return create(d, d2, TimeCalculator.Companion.createStart());
        }

        public final RateLimiter create(double d, TimeCalculator timeCalculator) {
            return create(d, 1.0d, timeCalculator);
        }

        public final RateLimiter create(double d) {
            return create(d, 1.0d);
        }

        public final RateLimiter create(double d, double d2, TimeCalculator timeCalculator) {
            SmoothRateLimiter smoothRateLimiter = new SmoothRateLimiter(d2, timeCalculator);
            smoothRateLimiter.setRate(d);
            return smoothRateLimiter;
        }
    }

    public final boolean tryAcquire(long j, TimeUnit timeUnit) {
        return tryAcquire(1, j, timeUnit);
    }
}
