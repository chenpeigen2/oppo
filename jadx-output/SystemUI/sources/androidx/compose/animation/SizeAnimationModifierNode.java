package androidx.compose.animation;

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
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SizeAnimationModifierNode extends LayoutModifierNodeWithPassThroughIntrinsics {
    private Alignment alignment;
    private AnimationSpec animationSpec;
    private Function2 listener;
    public boolean lookaheadConstraintsAvailable;
    public long lookaheadSize = AnimationModifierKt.getInvalidSize();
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
        public final AnimData m76copyO0kMr_c(Animatable animatable, long j) {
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
        public final long m77getStartSizeYbymL2g() {
            return this.startSize;
        }

        public final int hashCode() {
            return Long.hashCode(this.startSize) + (this.anim.hashCode() * 31);
        }

        /* renamed from: setStartSize-ozmzZPI, reason: not valid java name */
        public final void m78setStartSizeozmzZPI(long j) {
            this.startSize = j;
        }

        public String toString() {
            return "AnimData(anim=" + this.anim + ", startSize=" + ((Object) IntSize.m4576toStringimpl(this.startSize)) + ')';
        }
    }

    public SizeAnimationModifierNode(AnimationSpec animationSpec, Alignment alignment, Function2 function2) {
        this.animationSpec = animationSpec;
        this.alignment = alignment;
        this.listener = function2;
    }

    /* renamed from: setLookaheadConstraints-BRTryo0, reason: not valid java name */
    private final void m75setLookaheadConstraintsBRTryo0(long j) {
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

    @Override // androidx.compose.animation.LayoutModifierNodeWithPassThroughIntrinsics, androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(final MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo3825measureBRTryo0;
        SizeAnimationModifierNode sizeAnimationModifierNode;
        long jM4506constrain4WqzIAM;
        if (measureScope.isLookingAhead()) {
            m75setLookaheadConstraintsBRTryo0(j);
            placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        } else {
            placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(this.lookaheadConstraintsAvailable ? this.lookaheadConstraints : j);
        }
        final Placeable placeable = placeableMo3825measureBRTryo0;
        final long height = (placeable.getHeight() & 4294967295L) | (placeable.getWidth() << 32);
        if (measureScope.isLookingAhead()) {
            this.lookaheadSize = height;
            sizeAnimationModifierNode = this;
            jM4506constrain4WqzIAM = height;
        } else {
            long j2 = AnimationModifierKt.m51isValidozmzZPI(this.lookaheadSize) ? this.lookaheadSize : height;
            AnimData animData = getAnimData();
            if (animData != null) {
                boolean z = (IntSize.m4575equalsimpl0(j2, ((IntSize) animData.getAnim().getValue()).packedValue) || animData.getAnim().isRunning()) ? false : true;
                if (!IntSize.m4575equalsimpl0(j2, ((IntSize) animData.getAnim().getTargetValue()).packedValue) || z) {
                    animData.m78setStartSizeozmzZPI(((IntSize) animData.getAnim().getValue()).packedValue);
                    sizeAnimationModifierNode = this;
                    BuildersKt.launch$default(getCoroutineScope(), null, null, new SizeAnimationModifierNode$animateTo$data$1$1(animData, j2, sizeAnimationModifierNode, null), 3);
                } else {
                    sizeAnimationModifierNode = this;
                }
            } else {
                sizeAnimationModifierNode = this;
                animData = new AnimData(new Animatable(IntSize.m4573boximpl(j2), VectorConvertersKt.getVectorConverter(IntSize.Companion), IntSize.m4573boximpl(4294967297L), null, 8), j2);
            }
            sizeAnimationModifierNode.setAnimData(animData);
            jM4506constrain4WqzIAM = ConstraintsKt.m4506constrain4WqzIAM(j, ((IntSize) animData.getAnim().getValue()).packedValue);
        }
        final int i = (int) (jM4506constrain4WqzIAM >> 32);
        final int i2 = (int) (jM4506constrain4WqzIAM & 4294967295L);
        final SizeAnimationModifierNode sizeAnimationModifierNode2 = sizeAnimationModifierNode;
        return MeasureScope.layout$default(measureScope, i, i2, null, new Function1() { // from class: androidx.compose.animation.SizeAnimationModifierNode$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((Placeable.PlacementScope) obj).m3854place70tqf50(placeable, this.this$0.getAlignment().mo2714alignKFBX0sM(height, (i << 32) | (i2 & 4294967295L), measureScope.getLayoutDirection()), 0.0f);
                return Unit.INSTANCE;
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.lookaheadSize = AnimationModifierKt.getInvalidSize();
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
