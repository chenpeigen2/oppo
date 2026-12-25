package kotlin.time;

import java.lang.invoke.VarHandle;
import kotlin.time.ComparableTimeMark;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface TimeSource {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface WithComparableMarks extends TimeSource {
        @Override // kotlin.time.TimeSource
        ComparableTimeMark markNow();

        @Override // kotlin.time.TimeSource
        /* synthetic */ TimeMark markNow();
    }

    TimeMark markNow();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Monotonic implements WithComparableMarks {
        public static final Monotonic INSTANCE = new Monotonic();

        @Override // kotlin.time.TimeSource.WithComparableMarks, kotlin.time.TimeSource
        public final ComparableTimeMark markNow() {
            MonotonicTimeSource.INSTANCE.getClass();
            return ValueTimeMark.m11122boximpl(MonotonicTimeSource.read());
        }

        public String toString() {
            return MonotonicTimeSource.INSTANCE.toString();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ValueTimeMark implements ComparableTimeMark {
            public long reading;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ ValueTimeMark m11122boximpl(long j) {
                ValueTimeMark valueTimeMark = new ValueTimeMark();
                valueTimeMark.reading = j;
                VarHandle.storeStoreFence();
                return valueTimeMark;
            }

            /* renamed from: compareTo-impl, reason: not valid java name */
            public static int m11123compareToimpl(long j, ComparableTimeMark comparableTimeMark) {
                return m11122boximpl(j).compareTo(comparableTimeMark);
            }

            /* renamed from: minus-UwyO8pc, reason: not valid java name */
            public static long m11124minusUwyO8pc(long j, ComparableTimeMark comparableTimeMark) {
                if (comparableTimeMark instanceof ValueTimeMark) {
                    long j2 = ((ValueTimeMark) comparableTimeMark).reading;
                    MonotonicTimeSource.INSTANCE.getClass();
                    return LongSaturatedMathKt.saturatingOriginsDiff(j, j2, DurationUnit.NANOSECONDS);
                }
                throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) ("ValueTimeMark(reading=" + j + ')')) + " and " + comparableTimeMark);
            }

            @Override // kotlin.time.TimeMark
            /* renamed from: elapsedNow-UwyO8pc */
            public final long mo11071elapsedNowUwyO8pc() {
                long j = this.reading;
                MonotonicTimeSource.INSTANCE.getClass();
                return LongSaturatedMathKt.saturatingDiff(MonotonicTimeSource.read(), j, DurationUnit.NANOSECONDS);
            }

            @Override // kotlin.time.ComparableTimeMark
            public final boolean equals(Object obj) {
                return (obj instanceof ValueTimeMark) && this.reading == ((ValueTimeMark) obj).reading;
            }

            public final int hashCode() {
                return Long.hashCode(this.reading);
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* renamed from: minus-LRDsOJo */
            public final ComparableTimeMark mo11073minusLRDsOJo(long j) {
                long j2 = this.reading;
                MonotonicTimeSource monotonicTimeSource = MonotonicTimeSource.INSTANCE;
                long jM11108unaryMinusUwyO8pc = Duration.m11108unaryMinusUwyO8pc(j);
                monotonicTimeSource.getClass();
                return m11122boximpl(LongSaturatedMathKt.m11119saturatingAddNuflL3o(j2, DurationUnit.NANOSECONDS, jM11108unaryMinusUwyO8pc));
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* renamed from: plus-LRDsOJo */
            public final ComparableTimeMark mo11074plusLRDsOJo(long j) {
                long j2 = this.reading;
                MonotonicTimeSource.INSTANCE.getClass();
                return m11122boximpl(LongSaturatedMathKt.m11119saturatingAddNuflL3o(j2, DurationUnit.NANOSECONDS, j));
            }

            public final String toString() {
                return "ValueTimeMark(reading=" + this.reading + ')';
            }

            @Override // java.lang.Comparable
            public int compareTo(ComparableTimeMark comparableTimeMark) {
                return ComparableTimeMark.DefaultImpls.compareTo(this, comparableTimeMark);
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* renamed from: plus-LRDsOJo */
            public final TimeMark mo11074plusLRDsOJo(long j) {
                long j2 = this.reading;
                MonotonicTimeSource.INSTANCE.getClass();
                return m11122boximpl(LongSaturatedMathKt.m11119saturatingAddNuflL3o(j2, DurationUnit.NANOSECONDS, j));
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* renamed from: minus-LRDsOJo */
            public final TimeMark mo11073minusLRDsOJo(long j) {
                long j2 = this.reading;
                MonotonicTimeSource monotonicTimeSource = MonotonicTimeSource.INSTANCE;
                long jM11108unaryMinusUwyO8pc = Duration.m11108unaryMinusUwyO8pc(j);
                monotonicTimeSource.getClass();
                return m11122boximpl(LongSaturatedMathKt.m11119saturatingAddNuflL3o(j2, DurationUnit.NANOSECONDS, jM11108unaryMinusUwyO8pc));
            }

            @Override // kotlin.time.ComparableTimeMark
            /* renamed from: minus-UwyO8pc */
            public long mo11075minusUwyO8pc(ComparableTimeMark comparableTimeMark) {
                return m11124minusUwyO8pc(this.reading, comparableTimeMark);
            }
        }

        @Override // kotlin.time.TimeSource.WithComparableMarks, kotlin.time.TimeSource
        public final TimeMark markNow() {
            MonotonicTimeSource.INSTANCE.getClass();
            return ValueTimeMark.m11122boximpl(MonotonicTimeSource.read());
        }
    }
}
