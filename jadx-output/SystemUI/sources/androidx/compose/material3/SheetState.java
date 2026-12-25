package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SheetState {
    public static final Companion Companion = new Companion();
    private AnimationSpec anchoredDraggableMotionSpec;
    private AnchoredDraggableState anchoredDraggableState;
    private final Function1 confirmValueChange;
    private FiniteAnimationSpec hideMotionSpec;
    private final Function0 positionalThreshold;
    private FiniteAnimationSpec showMotionSpec;
    public final boolean skipHiddenState;
    public final boolean skipPartiallyExpanded;
    private final State targetValue$delegate;
    private final Function0 velocityThreshold;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Saver Saver(boolean z, Function0 function0, Function0 function02, Function1 function1, boolean z2) {
            SheetState$Companion$$ExternalSyntheticLambda0 sheetState$Companion$$ExternalSyntheticLambda0 = new SheetState$Companion$$ExternalSyntheticLambda0();
            SheetState$Companion$$ExternalSyntheticLambda1 sheetState$Companion$$ExternalSyntheticLambda1 = new SheetState$Companion$$ExternalSyntheticLambda1();
            sheetState$Companion$$ExternalSyntheticLambda1.f$0 = z;
            sheetState$Companion$$ExternalSyntheticLambda1.f$1 = function0;
            sheetState$Companion$$ExternalSyntheticLambda1.f$2 = function02;
            sheetState$Companion$$ExternalSyntheticLambda1.f$3 = function1;
            sheetState$Companion$$ExternalSyntheticLambda1.f$4 = z2;
            VarHandle.storeStoreFence();
            return SaverKt.Saver(sheetState$Companion$$ExternalSyntheticLambda0, sheetState$Companion$$ExternalSyntheticLambda1);
        }
    }

    /* renamed from: $r8$lambda$7Mj6jAJLEfU0-iWRzL3I0QbWKQw, reason: not valid java name */
    public static SheetValue m1595$r8$lambda$7Mj6jAJLEfU0iWRzL3I0QbWKQw(SheetState sheetState) {
        if (sheetState.anchoredDraggableState.isAnimationRunning()) {
            return (SheetValue) sheetState.anchoredDraggableState.getTargetValue();
        }
        float offset$material3 = sheetState.getOffset$material3();
        if (Float.isNaN(offset$material3)) {
            return sheetState.getCurrentValue();
        }
        float fPositionOf = ((DefaultDraggableAnchors) sheetState.anchoredDraggableState.getAnchors()).positionOf(sheetState.getCurrentValue());
        if (Float.isNaN(fPositionOf) || offset$material3 == fPositionOf) {
            return sheetState.getCurrentValue();
        }
        SheetValue sheetValue = (SheetValue) sheetState.anchoredDraggableState.getAnchors().closestAnchor(offset$material3);
        return sheetValue == null ? sheetState.getCurrentValue() : sheetValue;
    }

    public SheetState(boolean z, Function0 function0, Function0 function02, SheetValue sheetValue, Function1 function1, boolean z2) {
        this.skipPartiallyExpanded = z;
        this.positionalThreshold = function0;
        this.velocityThreshold = function02;
        this.confirmValueChange = function1;
        this.skipHiddenState = z2;
        if (z && sheetValue == SheetValue.PartiallyExpanded) {
            Path$$ExternalSyntheticBUOutline0.m("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
            throw null;
        }
        if (z2 && sheetValue == SheetValue.Hidden) {
            Path$$ExternalSyntheticBUOutline0.m("The initial value must not be set to Hidden if skipHiddenState is set to true.");
            throw null;
        }
        SheetState$$ExternalSyntheticLambda0 sheetState$$ExternalSyntheticLambda0 = new SheetState$$ExternalSyntheticLambda0();
        sheetState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.targetValue$delegate = SnapshotStateKt.derivedStateOf(sheetState$$ExternalSyntheticLambda0);
        this.anchoredDraggableMotionSpec = SheetDefaultsKt.getBottomSheetAnimationSpec();
        this.anchoredDraggableState = new AnchoredDraggableState(sheetValue, function1);
        this.showMotionSpec = AnimationSpecKt.snap(0);
        this.hideMotionSpec = AnimationSpecKt.snap(0);
    }

    public static /* synthetic */ void getAnchoredDraggableState$material3$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object anchoredDrag$material3(androidx.compose.foundation.gestures.FlingBehavior r11, float r12, kotlin.coroutines.Continuation r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof androidx.compose.material3.SheetState$anchoredDrag$1
            if (r0 == 0) goto L13
            r0 = r13
            androidx.compose.material3.SheetState$anchoredDrag$1 r0 = (androidx.compose.material3.SheetState$anchoredDrag$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.material3.SheetState$anchoredDrag$1 r0 = new androidx.compose.material3.SheetState$anchoredDrag$1
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            java.lang.Object r10 = r0.L$0
            kotlin.jvm.internal.Ref$FloatRef r10 = (kotlin.jvm.internal.Ref$FloatRef) r10
            kotlin.ResultKt.throwOnFailure(r13)
            goto L55
        L2d:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L34:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlin.jvm.internal.Ref$FloatRef r5 = new kotlin.jvm.internal.Ref$FloatRef
            r5.<init>()
            androidx.compose.foundation.gestures.AnchoredDraggableState r13 = r10.anchoredDraggableState
            androidx.compose.material3.SheetState$anchoredDrag$2 r4 = new androidx.compose.material3.SheetState$anchoredDrag$2
            r9 = 0
            r7 = r10
            r6 = r11
            r8 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r0.L$0 = r5
            r0.label = r3
            androidx.compose.foundation.MutatePriority r10 = androidx.compose.foundation.MutatePriority.Default
            java.lang.Object r10 = r13.anchoredDrag(r10, r4, r0)
            if (r10 != r1) goto L54
            return r1
        L54:
            r10 = r5
        L55:
            float r10 = r10.element
            java.lang.Float r10 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SheetState.anchoredDrag$material3(androidx.compose.foundation.gestures.FlingBehavior, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object animateTo$material3(SheetValue sheetValue, FiniteAnimationSpec finiteAnimationSpec, Continuation continuation) {
        Object objAnimateTo = AnchoredDraggableKt.animateTo(this.anchoredDraggableState, sheetValue, finiteAnimationSpec, continuation);
        return objAnimateTo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo : Unit.INSTANCE;
    }

    public final Object expand(Continuation continuation) {
        Object objAnimateTo$material3;
        Function1 function1 = this.confirmValueChange;
        SheetValue sheetValue = SheetValue.Expanded;
        return (((Boolean) function1.invoke(sheetValue)).booleanValue() && (objAnimateTo$material3 = animateTo$material3(sheetValue, this.showMotionSpec, continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objAnimateTo$material3 : Unit.INSTANCE;
    }

    public final AnimationSpec getAnchoredDraggableMotionSpec$material3() {
        return this.anchoredDraggableMotionSpec;
    }

    public final AnchoredDraggableState getAnchoredDraggableState$material3() {
        return this.anchoredDraggableState;
    }

    public final Function1 getConfirmValueChange$material3() {
        return this.confirmValueChange;
    }

    public final SheetValue getCurrentValue() {
        return (SheetValue) this.anchoredDraggableState.getSettledValue();
    }

    public final boolean getHasExpandedState() {
        return ((DefaultDraggableAnchors) this.anchoredDraggableState.getAnchors()).hasPositionFor(SheetValue.Expanded);
    }

    public final boolean getHasPartiallyExpandedState() {
        return ((DefaultDraggableAnchors) this.anchoredDraggableState.getAnchors()).hasPositionFor(SheetValue.PartiallyExpanded);
    }

    public final FiniteAnimationSpec getHideMotionSpec$material3() {
        return this.hideMotionSpec;
    }

    public final float getOffset$material3() {
        return this.anchoredDraggableState.getOffset();
    }

    public final Function0 getPositionalThreshold$material3() {
        return this.positionalThreshold;
    }

    public final FiniteAnimationSpec getShowMotionSpec$material3() {
        return this.showMotionSpec;
    }

    public final boolean getSkipHiddenState$material3() {
        return this.skipHiddenState;
    }

    public final boolean getSkipPartiallyExpanded$material3() {
        return this.skipPartiallyExpanded;
    }

    public final SheetValue getTargetValue() {
        return (SheetValue) this.targetValue$delegate.getValue();
    }

    public final Function0 getVelocityThreshold$material3() {
        return this.velocityThreshold;
    }

    public final Object hide(Continuation continuation) {
        Object objAnimateTo$material3;
        if (this.skipHiddenState) {
            Path$$ExternalSyntheticBUOutline0.m$1("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.");
            return null;
        }
        Function1 function1 = this.confirmValueChange;
        SheetValue sheetValue = SheetValue.Hidden;
        return (((Boolean) function1.invoke(sheetValue)).booleanValue() && (objAnimateTo$material3 = animateTo$material3(sheetValue, this.hideMotionSpec, continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objAnimateTo$material3 : Unit.INSTANCE;
    }

    public final boolean isVisible() {
        return this.anchoredDraggableState.getCurrentValue() != SheetValue.Hidden;
    }

    public final float newOffsetForDelta$material3(float f) {
        return RangesKt___RangesKt.coerceIn((Float.isNaN(getOffset$material3()) ? 0.0f : getOffset$material3()) + f, ((DefaultDraggableAnchors) this.anchoredDraggableState.getAnchors()).minPosition(), ((DefaultDraggableAnchors) this.anchoredDraggableState.getAnchors()).maxPosition());
    }

    public final Object partialExpand(Continuation continuation) {
        Object objAnimateTo$material3;
        if (this.skipPartiallyExpanded) {
            Path$$ExternalSyntheticBUOutline0.m$1("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
            return null;
        }
        Function1 function1 = this.confirmValueChange;
        SheetValue sheetValue = SheetValue.PartiallyExpanded;
        return (((Boolean) function1.invoke(sheetValue)).booleanValue() && (objAnimateTo$material3 = animateTo$material3(sheetValue, this.hideMotionSpec, continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objAnimateTo$material3 : Unit.INSTANCE;
    }

    public final float requireOffset() {
        return this.anchoredDraggableState.requireOffset();
    }

    public final void setAnchoredDraggableMotionSpec$material3(AnimationSpec animationSpec) {
        this.anchoredDraggableMotionSpec = animationSpec;
    }

    public final void setAnchoredDraggableState$material3(AnchoredDraggableState anchoredDraggableState) {
        this.anchoredDraggableState = anchoredDraggableState;
    }

    public final void setHideMotionSpec$material3(FiniteAnimationSpec finiteAnimationSpec) {
        this.hideMotionSpec = finiteAnimationSpec;
    }

    public final void setShowMotionSpec$material3(FiniteAnimationSpec finiteAnimationSpec) {
        this.showMotionSpec = finiteAnimationSpec;
    }

    public final Object show(Continuation continuation) {
        Object objAnimateTo$material3;
        SheetValue sheetValue = getHasPartiallyExpandedState() ? SheetValue.PartiallyExpanded : SheetValue.Expanded;
        return (((Boolean) this.confirmValueChange.invoke(sheetValue)).booleanValue() && (objAnimateTo$material3 = animateTo$material3(sheetValue, this.showMotionSpec, continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objAnimateTo$material3 : Unit.INSTANCE;
    }

    public final Object snapTo$material3(SheetValue sheetValue, Continuation continuation) {
        Object objSnapTo = AnchoredDraggableKt.snapTo(this.anchoredDraggableState, sheetValue, continuation);
        return objSnapTo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSnapTo : Unit.INSTANCE;
    }
}
