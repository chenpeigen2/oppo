package io.grpc;

import java.util.Arrays;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Deadline implements Comparable {
    public static final long MIN_OFFSET = -3153600000000000000L;
    public static final SystemTicker SYSTEM_TICKER = new SystemTicker();
    public long deadlineNanos;
    public volatile boolean expired;
    public Ticker ticker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SystemTicker extends Ticker {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Ticker {
    }

    public static Ticker getSystemTicker() {
        return SYSTEM_TICKER;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Deadline deadline) {
        if (this.ticker == deadline.ticker) {
            long j = this.deadlineNanos - deadline.deadlineNanos;
            if (j < 0) {
                return -1;
            }
            return j > 0 ? 1 : 0;
        }
        StringBuilder sb = new StringBuilder("Tickers (");
        sb.append(this.ticker);
        Ticker ticker = deadline.ticker;
        sb.append(" and ");
        sb.append(ticker);
        sb.append(") don't match. Custom Ticker should only be used in tests!");
        throw new AssertionError(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Deadline)) {
            return false;
        }
        Deadline deadline = (Deadline) obj;
        Ticker ticker = this.ticker;
        Ticker ticker2 = deadline.ticker;
        if (ticker != null ? ticker == ticker2 : ticker2 == null) {
            return this.deadlineNanos == deadline.deadlineNanos;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.asList(this.ticker, Long.valueOf(this.deadlineNanos)).hashCode();
    }

    public final long timeRemaining() {
        ((SystemTicker) this.ticker).getClass();
        long jNanoTime = System.nanoTime();
        if (!this.expired && this.deadlineNanos - jNanoTime <= 0) {
            this.expired = true;
        }
        return this.deadlineNanos - jNanoTime;
    }

    public final String toString() {
        long jTimeRemaining = timeRemaining();
        long jAbs = Math.abs(jTimeRemaining) / 1000000000;
        long jAbs2 = Math.abs(jTimeRemaining) % 1000000000;
        StringBuilder sb = new StringBuilder();
        if (jTimeRemaining < 0) {
            sb.append('-');
        }
        sb.append(jAbs);
        if (jAbs2 > 0) {
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb.append("s from now");
        if (this.ticker != SYSTEM_TICKER) {
            sb.append(" (ticker=" + this.ticker + ")");
        }
        return sb.toString();
    }
}
