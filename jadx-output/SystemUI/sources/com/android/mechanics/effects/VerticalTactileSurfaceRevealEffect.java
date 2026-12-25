package com.android.mechanics.effects;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.Guarantee;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.builder.Effect;
import com.android.mechanics.spec.builder.EffectApplyScope;
import com.android.mechanics.spec.builder.MotionSpecBuilderImpl;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VerticalTactileSurfaceRevealEffect implements Effect.PlaceableBetween {
    public final float guaranteeDistance;
    private final Function0 maxCornerSize;
    public final float phase1FractionalInput;
    public final float phase1HeightMin;
    public final float phase1MarginX;
    public final float phase2FractionalInput;
    public final float phase2HeightPercentStart;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Defaults {
        public static final Defaults INSTANCE = new Defaults();
        public static final float MaxCornerSize = Dp.m4514constructorimpl(32.0f);
        public static final float GuaranteeDistance = Dp.m4514constructorimpl(8.0f);
        public static final float Phase1HeightMin = Dp.m4514constructorimpl(8.0f);
        public static final float Phase1MarginX = Dp.m4514constructorimpl(32.0f);

        /* renamed from: getGuaranteeDistance-D9Ej5fM, reason: not valid java name */
        public final float m5193getGuaranteeDistanceD9Ej5fM() {
            return GuaranteeDistance;
        }

        /* renamed from: getMaxCornerSize-D9Ej5fM, reason: not valid java name */
        public final float m5194getMaxCornerSizeD9Ej5fM() {
            return MaxCornerSize;
        }

        /* renamed from: getPhase1HeightMin-D9Ej5fM, reason: not valid java name */
        public final float m5195getPhase1HeightMinD9Ej5fM() {
            return Phase1HeightMin;
        }

        /* renamed from: getPhase1MarginX-D9Ej5fM, reason: not valid java name */
        public final float m5196getPhase1MarginXD9Ej5fM() {
            return Phase1MarginX;
        }
    }

    public VerticalTactileSurfaceRevealEffect(Function0 function0, float f, float f2, float f3, float f4, float f5, float f6) {
        this.maxCornerSize = function0;
        this.guaranteeDistance = f;
        this.phase1HeightMin = f2;
        this.phase1MarginX = f3;
        this.phase1FractionalInput = f4;
        this.phase2HeightPercentStart = f5;
        this.phase2FractionalInput = f6;
        if (Dp.m4513compareTo0680j_4(f2, Dp.m4514constructorimpl(0.0f)) < 0) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            throw null;
        }
        if (0.0f > f5 || f5 > 1.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            throw null;
        }
    }

    public final Function0 component1() {
        return this.maxCornerSize;
    }

    /* renamed from: copy-hFKHopI, reason: not valid java name */
    public final VerticalTactileSurfaceRevealEffect m5189copyhFKHopI(Function0 function0, float f, float f2, float f3, float f4, float f5, float f6) {
        return new VerticalTactileSurfaceRevealEffect(function0, f, f2, f3, f4, f5, f6);
    }

    @Override // com.android.mechanics.spec.builder.Effect.PlaceableBetween
    /* renamed from: createSpec-5bR-uw0 */
    public void mo5182createSpec5bRuw0(EffectApplyScope effectApplyScope, float f, BreakpointKey breakpointKey, float f2, BreakpointKey breakpointKey2, long j) {
        float f3 = f2 - f;
        Guarantee.InputDelta inputDelta = new Guarantee.InputDelta(((MotionSpecBuilderImpl) effectApplyScope).$$delegate_0.mo239toPx0680j_4(this.guaranteeDistance));
        MotionSpecBuilderImpl motionSpecBuilderImpl = (MotionSpecBuilderImpl) effectApplyScope;
        float fMo239toPx0680j_4 = motionSpecBuilderImpl.$$delegate_0.mo239toPx0680j_4(this.phase1HeightMin);
        if (fMo239toPx0680j_4 > f3) {
            fMo239toPx0680j_4 = f3;
        }
        float f4 = this.phase2HeightPercentStart * f3;
        if (f4 < fMo239toPx0680j_4) {
            f4 = fMo239toPx0680j_4;
        }
        if (f4 > f3) {
            f4 = f3;
        }
        Mapping.Fixed zero = Mapping.Companion.getZero();
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticLambda1 verticalTactileSurfaceRevealEffect$$ExternalSyntheticLambda1 = new VerticalTactileSurfaceRevealEffect$$ExternalSyntheticLambda1();
        verticalTactileSurfaceRevealEffect$$ExternalSyntheticLambda1.f$0 = inputDelta;
        verticalTactileSurfaceRevealEffect$$ExternalSyntheticLambda1.f$1 = f;
        verticalTactileSurfaceRevealEffect$$ExternalSyntheticLambda1.f$2 = fMo239toPx0680j_4;
        verticalTactileSurfaceRevealEffect$$ExternalSyntheticLambda1.f$3 = this;
        verticalTactileSurfaceRevealEffect$$ExternalSyntheticLambda1.f$4 = f4;
        verticalTactileSurfaceRevealEffect$$ExternalSyntheticLambda1.f$5 = f3;
        VarHandle.storeStoreFence();
        motionSpecBuilderImpl.unidirectional(zero, CollectionsKt__CollectionsKt.emptyList(), verticalTactileSurfaceRevealEffect$$ExternalSyntheticLambda1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerticalTactileSurfaceRevealEffect)) {
            return false;
        }
        VerticalTactileSurfaceRevealEffect verticalTactileSurfaceRevealEffect = (VerticalTactileSurfaceRevealEffect) obj;
        return Intrinsics.areEqual(this.maxCornerSize, verticalTactileSurfaceRevealEffect.maxCornerSize) && Dp.m4515equalsimpl0(this.guaranteeDistance, verticalTactileSurfaceRevealEffect.guaranteeDistance) && Dp.m4515equalsimpl0(this.phase1HeightMin, verticalTactileSurfaceRevealEffect.phase1HeightMin) && Dp.m4515equalsimpl0(this.phase1MarginX, verticalTactileSurfaceRevealEffect.phase1MarginX) && Float.compare(this.phase1FractionalInput, verticalTactileSurfaceRevealEffect.phase1FractionalInput) == 0 && Float.compare(this.phase2HeightPercentStart, verticalTactileSurfaceRevealEffect.phase2HeightPercentStart) == 0 && Float.compare(this.phase2FractionalInput, verticalTactileSurfaceRevealEffect.phase2FractionalInput) == 0;
    }

    /* renamed from: getGuaranteeDistance-D9Ej5fM, reason: not valid java name */
    public final float m5190getGuaranteeDistanceD9Ej5fM() {
        return this.guaranteeDistance;
    }

    public final Function0 getMaxCornerSize() {
        return this.maxCornerSize;
    }

    public final float getPhase1FractionalInput() {
        return this.phase1FractionalInput;
    }

    /* renamed from: getPhase1HeightMin-D9Ej5fM, reason: not valid java name */
    public final float m5191getPhase1HeightMinD9Ej5fM() {
        return this.phase1HeightMin;
    }

    /* renamed from: getPhase1MarginX-D9Ej5fM, reason: not valid java name */
    public final float m5192getPhase1MarginXD9Ej5fM() {
        return this.phase1MarginX;
    }

    public final float getPhase2FractionalInput() {
        return this.phase2FractionalInput;
    }

    public final float getPhase2HeightPercentStart() {
        return this.phase2HeightPercentStart;
    }

    public final int hashCode() {
        int iHashCode = this.maxCornerSize.hashCode() * 31;
        Dp.Companion companion = Dp.Companion;
        return Float.hashCode(this.phase2FractionalInput) + ChangeSize$$ExternalSyntheticOutline0.m(this.phase2HeightPercentStart, ChangeSize$$ExternalSyntheticOutline0.m(this.phase1FractionalInput, ChangeSize$$ExternalSyntheticOutline0.m(this.phase1MarginX, ChangeSize$$ExternalSyntheticOutline0.m(this.phase1HeightMin, ChangeSize$$ExternalSyntheticOutline0.m(this.guaranteeDistance, iHashCode, 31), 31), 31), 31), 31);
    }

    public String toString() {
        Function0 function0 = this.maxCornerSize;
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.guaranteeDistance);
        String strM4516toStringimpl2 = Dp.m4516toStringimpl(this.phase1HeightMin);
        String strM4516toStringimpl3 = Dp.m4516toStringimpl(this.phase1MarginX);
        StringBuilder sb = new StringBuilder("VerticalTactileSurfaceRevealEffect(maxCornerSize=");
        sb.append(function0);
        sb.append(", guaranteeDistance=");
        sb.append(strM4516toStringimpl);
        sb.append(", phase1HeightMin=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, strM4516toStringimpl2, ", phase1MarginX=", strM4516toStringimpl3, ", phase1FractionalInput=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, this.phase1FractionalInput, ", phase2HeightPercentStart=", this.phase2HeightPercentStart, ", phase2FractionalInput=");
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.phase2FractionalInput, ")", sb);
    }
}
