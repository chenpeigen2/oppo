package com.android.compose.modifiers;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SizeAnimationModifierNode extends LayoutModifierNodeWithPassThroughIntrinsics {
    private Alignment alignment;
    private AnimationSpec animationSpec;
    private Function2 listener;
    public boolean lookaheadConstraintsAvailable;
    public long lookaheadSize = -9223372034707292160L;
    public long lookaheadConstraints = ConstraintsKt.Constraints$default(0, 0, 0, 0, 15);
    private final MutableState animData$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimData {
        private final Animatable anim;
        public long startSize;

        public AnimData(Animatable animatable, long j) {
            this.anim = animatable;
            this.startSize = j;
        }

        public final Animatable component1() {
            return this.anim;
        }

        /* renamed from: copy-O0kMr_c, reason: not valid java name */
        public final AnimData m4971copyO0kMr_c(Animatable animatable, long j) {
            return new AnimData(animatable, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnimData)) {
                return false;
            }
            AnimData animData = (AnimData) obj;
            return Intrinsics.areEqual(this.anim, animData.anim) && IntSize.m4575equalsimpl0(this.startSize, animData.startSize);
        }

        public final Animatable getAnim() {
            return this.anim;
        }

        /* renamed from: getStartSize-YbymL2g, reason: not valid java name */
        public final long m4972getStartSizeYbymL2g() {
            return this.startSize;
        }

        public final int hashCode() {
            return Long.hashCode(this.startSize) + (this.anim.hashCode() * 31);
        }

        /* renamed from: setStartSize-ozmzZPI, reason: not valid java name */
        public final void m4973setStartSizeozmzZPI(long j) {
            this.startSize = j;
        }

        public String toString() {
            return "AnimData(anim=" + this.anim + ", startSize=" + IntSize.m4576toStringimpl(this.startSize) + ")";
        }
    }

    /* renamed from: $r8$lambda$ot5Aub5IBMH9WYy-HpS4gwo36EI, reason: not valid java name */
    public static Unit m4969$r8$lambda$ot5Aub5IBMH9WYyHpS4gwo36EI(SizeAnimationModifierNode sizeAnimationModifierNode, long j, int i, int i2, MeasureScope measureScope, Placeable placeable, Placeable.PlacementScope placementScope) {
        placementScope.m3854place70tqf50(placeable, sizeAnimationModifierNode.alignment.mo2714alignKFBX0sM(j, (i2 & 4294967295L) | (i << 32), measureScope.getLayoutDirection()), 0.0f);
        return Unit.INSTANCE;
    }

    public SizeAnimationModifierNode(AnimationSpec animationSpec, Alignment alignment, Function2 function2) {
        this.animationSpec = animationSpec;
        this.alignment = alignment;
        this.listener = function2;
    }

    /* renamed from: setLookaheadConstraints-BRTryo0, reason: not valid java name */
    private final void m4970setLookaheadConstraintsBRTryo0(long j) {
        this.lookaheadConstraints = j;
        this.lookaheadConstraintsAvailable = true;
    }

    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final AnimData getAnimData() {
        return (AnimData) this.animData$delegate.getValue();
    }

    public final AnimationSpec getAnimationSpec() {
        return this.animationSpec;
    }

    public final Function2 getListener() {
        return this.listener;
    }

    @Override // com.android.compose.modifiers.LayoutModifierNodeWithPassThroughIntrinsics, androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo3825measureBRTryo0;
        long jM4506constrain4WqzIAM;
        if (measureScope.isLookingAhead()) {
            m4970setLookaheadConstraintsBRTryo0(j);
            placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        } else {
            placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(this.lookaheadConstraintsAvailable ? this.lookaheadConstraints : j);
        }
        Placeable placeable = placeableMo3825measureBRTryo0;
        long width = (placeable.getWidth() << 32) | (placeable.getHeight() & 4294967295L);
        if (measureScope.isLookingAhead()) {
            this.lookaheadSize = width;
            jM4506constrain4WqzIAM = width;
        } else {
            long j2 = !IntSize.m4575equalsimpl0(this.lookaheadSize, -9223372034707292160L) ? this.lookaheadSize : width;
            AnimData animData = getAnimData();
            if (animData != null) {
                boolean z = (IntSize.m4575equalsimpl0(j2, ((IntSize) animData.getAnim().getValue()).packedValue) || animData.getAnim().isRunning()) ? false : true;
                if (!IntSize.m4575equalsimpl0(j2, ((IntSize) animData.getAnim().getTargetValue()).packedValue) || z) {
                    animData.m4973setStartSizeozmzZPI(((IntSize) animData.getAnim().getValue()).packedValue);
                    BuildersKt.launch$default(getCoroutineScope(), null, null, new SizeAnimationModifierNode$animateTo$data$1$1(animData, j2, this, null), 3);
                }
            } else {
                animData = new AnimData(new Animatable(IntSize.m4573boximpl(j2), VectorConvertersKt.getVectorConverter(IntSize.Companion), IntSize.m4573boximpl(4294967297L), null, 8), j2);
            }
            setAnimData(animData);
            jM4506constrain4WqzIAM = ConstraintsKt.m4506constrain4WqzIAM(j, ((IntSize) animData.getAnim().getValue()).packedValue);
        }
        int i = (int) (jM4506constrain4WqzIAM >> 32);
        int i2 = (int) (jM4506constrain4WqzIAM & 4294967295L);
        SizeAnimationModifierNode$$ExternalSyntheticLambda0 sizeAnimationModifierNode$$ExternalSyntheticLambda0 = new SizeAnimationModifierNode$$ExternalSyntheticLambda0();
        sizeAnimationModifierNode$$ExternalSyntheticLambda0.f$0 = this;
        sizeAnimationModifierNode$$ExternalSyntheticLambda0.f$1 = width;
        sizeAnimationModifierNode$$ExternalSyntheticLambda0.f$2 = i;
        sizeAnimationModifierNode$$ExternalSyntheticLambda0.f$3 = i2;
        sizeAnimationModifierNode$$ExternalSyntheticLambda0.f$4 = measureScope;
        sizeAnimationModifierNode$$ExternalSyntheticLambda0.f$5 = placeable;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, sizeAnimationModifierNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.lookaheadSize = -9223372034707292160L;
        this.lookaheadConstraintsAvailable = false;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onReset() {
        setAnimData(null);
    }

    public final void setAlignment(Alignment alignment) {
        this.alignment = alignment;
    }

    public final void setAnimData(AnimData animData) {
        this.animData$delegate.setValue(animData);
    }

    public final void setAnimationSpec(AnimationSpec animationSpec) {
        this.animationSpec = animationSpec;
    }

    public final void setListener(Function2 function2) {
        this.listener = function2;
    }
}
