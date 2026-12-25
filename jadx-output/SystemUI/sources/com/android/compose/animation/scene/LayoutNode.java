package com.android.compose.animation.scene;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ApproachIntrinsicMeasureScope;
import androidx.compose.ui.layout.ApproachLayoutModifierNode;
import androidx.compose.ui.layout.ApproachMeasureScope;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.Element;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LayoutNode extends Modifier.Node implements ApproachLayoutModifierNode, LayoutAwareModifierNode {
    private SceneTransitionLayoutImpl layoutImpl;
    private TransitionState transitionState;

    public LayoutNode(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, TransitionState transitionState) {
        this.layoutImpl = sceneTransitionLayoutImpl;
        this.transitionState = transitionState;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: approachMeasure-3p2s80s */
    public MeasureResult mo67approachMeasure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j) {
        int width;
        int height;
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        TransitionState transitionState = this.transitionState;
        TransitionState.Transition.ChangeScene changeScene = transitionState instanceof TransitionState.Transition.ChangeScene ? (TransitionState.Transition.ChangeScene) transitionState : null;
        if (changeScene == null) {
            width = placeableMo3825measureBRTryo0.getWidth();
            height = placeableMo3825measureBRTryo0.getHeight();
        } else {
            long jM4926getTargetSizeYbymL2g = this.layoutImpl.scene$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(changeScene.getFromScene()).m4926getTargetSizeYbymL2g();
            long jM4926getTargetSizeYbymL2g2 = this.layoutImpl.scene$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(changeScene.getToScene()).m4926getTargetSizeYbymL2g();
            Element.Companion companion = Element.Companion;
            if (IntSize.m4575equalsimpl0(jM4926getTargetSizeYbymL2g, companion.m4875getSizeUnspecifiedYbymL2g())) {
                Path$$ExternalSyntheticBUOutline0.m$1("fromSize is unspecified ");
                return null;
            }
            if (IntSize.m4575equalsimpl0(jM4926getTargetSizeYbymL2g2, companion.m4875getSizeUnspecifiedYbymL2g())) {
                Path$$ExternalSyntheticBUOutline0.m$1("toSize is unspecified");
                return null;
            }
            if (IntSize.m4575equalsimpl0(jM4926getTargetSizeYbymL2g, jM4926getTargetSizeYbymL2g2)) {
                width = (int) (jM4926getTargetSizeYbymL2g >> 32);
                height = (int) (jM4926getTargetSizeYbymL2g & 4294967295L);
            } else {
                long jM5116lerpe0twbBA = MathHelpersKt.m5116lerpe0twbBA(jM4926getTargetSizeYbymL2g, jM4926getTargetSizeYbymL2g2, changeScene.getProgress());
                width = (int) (jM5116lerpe0twbBA >> 32);
                height = 0;
                if (width < 0) {
                    width = 0;
                }
                int i = (int) (jM5116lerpe0twbBA & 4294967295L);
                if (i >= 0) {
                    height = i;
                }
            }
        }
        int i2 = width;
        int i3 = height;
        LayoutNode$$ExternalSyntheticLambda0 layoutNode$$ExternalSyntheticLambda0 = new LayoutNode$$ExternalSyntheticLambda0();
        layoutNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(approachMeasureScope, i2, i3, null, layoutNode$$ExternalSyntheticLambda0, 4, null);
    }

    public final SceneTransitionLayoutImpl getLayoutImpl() {
        return this.layoutImpl;
    }

    public final TransitionState getTransitionState() {
        return this.transitionState;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: isMeasurementApproachInProgress-ozmzZPI */
    public final boolean mo68isMeasurementApproachInProgressozmzZPI(long j) {
        return this.transitionState instanceof TransitionState.Transition.ChangeScene;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public /* bridge */ /* synthetic */ boolean isPlacementApproachInProgress(Placeable.PlacementScope placementScope, LayoutCoordinates layoutCoordinates) {
        return super.isPlacementApproachInProgress(placementScope, layoutCoordinates);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public /* bridge */ /* synthetic */ int maxApproachIntrinsicHeight(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxApproachIntrinsicHeight(approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public /* bridge */ /* synthetic */ int maxApproachIntrinsicWidth(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxApproachIntrinsicWidth(approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public /* bridge */ /* synthetic */ MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        return super.mo50measure3p2s80s(measureScope, measurable, j);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public /* bridge */ /* synthetic */ int minApproachIntrinsicHeight(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minApproachIntrinsicHeight(approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public /* bridge */ /* synthetic */ int minApproachIntrinsicWidth(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minApproachIntrinsicWidth(approachIntrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public /* bridge */ /* synthetic */ void onPlaced(LayoutCoordinates layoutCoordinates) {
        super.onPlaced(layoutCoordinates);
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode, androidx.compose.ui.node.MeasuredSizeAwareModifierNode
    /* renamed from: onRemeasured-ozmzZPI */
    public final void mo231onRemeasuredozmzZPI(long j) {
        this.layoutImpl.m4905x77b1cea7(j);
    }

    public final void setLayoutImpl(SceneTransitionLayoutImpl sceneTransitionLayoutImpl) {
        this.layoutImpl = sceneTransitionLayoutImpl;
    }

    public final void setTransitionState(TransitionState transitionState) {
        this.transitionState = transitionState;
    }
}
