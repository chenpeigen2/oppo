package okio;

import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlin.time.DurationUnitKt__DurationUnitJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class Timeout {
    public static final Companion Companion = new Companion();
    public static final Timeout NONE = new Timeout$Companion$NONE$1();
    private volatile Object cancelMark;
    public long deadlineNanoTime;
    public boolean hasDeadline;
    public long timeoutNanos;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final Timeout timeout(Timeout timeout, long j, DurationUnit durationUnit) {
            return timeout.timeout(j, DurationUnitKt__DurationUnitJvmKt.toTimeUnit(durationUnit));
        }

        /* renamed from: timeout-HG0u8IE, reason: not valid java name */
        public final Timeout m11180timeoutHG0u8IE(Timeout timeout, long j) {
            return timeout.timeout(Duration.m11084getInWholeNanosecondsimpl(j), TimeUnit.NANOSECONDS);
        }
    }

    public void awaitSignal(Condition condition) throws InterruptedException, InterruptedIOException {
        try {
            boolean z = this.hasDeadline;
            long jDeadlineNanoTime = this.timeoutNanos;
            if (!z && jDeadlineNanoTime == 0) {
                condition.await();
                return;
            }
            if (z && jDeadlineNanoTime != 0) {
                jDeadlineNanoTime = Math.min(jDeadlineNanoTime, deadlineNanoTime() - System.nanoTime());
            } else if (z) {
                jDeadlineNanoTime = deadlineNanoTime() - System.nanoTime();
            }
            if (jDeadlineNanoTime <= 0) {
                throw new InterruptedIOException("timeout");
            }
            Object obj = this.cancelMark;
            if (condition.awaitNanos(jDeadlineNanoTime) <= 0 && this.cancelMark == obj) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    public Timeout clearDeadline() {
        this.hasDeadline = false;
        return this;
    }

    public Timeout clearTimeout() {
        this.timeoutNanos = 0L;
        return this;
    }

    public final Timeout deadline(long j, TimeUnit timeUnit) {
        if (j > 0) {
            return deadlineNanoTime(timeUnit.toNanos(j) + System.nanoTime());
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "duration <= 0: "));
        return null;
    }

    public final long deadlineNanoTime() {
        if (this.hasDeadline) {
            return this.deadlineNanoTime;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("No deadline");
        return 0L;
    }

    public final <T> T intersectWith(Timeout timeout, Function0 function0) {
        long j = this.timeoutNanos;
        Companion companion = Companion;
        long j2 = timeout.timeoutNanos;
        companion.getClass();
        if (j2 == 0 || (j != 0 && j2 >= j)) {
            j2 = j;
        }
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        timeout(j2, timeUnit);
        if (!this.hasDeadline) {
            if (timeout.hasDeadline) {
                deadlineNanoTime(timeout.deadlineNanoTime());
            }
            try {
                return (T) function0.invoke();
            } finally {
                timeout(j, timeUnit);
                if (timeout.hasDeadline) {
                    clearDeadline();
                }
            }
        }
        long jDeadlineNanoTime = deadlineNanoTime();
        if (timeout.hasDeadline) {
            deadlineNanoTime(Math.min(deadlineNanoTime(), timeout.deadlineNanoTime()));
        }
        try {
            return (T) function0.invoke();
        } finally {
            timeout(j, timeUnit);
            if (timeout.hasDeadline) {
                deadlineNanoTime(jDeadlineNanoTime);
            }
        }
    }

    public void throwIfReached() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.hasDeadline && this.deadlineNanoTime - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public Timeout timeout(long j, TimeUnit timeUnit) {
        if (j >= 0) {
            this.timeoutNanos = timeUnit.toNanos(j);
            return this;
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) MultiSelectionLayout$$ExternalSyntheticOutline0.m(j, "timeout < 0: "));
        return null;
    }

    public void waitUntilNotified(Object obj) throws InterruptedException, InterruptedIOException {
        try {
            boolean z = this.hasDeadline;
            long jDeadlineNanoTime = this.timeoutNanos;
            if (!z && jDeadlineNanoTime == 0) {
                obj.wait();
                return;
            }
            long jNanoTime = System.nanoTime();
            if (z && jDeadlineNanoTime != 0) {
                jDeadlineNanoTime = Math.min(jDeadlineNanoTime, deadlineNanoTime() - jNanoTime);
            } else if (z) {
                jDeadlineNanoTime = deadlineNanoTime() - jNanoTime;
            }
            if (jDeadlineNanoTime <= 0) {
                throw new InterruptedIOException("timeout");
            }
            Object obj2 = this.cancelMark;
            long j = jDeadlineNanoTime / 1000000;
            obj.wait(j, (int) (jDeadlineNanoTime - (1000000 * j)));
            if (System.nanoTime() - jNanoTime >= jDeadlineNanoTime && this.cancelMark == obj2) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    public Timeout deadlineNanoTime(long j) {
        this.hasDeadline = true;
        this.deadlineNanoTime = j;
        return this;
    }
}
