package kotlin.time;

import kotlin.time.TimeMark;
import kotlin.time.TimeSource;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ComparableTimeMark extends TimeMark, Comparable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class DefaultImpls {
        public static int compareTo(ComparableTimeMark comparableTimeMark, ComparableTimeMark comparableTimeMark2) {
            return Duration.m11080compareToLRDsOJo(((TimeSource.Monotonic.ValueTimeMark) comparableTimeMark).mo11075minusUwyO8pc(comparableTimeMark2), Duration.Companion.m11111getZEROUwyO8pc());
        }

        public static boolean hasNotPassedNow(ComparableTimeMark comparableTimeMark) {
            return TimeMark.DefaultImpls.hasNotPassedNow(comparableTimeMark);
        }

        public static boolean hasPassedNow(ComparableTimeMark comparableTimeMark) {
            return TimeMark.DefaultImpls.hasPassedNow(comparableTimeMark);
        }

        /* renamed from: minus-LRDsOJo, reason: not valid java name */
        public static ComparableTimeMark m11076minusLRDsOJo(ComparableTimeMark comparableTimeMark, long j) {
            return ((TimeSource.Monotonic.ValueTimeMark) comparableTimeMark).mo11074plusLRDsOJo(Duration.m11108unaryMinusUwyO8pc(j));
        }
    }

    int compareTo(ComparableTimeMark comparableTimeMark);

    boolean equals(Object obj);

    @Override // kotlin.time.TimeMark
    /* renamed from: minus-LRDsOJo */
    ComparableTimeMark mo11073minusLRDsOJo(long j);

    @Override // kotlin.time.TimeMark
    /* renamed from: minus-LRDsOJo */
    /* synthetic */ TimeMark mo11073minusLRDsOJo(long j);

    /* renamed from: minus-UwyO8pc, reason: not valid java name */
    long mo11075minusUwyO8pc(ComparableTimeMark comparableTimeMark);

    @Override // kotlin.time.TimeMark
    /* renamed from: plus-LRDsOJo */
    ComparableTimeMark mo11074plusLRDsOJo(long j);

    @Override // kotlin.time.TimeMark
    /* renamed from: plus-LRDsOJo */
    /* synthetic */ TimeMark mo11074plusLRDsOJo(long j);
}
