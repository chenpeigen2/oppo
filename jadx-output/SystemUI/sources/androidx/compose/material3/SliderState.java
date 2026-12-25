package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.gestures.DragScope;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.Orientation;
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
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliderState implements DraggableState {
    public static final Companion Companion = new Companion();
    private final DragScope dragScope;
    private final Function0 gestureEndAction;
    private final MutableState isDragging$delegate;
    public boolean isRtl;
    private Function1 onValueChange;
    private Function0 onValueChangeFinished;
    private Orientation orientation;
    private final MutableFloatState pressOffset$delegate;
    private final MutableFloatState rawOffset$delegate;
    public boolean reverseVerticalDirection;
    private final MutatorMutex scrollMutex;
    public boolean shouldAutoSnap = true;
    public final int steps;
    private final MutableIntState thumbHeight$delegate;
    private final MutableIntState thumbWidth$delegate;
    private final float[] tickFractions;
    private final MutableIntState totalHeight$delegate;
    private final MutableIntState totalWidth$delegate;
    private final ClosedFloatingPointRange valueRange;
    private final MutableFloatState valueState$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Saver Saver(Function0 function0, ClosedFloatingPointRange closedFloatingPointRange) {
            SliderState$Companion$$ExternalSyntheticLambda0 sliderState$Companion$$ExternalSyntheticLambda0 = new SliderState$Companion$$ExternalSyntheticLambda0();
            SliderState$Companion$$ExternalSyntheticLambda1 sliderState$Companion$$ExternalSyntheticLambda1 = new SliderState$Companion$$ExternalSyntheticLambda1();
            sliderState$Companion$$ExternalSyntheticLambda1.f$0 = function0;
            sliderState$Companion$$ExternalSyntheticLambda1.f$1 = closedFloatingPointRange;
            VarHandle.storeStoreFence();
            return ListSaverKt.listSaver(sliderState$Companion$$ExternalSyntheticLambda0, sliderState$Companion$$ExternalSyntheticLambda1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.SliderState$drag$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ MutatePriority $dragPriority;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$dragPriority = mutatePriority;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SliderState.this.new AnonymousClass2(this.$dragPriority, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, kotlin.Unit] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SliderState.this.setDragging(true);
                    MutatorMutex mutatorMutex = SliderState.this.scrollMutex;
                    DragScope dragScope = SliderState.this.dragScope;
                    MutatePriority mutatePriority = this.$dragPriority;
                    Function2 function2 = this.$block;
                    this.label = 1;
                    if (mutatorMutex.mutateWith(dragScope, mutatePriority, function2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SliderState.this.setDragging(false);
                this = Unit.INSTANCE;
                return this;
            } catch (Throwable th) {
                SliderState.this.setDragging(false);
                throw th;
            }
        }
    }

    public static Unit $r8$lambda$GlKF8EzoOUDlubtLUxDVpQiF8jc(SliderState sliderState) {
        Function0 function0;
        if (!sliderState.isDragging() && (function0 = sliderState.onValueChangeFinished) != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public SliderState(float f, int i, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange) {
        float[] fArr;
        this.steps = i;
        this.onValueChangeFinished = function0;
        this.valueRange = closedFloatingPointRange;
        this.valueState$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f);
        float f2 = SliderKt.TrackHeight;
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
        this.totalWidth$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
        this.totalHeight$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
        this.thumbWidth$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
        this.thumbHeight$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
        this.orientation = Orientation.Horizontal;
        this.isDragging$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
        SliderState$$ExternalSyntheticLambda0 sliderState$$ExternalSyntheticLambda0 = new SliderState$$ExternalSyntheticLambda0();
        sliderState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.gestureEndAction = sliderState$$ExternalSyntheticLambda0;
        this.rawOffset$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(SliderKt.scale(((Number) closedFloatingPointRange.getStart()).floatValue(), ((Number) closedFloatingPointRange.getEndInclusive()).floatValue(), f, 0.0f, 0.0f));
        this.pressOffset$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        SliderState$dragScope$1 sliderState$dragScope$1 = new SliderState$dragScope$1();
        sliderState$dragScope$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.dragScope = sliderState$dragScope$1;
        this.scrollMutex = new MutatorMutex();
    }

    private final float getPressOffset() {
        return this.pressOffset$delegate.getFloatValue();
    }

    private final float getRawOffset() {
        return this.rawOffset$delegate.getFloatValue();
    }

    private final int getTotalHeight() {
        return ((SnapshotMutableIntStateImpl) this.totalHeight$delegate).getIntValue();
    }

    private final int getTotalWidth() {
        return ((SnapshotMutableIntStateImpl) this.totalWidth$delegate).getIntValue();
    }

    private final float getValueState() {
        return this.valueState$delegate.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDragging(boolean z) {
        this.isDragging$delegate.setValue(Boolean.valueOf(z));
    }

    private final void setPressOffset(float f) {
        ((SnapshotMutableFloatStateImpl) this.pressOffset$delegate).setFloatValue(f);
    }

    private final void setRawOffset(float f) {
        ((SnapshotMutableFloatStateImpl) this.rawOffset$delegate).setFloatValue(f);
    }

    private final void setTotalHeight(int i) {
        ((SnapshotMutableIntStateImpl) this.totalHeight$delegate).setIntValue(i);
    }

    private final void setTotalWidth(int i) {
        ((SnapshotMutableIntStateImpl) this.totalWidth$delegate).setIntValue(i);
    }

    private final void setValueState(float f) {
        ((SnapshotMutableFloatStateImpl) this.valueState$delegate).setFloatValue(f);
    }

    public final void dispatchRawDelta(float f) {
        float fMax;
        float fMin;
        if (this.orientation == Orientation.Vertical) {
            fMax = Math.max(getTotalHeight() - (getThumbHeight$material3() / 2.0f), 0.0f);
            fMin = Math.min(getThumbHeight$material3() / 2.0f, fMax);
        } else {
            fMax = Math.max(getTotalWidth() - (getThumbWidth$material3() / 2.0f), 0.0f);
            fMin = Math.min(getThumbWidth$material3() / 2.0f, fMax);
        }
        setRawOffset(getRawOffset() + f + getPressOffset());
        setPressOffset(0.0f);
        float fScale = SliderKt.scale(fMin, fMax, SliderKt.access$snapValueToTick(this.tickFractions, getRawOffset(), fMin, fMax), ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue());
        if (fScale == getValue()) {
            return;
        }
        Function1 function1 = this.onValueChange;
        if (function1 != null) {
            function1.invoke(Float.valueOf(fScale));
        } else {
            setValue(fScale);
        }
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public Object drag(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(mutatePriority, function2, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final float getCoercedValueAsFraction() {
        return SliderKt.calcFraction(((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue(), RangesKt___RangesKt.coerceIn(getValue(), ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue()));
    }

    public final Function0 getGestureEndAction$material3() {
        return this.gestureEndAction;
    }

    public final Function1 getOnValueChange() {
        return this.onValueChange;
    }

    public final Function0 getOnValueChangeFinished() {
        return this.onValueChangeFinished;
    }

    public final Orientation getOrientation$material3() {
        return this.orientation;
    }

    public final boolean getReverseVerticalDirection$material3() {
        return this.reverseVerticalDirection;
    }

    public final int getSteps() {
        return this.steps;
    }

    public final int getThumbHeight$material3() {
        return ((SnapshotMutableIntStateImpl) this.thumbHeight$delegate).getIntValue();
    }

    public final int getThumbWidth$material3() {
        return ((SnapshotMutableIntStateImpl) this.thumbWidth$delegate).getIntValue();
    }

    public final float[] getTickFractions$material3() {
        return this.tickFractions;
    }

    public final float getValue() {
        return getValueState();
    }

    public final ClosedFloatingPointRange getValueRange() {
        return this.valueRange;
    }

    public final boolean isDragging() {
        return ((Boolean) this.isDragging$delegate.getValue()).booleanValue();
    }

    /* renamed from: onPress-k-4lQ0M$material3, reason: not valid java name */
    public final void m1633onPressk4lQ0M$material3(long j) {
        float fIntBitsToFloat;
        float totalWidth;
        float fIntBitsToFloat2;
        if (this.orientation == Orientation.Vertical) {
            if (this.reverseVerticalDirection) {
                totalWidth = getTotalHeight();
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                fIntBitsToFloat = totalWidth - fIntBitsToFloat2;
            } else {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
            }
        } else if (this.isRtl) {
            totalWidth = getTotalWidth();
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
            fIntBitsToFloat = totalWidth - fIntBitsToFloat2;
        } else {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        }
        setPressOffset(fIntBitsToFloat - getRawOffset());
    }

    public final void setOnValueChange(Function1 function1) {
        this.onValueChange = function1;
    }

    public final void setOnValueChangeFinished(Function0 function0) {
        this.onValueChangeFinished = function0;
    }

    public final void setOrientation$material3(Orientation orientation) {
        this.orientation = orientation;
    }

    public final void setReverseVerticalDirection$material3(boolean z) {
        this.reverseVerticalDirection = z;
    }

    public final void setRtl$material3(boolean z) {
        this.isRtl = z;
    }

    public final void setShouldAutoSnap(boolean z) {
        this.shouldAutoSnap = z;
    }

    public final void setThumbHeight$material3(int i) {
        ((SnapshotMutableIntStateImpl) this.thumbHeight$delegate).setIntValue(i);
    }

    public final void setThumbWidth$material3(int i) {
        ((SnapshotMutableIntStateImpl) this.thumbWidth$delegate).setIntValue(i);
    }

    public final void setValue(float f) {
        if (this.shouldAutoSnap) {
            f = SliderKt.access$snapValueToTick(this.tickFractions, RangesKt___RangesKt.coerceIn(f, ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue()), ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue());
        }
        setValueState(f);
    }

    public final void updateDimensions$material3(int i, int i2) {
        setTotalWidth(i);
        setTotalHeight(i2);
    }
}
