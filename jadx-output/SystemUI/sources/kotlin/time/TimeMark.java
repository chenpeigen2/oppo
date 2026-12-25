package kotlin.time;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface TimeMark {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class DefaultImpls {
        public static boolean hasNotPassedNow(TimeMark timeMark) {
            return Duration.m11091isNegativeimpl(timeMark.mo11071elapsedNowUwyO8pc());
        }

        public static boolean hasPassedNow(TimeMark timeMark) {
            return !Duration.m11091isNegativeimpl(timeMark.mo11071elapsedNowUwyO8pc());
        }

        /* renamed from: minus-LRDsOJo, reason: not valid java name */
        public static TimeMark m11120minusLRDsOJo(TimeMark timeMark, long j) {
            return timeMark.mo11074plusLRDsOJo(Duration.m11108unaryMinusUwyO8pc(j));
        }

        /* renamed from: plus-LRDsOJo, reason: not valid java name */
        public static TimeMark m11121plusLRDsOJo(TimeMark timeMark, long j) {
            return new AdjustedTimeMark(timeMark, j);
        }
    }

    /* renamed from: elapsedNow-UwyO8pc */
    long mo11071elapsedNowUwyO8pc();

    /* renamed from: minus-LRDsOJo */
    TimeMark mo11073minusLRDsOJo(long j);

    /* renamed from: plus-LRDsOJo */
    TimeMark mo11074plusLRDsOJo(long j);
}
