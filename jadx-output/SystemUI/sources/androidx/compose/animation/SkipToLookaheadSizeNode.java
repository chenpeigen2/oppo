package androidx.compose.animation;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.ScaleFactor;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SkipToLookaheadSizeNode extends Modifier.Node implements LayoutModifierNode {
    private final MutableState isEnabled$delegate;
    private Constraints lookaheadConstraints;
    public long lookaheadSize = AnimationModifierKt.getInvalidSize();
    private final MutableState scaleToBounds$delegate;

    public SkipToLookaheadSizeNode(ScaleToBoundsImpl scaleToBoundsImpl, Function0 function0) {
        this.scaleToBounds$delegate = SnapshotStateKt.mutableStateOf(scaleToBoundsImpl, SnapshotStateKt.structuralEqualityPolicy());
        this.isEnabled$delegate = SnapshotStateKt.mutableStateOf(function0, SnapshotStateKt.structuralEqualityPolicy());
    }

    public final ScaleToBoundsImpl getScaleToBounds() {
        return (ScaleToBoundsImpl) this.scaleToBounds$delegate.getValue();
    }

    public final Function0 isEnabled() {
        return (Function0) this.isEnabled$delegate.getValue();
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return (intrinsicMeasureScope.isLookingAhead() || !AnimationModifierKt.m51isValidozmzZPI(this.lookaheadSize)) ? intrinsicMeasurable.maxIntrinsicHeight(i) : (int) (this.lookaheadSize & 4294967295L);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return (intrinsicMeasureScope.isLookingAhead() || !AnimationModifierKt.m51isValidozmzZPI(this.lookaheadSize)) ? intrinsicMeasurable.maxIntrinsicWidth(i) : (int) (this.lookaheadSize >> 32);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(final MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo3825measureBRTryo0;
        if (measureScope.isLookingAhead()) {
            this.lookaheadConstraints = Constraints.m4489boximpl(j);
        }
        if (!((Boolean) isEnabled().invoke()).booleanValue()) {
            final Placeable placeableMo3825measureBRTryo02 = measurable.mo3825measureBRTryo0(j);
            return MeasureScope.layout$default(measureScope, placeableMo3825measureBRTryo02.getWidth(), placeableMo3825measureBRTryo02.getHeight(), null, new Function1() { // from class: androidx.compose.animation.SkipToLookaheadSizeNode$measure$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ((Placeable.PlacementScope) obj).place(placeableMo3825measureBRTryo02, 0, 0, 0.0f);
                    return Unit.INSTANCE;
                }
            }, 4, null);
        }
        if (measureScope.isLookingAhead()) {
            placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
            this.lookaheadSize = (placeableMo3825measureBRTryo0.getWidth() << 32) | (placeableMo3825measureBRTryo0.getHeight() & 4294967295L);
        } else {
            Constraints constraints = this.lookaheadConstraints;
            constraints.getClass();
            placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(constraints.value);
        }
        final long jM4506constrain4WqzIAM = ConstraintsKt.m4506constrain4WqzIAM(j, this.lookaheadSize);
        final Placeable placeable = placeableMo3825measureBRTryo0;
        return MeasureScope.layout$default(measureScope, (int) (jM4506constrain4WqzIAM >> 32), (int) (4294967295L & jM4506constrain4WqzIAM), null, new Function1() { // from class: androidx.compose.animation.SkipToLookaheadSizeNode$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                final long jFloatToRawIntBits;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                ScaleToBoundsImpl scaleToBounds = this.this$0.getScaleToBounds();
                if (scaleToBounds == null) {
                    placementScope.place(placeable, 0, 0, 0.0f);
                } else {
                    ContentScale contentScale = scaleToBounds.getContentScale();
                    long j2 = this.this$0.lookaheadSize;
                    if (((int) (j2 >> 32)) == 0 || ((int) (j2 & 4294967295L)) == 0) {
                        jFloatToRawIntBits = (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L);
                        ScaleFactor.Companion companion = ScaleFactor.Companion;
                    } else {
                        jFloatToRawIntBits = contentScale.mo3823computeScaleFactorH7hwNQA(IntSizeKt.m4581toSizeozmzZPI(j2), IntSizeKt.m4581toSizeozmzZPI(jM4506constrain4WqzIAM));
                    }
                    long jMo2714alignKFBX0sM = scaleToBounds.getAlignment().mo2714alignKFBX0sM((MathKt.roundToInt(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) * ((int) (this.this$0.lookaheadSize >> 32))) << 32) | (MathKt.roundToInt(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) * ((int) (this.this$0.lookaheadSize & 4294967295L))) & 4294967295L), jM4506constrain4WqzIAM, measureScope.getLayoutDirection());
                    Placeable.PlacementScope.placeWithLayer$default(placementScope, placeable, (int) (jMo2714alignKFBX0sM >> 32), (int) (jMo2714alignKFBX0sM & 4294967295L), new Function1() { // from class: androidx.compose.animation.SkipToLookaheadSizeNode$measure$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj2);
                            reusableGraphicsLayerScope.setScaleX(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
                            reusableGraphicsLayerScope.setScaleY(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)));
                            reusableGraphicsLayerScope.mo3077setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(0.0f, 0.0f));
                            return Unit.INSTANCE;
                        }
                    }, 4);
                }
                return Unit.INSTANCE;
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return (intrinsicMeasureScope.isLookingAhead() || !AnimationModifierKt.m51isValidozmzZPI(this.lookaheadSize)) ? intrinsicMeasurable.minIntrinsicHeight(i) : (int) (this.lookaheadSize & 4294967295L);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return (intrinsicMeasureScope.isLookingAhead() || !AnimationModifierKt.m51isValidozmzZPI(this.lookaheadSize)) ? intrinsicMeasurable.minIntrinsicWidth(i) : (int) (this.lookaheadSize >> 32);
    }

    public final void setEnabled(Function0 function0) {
        this.isEnabled$delegate.setValue(function0);
    }

    public final void setScaleToBounds(ScaleToBoundsImpl scaleToBoundsImpl) {
        this.scaleToBounds$delegate.setValue(scaleToBoundsImpl);
    }
}
