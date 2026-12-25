package androidx.compose.foundation;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.Snapshot;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ScrollState implements ScrollableState {
    public static final Companion Companion = new Companion();
    private static final Saver Saver = SaverKt.Saver(new ScrollState$$ExternalSyntheticLambda3(), new ScrollState$$ExternalSyntheticLambda4());
    private final ScrollState$_scrollIndicatorState$1 _scrollIndicatorState;
    public float accumulator;
    private final State canScrollBackward$delegate;
    private final State canScrollForward$delegate;
    private final ScrollableState scrollableState;
    private final MutableIntState value$delegate;
    private final MutableIntState viewportSize$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
    private final MutableIntState contentSize$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
    private final MutableInteractionSource internalInteractionSource = InteractionSourceKt.MutableInteractionSource();
    private MutableIntState _maxValueState = SnapshotIntStateKt.mutableIntStateOf(Integer.MAX_VALUE);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Saver getSaver() {
            return ScrollState.Saver;
        }
    }

    public static float $r8$lambda$j9rBtMleCEURgl5hZZZXwmKOpe8(ScrollState scrollState, float f) {
        float value = scrollState.getValue() + f + scrollState.accumulator;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(value, 0.0f, scrollState.getMaxValue());
        boolean z = value == fCoerceIn;
        float value2 = fCoerceIn - scrollState.getValue();
        int iRound = Math.round(value2);
        scrollState.setValue(scrollState.getValue() + iRound);
        scrollState.accumulator = value2 - iRound;
        return !z ? value2 : f;
    }

    public ScrollState(int i) {
        this.value$delegate = SnapshotIntStateKt.mutableIntStateOf(i);
        ScrollState$$ExternalSyntheticLambda0 scrollState$$ExternalSyntheticLambda0 = new ScrollState$$ExternalSyntheticLambda0();
        scrollState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.scrollableState = ScrollableStateKt.ScrollableState(scrollState$$ExternalSyntheticLambda0);
        ScrollState$_scrollIndicatorState$1 scrollState$_scrollIndicatorState$1 = new ScrollState$_scrollIndicatorState$1();
        scrollState$_scrollIndicatorState$1.this$0 = this;
        VarHandle.storeStoreFence();
        this._scrollIndicatorState = scrollState$_scrollIndicatorState$1;
        ScrollState$$ExternalSyntheticLambda1 scrollState$$ExternalSyntheticLambda1 = new ScrollState$$ExternalSyntheticLambda1(0);
        scrollState$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.canScrollForward$delegate = SnapshotStateKt.derivedStateOf(scrollState$$ExternalSyntheticLambda1);
        ScrollState$$ExternalSyntheticLambda1 scrollState$$ExternalSyntheticLambda12 = new ScrollState$$ExternalSyntheticLambda1(1);
        scrollState$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.canScrollBackward$delegate = SnapshotStateKt.derivedStateOf(scrollState$$ExternalSyntheticLambda12);
    }

    private final void setValue(int i) {
        ((SnapshotMutableIntStateImpl) this.value$delegate).setIntValue(i);
    }

    public final Object animateScrollTo(int i, AnimationSpec animationSpec, Continuation continuation) {
        Object objAnimateScrollBy = ScrollExtensionsKt.animateScrollBy(this, i - getValue(), animationSpec, continuation);
        return objAnimateScrollBy == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateScrollBy : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float dispatchRawDelta(float f) {
        return this.scrollableState.dispatchRawDelta(f);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean getCanScrollBackward() {
        return ((Boolean) this.canScrollBackward$delegate.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean getCanScrollForward() {
        return ((Boolean) this.canScrollForward$delegate.getValue()).booleanValue();
    }

    public final int getContentSize$foundation() {
        return ((SnapshotMutableIntStateImpl) this.contentSize$delegate).getIntValue();
    }

    public final InteractionSource getInteractionSource() {
        return this.internalInteractionSource;
    }

    public final MutableInteractionSource getInternalInteractionSource$foundation() {
        return this.internalInteractionSource;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean getLastScrolledBackward() {
        return this.scrollableState.getLastScrolledBackward();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean getLastScrolledForward() {
        return this.scrollableState.getLastScrolledForward();
    }

    public final int getMaxValue() {
        return ((SnapshotMutableIntStateImpl) this._maxValueState).getIntValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public ScrollIndicatorState getScrollIndicatorState() {
        return this._scrollIndicatorState;
    }

    public final int getValue() {
        return ((SnapshotMutableIntStateImpl) this.value$delegate).getIntValue();
    }

    public final int getViewportSize() {
        return ((SnapshotMutableIntStateImpl) this.viewportSize$delegate).getIntValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public Object scroll(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        Object objScroll = this.scrollableState.scroll(mutatePriority, function2, continuation);
        return objScroll == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScroll : Unit.INSTANCE;
    }

    public final Object scrollTo(int i, Continuation continuation) {
        return ScrollExtensionsKt.scrollBy(this, i - getValue(), continuation);
    }

    public final void setContentSize$foundation(int i) {
        ((SnapshotMutableIntStateImpl) this.contentSize$delegate).setIntValue(i);
    }

    public final void setMaxValue$foundation(int i) {
        ((SnapshotMutableIntStateImpl) this._maxValueState).setIntValue(i);
        Snapshot.Companion companion = Snapshot.Companion;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            if (getValue() > i) {
                setValue(i);
            }
        } finally {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        }
    }

    public final void setViewportSize$foundation(int i) {
        ((SnapshotMutableIntStateImpl) this.viewportSize$delegate).setIntValue(i);
    }
}
