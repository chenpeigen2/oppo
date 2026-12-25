package kotlin.time;

import kotlin.time.TimeSource;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MonotonicTimeSource implements TimeSource.WithComparableMarks {
    public static final MonotonicTimeSource INSTANCE = new MonotonicTimeSource();
    public static final long zero = System.nanoTime();

    public static long read() {
        return System.nanoTime() - zero;
    }

    @Override // kotlin.time.TimeSource.WithComparableMarks, kotlin.time.TimeSource
    public final ComparableTimeMark markNow() {
        return TimeSource.Monotonic.ValueTimeMark.m11122boximpl(read());
    }

    public String toString() {
        return "TimeSource(System.nanoTime())";
    }

    @Override // kotlin.time.TimeSource.WithComparableMarks, kotlin.time.TimeSource
    public final TimeMark markNow() {
        return TimeSource.Monotonic.ValueTimeMark.m11122boximpl(read());
    }
}
