package kotlin.time;

import kotlin.time.TimeMark;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AdjustedTimeMark implements TimeMark {
    public final long adjustment;
    private final TimeMark mark;

    public AdjustedTimeMark(TimeMark timeMark, long j) {
        this.mark = timeMark;
        this.adjustment = j;
    }

    @Override // kotlin.time.TimeMark
    /* renamed from: elapsedNow-UwyO8pc, reason: not valid java name */
    public final long mo11071elapsedNowUwyO8pc() {
        return Duration.m11093minusLRDsOJo(this.mark.mo11071elapsedNowUwyO8pc(), this.adjustment);
    }

    /* renamed from: getAdjustment-UwyO8pc, reason: not valid java name */
    public final long m11072getAdjustmentUwyO8pc() {
        return this.adjustment;
    }

    public final TimeMark getMark() {
        return this.mark;
    }

    @Override // kotlin.time.TimeMark
    /* renamed from: minus-LRDsOJo, reason: not valid java name */
    public TimeMark mo11073minusLRDsOJo(long j) {
        return TimeMark.DefaultImpls.m11120minusLRDsOJo(this, j);
    }

    @Override // kotlin.time.TimeMark
    /* renamed from: plus-LRDsOJo, reason: not valid java name */
    public TimeMark mo11074plusLRDsOJo(long j) {
        return new AdjustedTimeMark(this.mark, Duration.m11094plusLRDsOJo(this.adjustment, j));
    }
}
