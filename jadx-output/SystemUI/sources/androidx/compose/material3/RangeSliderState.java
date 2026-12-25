package androidx.compose.material3;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RangeSliderState {
    public static final Companion Companion = new Companion();
    private final MutableFloatState activeRangeEndState$delegate;
    private final MutableFloatState activeRangeStartState$delegate;
    private final MutableFloatState endThumbHeight$delegate;
    private final MutableFloatState endThumbWidth$delegate;
    private final Function1 gestureEndAction;
    private final MutableState isDragging$delegate;
    private final MutableState isRtl$delegate;
    private final MutableFloatState maxPx$delegate;
    private final MutableFloatState minPx$delegate;
    private Function1 onValueChange;
    private Function0 onValueChangeFinished;
    private final MutableFloatState rawOffsetEnd$delegate;
    private final MutableFloatState rawOffsetStart$delegate;
    private final MutableFloatState startThumbHeight$delegate;
    private final MutableFloatState startThumbWidth$delegate;
    public final int steps;
    private final float[] tickFractions;
    private final MutableIntState totalWidth$delegate;
    private final ClosedFloatingPointRange valueRange;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Saver Saver(Function0 function0, ClosedFloatingPointRange closedFloatingPointRange) {
            RangeSliderState$Companion$$ExternalSyntheticLambda0 rangeSliderState$Companion$$ExternalSyntheticLambda0 = new RangeSliderState$Companion$$ExternalSyntheticLambda0();
            RangeSliderState$Companion$$ExternalSyntheticLambda1 rangeSliderState$Companion$$ExternalSyntheticLambda1 = new RangeSliderState$Companion$$ExternalSyntheticLambda1();
            rangeSliderState$Companion$$ExternalSyntheticLambda1.f$0 = function0;
            rangeSliderState$Companion$$ExternalSyntheticLambda1.f$1 = closedFloatingPointRange;
            VarHandle.storeStoreFence();
            return ListSaverKt.listSaver(rangeSliderState$Companion$$ExternalSyntheticLambda0, rangeSliderState$Companion$$ExternalSyntheticLambda1);
        }
    }

    public static Unit $r8$lambda$xjuADCOqoj4jY3OK7mhmzxA9THY(RangeSliderState rangeSliderState) {
        Function0 function0 = rangeSliderState.onValueChangeFinished;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public RangeSliderState(float f, float f2, int i, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange) {
        float[] fArr;
        this.steps = i;
        this.onValueChangeFinished = function0;
        this.valueRange = closedFloatingPointRange;
        this.activeRangeStartState$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f);
        this.activeRangeEndState$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f2);
        float f3 = SliderKt.TrackHeight;
        if (i == 0) {
            fArr = new float[0];
        } else {
            int i2 = i + 2;
            float[] fArr2 = new float[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                fArr2[i3] = i3 / (i + 1);
            }
            fArr = fArr2;
        }
        this.tickFractions = fArr;
        this.startThumbWidth$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.startThumbHeight$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.endThumbWidth$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.endThumbHeight$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.totalWidth$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
        this.rawOffsetStart$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.rawOffsetEnd$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        Boolean bool = Boolean.FALSE;
        this.isDragging$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isRtl$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        RangeSliderState$$ExternalSyntheticLambda0 rangeSliderState$$ExternalSyntheticLambda0 = new RangeSliderState$$ExternalSyntheticLambda0();
        rangeSliderState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.gestureEndAction = rangeSliderState$$ExternalSyntheticLambda0;
        this.maxPx$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.minPx$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
    }

    private final float getActiveRangeEndState() {
        return this.activeRangeEndState$delegate.getFloatValue();
    }

    private final float getActiveRangeStartState() {
        return this.activeRangeStartState$delegate.getFloatValue();
    }

    private final float getMaxPx() {
        return this.maxPx$delegate.getFloatValue();
    }

    private final float getMinPx() {
        return this.minPx$delegate.getFloatValue();
    }

    private final void setActiveRangeEndState(float f) {
        ((SnapshotMutableFloatStateImpl) this.activeRangeEndState$delegate).setFloatValue(f);
    }

    private final void setActiveRangeStartState(float f) {
        ((SnapshotMutableFloatStateImpl) this.activeRangeStartState$delegate).setFloatValue(f);
    }

    private final void setMaxPx(float f) {
        ((SnapshotMutableFloatStateImpl) this.maxPx$delegate).setFloatValue(f);
    }

    private final void setMinPx(float f) {
        ((SnapshotMutableFloatStateImpl) this.minPx$delegate).setFloatValue(f);
    }

    public final float getActiveRangeEnd() {
        return getActiveRangeEndState();
    }

    public final float getActiveRangeStart() {
        return getActiveRangeStartState();
    }

    public final float getCoercedActiveRangeEndAsFraction$material3() {
        return SliderKt.calcFraction(((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue(), getActiveRangeEnd());
    }

    public final float getCoercedActiveRangeStartAsFraction$material3() {
        return SliderKt.calcFraction(((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue(), getActiveRangeStart());
    }

    public final int getEndSteps$material3() {
        return (int) Math.floor((1.0f - getCoercedActiveRangeStartAsFraction$material3()) * this.steps);
    }

    public final float getEndThumbHeight$material3() {
        return this.endThumbHeight$delegate.getFloatValue();
    }

    public final float getEndThumbWidth$material3() {
        return this.endThumbWidth$delegate.getFloatValue();
    }

    public final Function1 getGestureEndAction$material3() {
        return this.gestureEndAction;
    }

    public final Function1 getOnValueChange$material3() {
        return this.onValueChange;
    }

    public final Function0 getOnValueChangeFinished() {
        return this.onValueChangeFinished;
    }

    public final float getRawOffsetEnd$material3() {
        return this.rawOffsetEnd$delegate.getFloatValue();
    }

    public final float getRawOffsetStart$material3() {
        return this.rawOffsetStart$delegate.getFloatValue();
    }

    public final int getStartSteps$material3() {
        return (int) Math.floor(getCoercedActiveRangeEndAsFraction$material3() * this.steps);
    }

    public final float getStartThumbHeight$material3() {
        return this.startThumbHeight$delegate.getFloatValue();
    }

    public final float getStartThumbWidth$material3() {
        return this.startThumbWidth$delegate.getFloatValue();
    }

    public final int getSteps() {
        return this.steps;
    }

    public final float[] getTickFractions$material3() {
        return this.tickFractions;
    }

    public final int getTotalWidth$material3() {
        return ((SnapshotMutableIntStateImpl) this.totalWidth$delegate).getIntValue();
    }

    public final ClosedFloatingPointRange getValueRange() {
        return this.valueRange;
    }

    public final boolean isDragging$material3() {
        return ((Boolean) this.isDragging$delegate.getValue()).booleanValue();
    }

    public final boolean isRtl$material3() {
        return ((Boolean) this.isRtl$delegate.getValue()).booleanValue();
    }

    public final void onDrag$material3(float f, boolean z) {
        long jSliderRange;
        long jSliderRange2;
        if (z) {
            setRawOffsetStart$material3(getRawOffsetStart$material3() + f);
            setRawOffsetEnd$material3(scaleToOffset(getMinPx(), getMaxPx(), getActiveRangeEnd()));
            float rawOffsetEnd$material3 = getRawOffsetEnd$material3();
            float fAccess$snapValueToTick = SliderKt.access$snapValueToTick(this.tickFractions, RangesKt___RangesKt.coerceIn(getRawOffsetStart$material3(), getMinPx(), rawOffsetEnd$material3), getMinPx(), getMaxPx());
            if (fAccess$snapValueToTick > rawOffsetEnd$material3) {
                fAccess$snapValueToTick = rawOffsetEnd$material3;
            }
            jSliderRange = SliderKt.SliderRange(fAccess$snapValueToTick, rawOffsetEnd$material3);
        } else {
            setRawOffsetEnd$material3(getRawOffsetEnd$material3() + f);
            setRawOffsetStart$material3(scaleToOffset(getMinPx(), getMaxPx(), getActiveRangeStart()));
            float rawOffsetStart$material3 = getRawOffsetStart$material3();
            float fAccess$snapValueToTick2 = SliderKt.access$snapValueToTick(this.tickFractions, RangesKt___RangesKt.coerceIn(getRawOffsetEnd$material3(), rawOffsetStart$material3, getMaxPx()), getMinPx(), getMaxPx());
            if (fAccess$snapValueToTick2 < rawOffsetStart$material3) {
                fAccess$snapValueToTick2 = rawOffsetStart$material3;
            }
            jSliderRange = SliderKt.SliderRange(rawOffsetStart$material3, fAccess$snapValueToTick2);
        }
        float minPx = getMinPx();
        float maxPx = getMaxPx();
        float fFloatValue = ((Number) this.valueRange.getStart()).floatValue();
        float fFloatValue2 = ((Number) this.valueRange.getEndInclusive()).floatValue();
        float fScale = SliderKt.scale(minPx, maxPx, SliderRange.m1629getStartimpl(jSliderRange), fFloatValue, fFloatValue2);
        float fScale2 = SliderKt.scale(minPx, maxPx, SliderRange.m1628getEndInclusiveimpl(jSliderRange), fFloatValue, fFloatValue2);
        if (z) {
            if (fScale > fScale2) {
                fScale = fScale2;
            }
            jSliderRange2 = SliderKt.SliderRange(fScale, fScale2);
        } else {
            if (fScale2 < fScale) {
                fScale2 = fScale;
            }
            jSliderRange2 = SliderKt.SliderRange(fScale, fScale2);
        }
        if (jSliderRange2 == SliderKt.SliderRange(getActiveRangeStart(), getActiveRangeEnd())) {
            return;
        }
        Function1 function1 = this.onValueChange;
        if (function1 != null) {
            function1.invoke(SliderRange.m1627boximpl(jSliderRange2));
        } else {
            setActiveRangeStart(SliderRange.m1629getStartimpl(jSliderRange2));
            setActiveRangeEnd(SliderRange.m1628getEndInclusiveimpl(jSliderRange2));
        }
    }

    public final float scaleToOffset(float f, float f2, float f3) {
        return SliderKt.scale(((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue(), f3, f, f2);
    }

    public final void setActiveRangeEnd(float f) {
        setActiveRangeEndState(SliderKt.access$snapValueToTick(this.tickFractions, RangesKt___RangesKt.coerceIn(f, getActiveRangeStart(), ((Number) this.valueRange.getEndInclusive()).floatValue()), ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue()));
    }

    public final void setActiveRangeStart(float f) {
        setActiveRangeStartState(SliderKt.access$snapValueToTick(this.tickFractions, RangesKt___RangesKt.coerceIn(f, ((Number) this.valueRange.getStart()).floatValue(), getActiveRangeEnd()), ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue()));
    }

    public final void setDragging$material3(boolean z) {
        this.isDragging$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setEndThumbHeight$material3(float f) {
        ((SnapshotMutableFloatStateImpl) this.endThumbHeight$delegate).setFloatValue(f);
    }

    public final void setEndThumbWidth$material3(float f) {
        ((SnapshotMutableFloatStateImpl) this.endThumbWidth$delegate).setFloatValue(f);
    }

    public final void setOnValueChange$material3(Function1 function1) {
        this.onValueChange = function1;
    }

    public final void setOnValueChangeFinished(Function0 function0) {
        this.onValueChangeFinished = function0;
    }

    public final void setRawOffsetEnd$material3(float f) {
        ((SnapshotMutableFloatStateImpl) this.rawOffsetEnd$delegate).setFloatValue(f);
    }

    public final void setRawOffsetStart$material3(float f) {
        ((SnapshotMutableFloatStateImpl) this.rawOffsetStart$delegate).setFloatValue(f);
    }

    public final void setRtl$material3(boolean z) {
        this.isRtl$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setStartThumbHeight$material3(float f) {
        ((SnapshotMutableFloatStateImpl) this.startThumbHeight$delegate).setFloatValue(f);
    }

    public final void setStartThumbWidth$material3(float f) {
        ((SnapshotMutableFloatStateImpl) this.startThumbWidth$delegate).setFloatValue(f);
    }

    public final void setTotalWidth$material3(int i) {
        ((SnapshotMutableIntStateImpl) this.totalWidth$delegate).setIntValue(i);
    }

    public final void updateMinMaxPx$material3() {
        float fMax = Math.max(getTotalWidth$material3() - (getEndThumbWidth$material3() / 2.0f), 0.0f);
        float fMin = Math.min(getStartThumbWidth$material3() / 2.0f, fMax);
        if (isDragging$material3()) {
            return;
        }
        if (getMinPx() == fMin && getMaxPx() == fMax && getActiveRangeStart() == getActiveRangeEnd()) {
            return;
        }
        setMinPx(fMin);
        setMaxPx(fMax);
        setRawOffsetStart$material3(scaleToOffset(getMinPx(), getMaxPx(), getActiveRangeStart()));
        setRawOffsetEnd$material3(scaleToOffset(getMinPx(), getMaxPx(), getActiveRangeEnd()));
    }
}
