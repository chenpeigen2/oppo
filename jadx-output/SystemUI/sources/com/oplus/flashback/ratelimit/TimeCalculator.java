package com.oplus.flashback.ratelimit;

import com.oplus.flashback.base.Preconditions;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TimeCalculator {
    public static final Companion Companion = new Companion();
    public long elapsedNanos;
    public boolean isRunning;
    public long startTick;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final TimeCalculator createStart() {
            TimeCalculator timeCalculator = new TimeCalculator();
            Preconditions.INSTANCE.checkState(!timeCalculator.isRunning, "This TimeCalculator is already running.");
            timeCalculator.isRunning = true;
            TimeCalculator.Companion.getClass();
            timeCalculator.startTick = System.nanoTime();
            return timeCalculator;
        }
    }

    public long duration(TimeUnit timeUnit) {
        long jNanoTime;
        if (this.isRunning) {
            Companion.getClass();
            jNanoTime = (System.nanoTime() - this.startTick) + this.elapsedNanos;
        } else {
            jNanoTime = this.elapsedNanos;
        }
        return timeUnit.convert(jNanoTime, TimeUnit.NANOSECONDS);
    }

    public final TimeCalculator restart() {
        this.isRunning = false;
        this.elapsedNanos = 0L;
        return this;
    }

    public void sleepUninterrupted(long j, TimeUnit timeUnit) {
        if (j <= 0) {
            return;
        }
        long nanos = timeUnit.toNanos(j);
        long jNanoTime = System.nanoTime() + nanos;
        while (true) {
            try {
                TimeUnit.NANOSECONDS.sleep(nanos);
                return;
            } catch (InterruptedException unused) {
                nanos = jNanoTime - System.nanoTime();
            }
        }
    }

    public final TimeCalculator stop() {
        Preconditions.INSTANCE.checkState(this.isRunning, "This TimeCalculator is already stopped.");
        this.isRunning = false;
        long j = this.elapsedNanos;
        Companion.getClass();
        this.elapsedNanos = (System.nanoTime() - this.startTick) + j;
        return this;
    }

    public String toString() {
        return "TimeCalculator=[" + this.startTick + ", duration=" + duration(TimeUnit.SECONDS) + "s]";
    }
}
