package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MinimumInteractiveBalancedPaddingNode extends Modifier.Node implements LayoutModifierNode {
    private AnimationSpec animationSpec;
    public boolean hasVisibleLeadingContent;
    public boolean hasVisibleTrailingContent;
    private Animatable paddingAnimation;

    public MinimumInteractiveBalancedPaddingNode(boolean z, boolean z2, AnimationSpec animationSpec) {
        this.hasVisibleLeadingContent = z;
        this.hasVisibleTrailingContent = z2;
        this.animationSpec = animationSpec;
        this.paddingAnimation = AnimatableKt.Animatable((z || z2) ? 0.0f : 1.0f, 0.01f);
    }

    public final AnimationSpec getAnimationSpec() {
        return this.animationSpec;
    }

    public final boolean getHasVisibleLeadingContent() {
        return this.hasVisibleLeadingContent;
    }

    public final boolean getHasVisibleTrailingContent() {
        return this.hasVisibleTrailingContent;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        float f;
        float f2;
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        if (this.hasVisibleLeadingContent && this.hasVisibleTrailingContent) {
            f = 0.0f;
            f2 = 0.0f;
        } else {
            float fFloatValue = ((Number) this.paddingAnimation.getValue()).floatValue();
            int i = placeableMo3825measureBRTryo0.get(InteractiveComponentSizeKt.getMinimumInteractiveTopAlignmentLine());
            f = i != Integer.MIN_VALUE ? i * fFloatValue : 0.0f;
            int i2 = placeableMo3825measureBRTryo0.get(InteractiveComponentSizeKt.getMinimumInteractiveLeftAlignmentLine());
            f2 = i2 != Integer.MIN_VALUE ? i2 * fFloatValue : 0.0f;
        }
        int width = placeableMo3825measureBRTryo0.getWidth();
        float f3 = (f - f2) * 2.0f;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        int iRound = Math.round(f3) + width;
        float f4 = (f2 - f) * 2.0f;
        int iRound2 = Math.round(f4 >= 0.0f ? f4 : 0.0f) + placeableMo3825measureBRTryo0.getHeight();
        MinimumInteractiveBalancedPaddingNode$$ExternalSyntheticLambda0 minimumInteractiveBalancedPaddingNode$$ExternalSyntheticLambda0 = new MinimumInteractiveBalancedPaddingNode$$ExternalSyntheticLambda0();
        minimumInteractiveBalancedPaddingNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        minimumInteractiveBalancedPaddingNode$$ExternalSyntheticLambda0.f$1 = iRound;
        minimumInteractiveBalancedPaddingNode$$ExternalSyntheticLambda0.f$2 = iRound2;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iRound, iRound2, null, minimumInteractiveBalancedPaddingNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    public final void setAnimationSpec(AnimationSpec animationSpec) {
        this.animationSpec = animationSpec;
    }

    public final void setHasVisibleLeadingContent(boolean z) {
        this.hasVisibleLeadingContent = z;
    }

    public final void setHasVisibleTrailingContent(boolean z) {
        this.hasVisibleTrailingContent = z;
    }
}
