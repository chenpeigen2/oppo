package com.oplus.flashback.ratelimit;

import java.util.Arrays;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmoothRateLimiter extends RateLimiter {
    public long lastResyncMicros;
    public final double maxBurstSeconds;
    public double maxPermits;
    public double stableIntervalMicros;
    public double storedPermits;

    public SmoothRateLimiter(double d, TimeCalculator timeCalculator) {
        super(timeCalculator);
        this.maxBurstSeconds = d;
    }

    @Override // com.oplus.flashback.ratelimit.RateLimiter
    public final double doGetRate() {
        return 1000000.0d / this.stableIntervalMicros;
    }

    @Override // com.oplus.flashback.ratelimit.RateLimiter
    public final void doSetRate(long j, double d) {
        resync(j);
        this.stableIntervalMicros = 1000000.0d / d;
        double d2 = this.maxPermits;
        double d3 = this.maxBurstSeconds * d;
        this.maxPermits = d3;
        if (d2 != Double.POSITIVE_INFINITY && d2 != 0.0d) {
            d3 = (this.storedPermits * d3) / d2;
        }
        this.storedPermits = d3;
    }

    @Override // com.oplus.flashback.ratelimit.RateLimiter
    public final long queryEarliestAvailable() {
        return this.lastResyncMicros;
    }

    @Override // com.oplus.flashback.ratelimit.RateLimiter
    public final long reserveEarliestAvailable(int i, long j) {
        resync(j);
        long j2 = this.lastResyncMicros;
        double d = this.storedPermits;
        double d2 = i;
        double d3 = d > d2 ? d2 : d;
        long j3 = (long) ((d2 - d3) * this.stableIntervalMicros);
        long j4 = j2 + j3;
        if ((j3 ^ j2) >= 0 && (j4 ^ j2) < 0) {
            j4 = Long.MAX_VALUE + ((j4 >>> 63) ^ 1);
        }
        this.lastResyncMicros = j4;
        this.storedPermits = d - d3;
        return j2;
    }

    public final void resync(long j) {
        if (j > this.lastResyncMicros) {
            this.storedPermits = Math.min(this.maxPermits, ((j - r0) / this.stableIntervalMicros) + this.storedPermits);
            this.lastResyncMicros = j;
        }
    }

    @Override // com.oplus.flashback.ratelimit.RateLimiter
    public String toString() {
        long jNanoTime;
        TimeCalculator timeCalculator = getTimeCalculator();
        if (timeCalculator.isRunning) {
            TimeCalculator.Companion.getClass();
            jNanoTime = (System.nanoTime() - timeCalculator.startTick) + timeCalculator.elapsedNanos;
        } else {
            jNanoTime = timeCalculator.elapsedNanos;
        }
        resync(jNanoTime / 1000);
        return String.format(Locale.ROOT, "RateLimiter[rate=%3.1f, storedPermits=%3.1f, maxPermits=%3.1f]  " + getTimeCalculator(), Arrays.copyOf(new Object[]{Double.valueOf(getRate()), Double.valueOf(this.storedPermits), Double.valueOf(this.maxPermits)}, 3));
    }
}
