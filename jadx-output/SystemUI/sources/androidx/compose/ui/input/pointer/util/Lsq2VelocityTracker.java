package androidx.compose.ui.input.pointer.util;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.HistoricalChange;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.util.VelocityTracker1D;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Lsq2VelocityTracker implements PlatformVelocityTracker {
    public long lastMoveEventTimeStamp;
    private final VelocityTracker1D.Strategy strategy = VelocityTracker1D.Strategy.Lsq2;
    private final VelocityTracker1D xVelocityTracker = new VelocityTracker1D();
    private final VelocityTracker1D yVelocityTracker = new VelocityTracker1D();
    public long currentPointerPositionAccumulator = Offset.Companion.m2843getZeroF1C5BW0();

    @Override // androidx.compose.ui.input.pointer.util.PlatformVelocityTracker
    /* renamed from: addPointerInputChange-Uv8p0NA, reason: not valid java name */
    public void mo3803addPointerInputChangeUv8p0NA(PointerInputChange pointerInputChange, long j) {
        int i = 0;
        if (VelocityTrackerKt.getVelocityTrackerAddPointsFix()) {
            if (PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange)) {
                resetTracking();
            }
            if (!PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                List<HistoricalChange> historical = pointerInputChange.getHistorical();
                int size = historical.size();
                while (i < size) {
                    HistoricalChange historicalChange = historical.get(i);
                    mo3804addPositionUv8p0NA(historicalChange.getUptimeMillis(), Offset.m2835plusMKHz9U(historicalChange.m3733getOriginalEventPositionF1C5BW0$ui(), j));
                    i++;
                }
                mo3804addPositionUv8p0NA(pointerInputChange.getUptimeMillis(), Offset.m2835plusMKHz9U(pointerInputChange.m3774getOriginalEventPositionF1C5BW0$ui(), j));
            }
            if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange) && pointerInputChange.getUptimeMillis() - this.lastMoveEventTimeStamp > 40) {
                resetTracking();
            }
            this.lastMoveEventTimeStamp = pointerInputChange.getUptimeMillis();
            return;
        }
        if (PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange)) {
            this.currentPointerPositionAccumulator = pointerInputChange.m3776getPositionF1C5BW0();
            resetTracking();
        }
        long jM3777getPreviousPositionF1C5BW0 = pointerInputChange.m3777getPreviousPositionF1C5BW0();
        List<HistoricalChange> historical2 = pointerInputChange.getHistorical();
        int size2 = historical2.size();
        while (i < size2) {
            HistoricalChange historicalChange2 = historical2.get(i);
            long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(historicalChange2.m3735getPositionF1C5BW0(), jM3777getPreviousPositionF1C5BW0);
            long jM3735getPositionF1C5BW0 = historicalChange2.m3735getPositionF1C5BW0();
            this.currentPointerPositionAccumulator = Offset.m2835plusMKHz9U(this.currentPointerPositionAccumulator, jM2834minusMKHz9U);
            mo3804addPositionUv8p0NA(historicalChange2.getUptimeMillis(), Offset.m2835plusMKHz9U(this.currentPointerPositionAccumulator, j));
            i++;
            jM3777getPreviousPositionF1C5BW0 = jM3735getPositionF1C5BW0;
        }
        this.currentPointerPositionAccumulator = Offset.m2835plusMKHz9U(this.currentPointerPositionAccumulator, Offset.m2834minusMKHz9U(pointerInputChange.m3776getPositionF1C5BW0(), jM3777getPreviousPositionF1C5BW0));
        mo3804addPositionUv8p0NA(pointerInputChange.getUptimeMillis(), Offset.m2835plusMKHz9U(this.currentPointerPositionAccumulator, j));
    }

    @Override // androidx.compose.ui.input.pointer.util.PlatformVelocityTracker
    /* renamed from: addPosition-Uv8p0NA, reason: not valid java name */
    public final void mo3804addPositionUv8p0NA(long j, long j2) {
        this.xVelocityTracker.addDataPoint(Float.intBitsToFloat((int) (j2 >> 32)), j);
        this.yVelocityTracker.addDataPoint(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
    }

    @Override // androidx.compose.ui.input.pointer.util.PlatformVelocityTracker
    /* renamed from: calculateVelocity-AH228Gc, reason: not valid java name */
    public final long mo3805calculateVelocityAH228Gc(long j) {
        if (!(Velocity.m4602getXimpl(j) > 0.0f && Velocity.m4603getYimpl(j) > 0.0f)) {
            InlineClassHelperKt.throwIllegalStateException("maximumVelocity should be a positive value. You specified=" + ((Object) Velocity.m4607toStringimpl(j)));
        }
        return VelocityKt.Velocity(this.xVelocityTracker.calculateVelocity(Velocity.m4602getXimpl(j)), this.yVelocityTracker.calculateVelocity(Velocity.m4603getYimpl(j)));
    }

    /* renamed from: getCurrentPointerPositionAccumulator-F1C5BW0$ui, reason: not valid java name */
    public final long m3806getCurrentPointerPositionAccumulatorF1C5BW0$ui() {
        return this.currentPointerPositionAccumulator;
    }

    public final long getLastMoveEventTimeStamp$ui() {
        return this.lastMoveEventTimeStamp;
    }

    @Override // androidx.compose.ui.input.pointer.util.PlatformVelocityTracker
    public final void resetTracking() {
        this.xVelocityTracker.resetTracking();
        this.yVelocityTracker.resetTracking();
        this.lastMoveEventTimeStamp = 0L;
    }

    /* renamed from: setCurrentPointerPositionAccumulator-k-4lQ0M$ui, reason: not valid java name */
    public final void m3807setCurrentPointerPositionAccumulatork4lQ0M$ui(long j) {
        this.currentPointerPositionAccumulator = j;
    }

    public final void setLastMoveEventTimeStamp$ui(long j) {
        this.lastMoveEventTimeStamp = j;
    }
}
