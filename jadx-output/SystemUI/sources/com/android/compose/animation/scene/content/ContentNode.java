package com.android.compose.animation.scene.content;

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
import androidx.compose.ui.node.DelegatingNode;
import com.android.compose.animation.scene.Element;
import com.android.compose.ui.graphics.ContainerNode;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContentNode extends DelegatingNode implements ApproachLayoutModifierNode {
    private ContainerNode containerDelegate;
    private Content content;
    public boolean isElevationPossible;

    public ContentNode(Content content, boolean z) {
        this.content = content;
        this.isElevationPossible = z;
        this.containerDelegate = z ? (ContainerNode) delegate(new ContainerNode(content.getContainerState())) : null;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: approachMeasure-3p2s80s */
    public MeasureResult mo67approachMeasure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j) {
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        ContentNode$$ExternalSyntheticLambda0 contentNode$$ExternalSyntheticLambda0 = new ContentNode$$ExternalSyntheticLambda0(1);
        contentNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(approachMeasureScope, width, height, null, contentNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: isMeasurementApproachInProgress-ozmzZPI */
    public final boolean mo68isMeasurementApproachInProgressozmzZPI(long j) {
        return false;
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
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        if (!measureScope.isLookingAhead()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        this.content.m4927setTargetSizeozmzZPI((placeableMo3825measureBRTryo0.getHeight() & 4294967295L) | (placeableMo3825measureBRTryo0.getWidth() << 32));
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        ContentNode$$ExternalSyntheticLambda0 contentNode$$ExternalSyntheticLambda0 = new ContentNode$$ExternalSyntheticLambda0(0);
        contentNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, contentNode$$ExternalSyntheticLambda0, 4, null);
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

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.content.m4927setTargetSizeozmzZPI(Element.Companion.m4875getSizeUnspecifiedYbymL2g());
    }

    public final void update(Content content, boolean z) {
        if (!Intrinsics.areEqual(content, this.content)) {
            this.content.m4927setTargetSizeozmzZPI(Element.Companion.m4875getSizeUnspecifiedYbymL2g());
            this.content = content;
        }
        if (Intrinsics.areEqual(content, this.content) && z == this.isElevationPossible) {
            return;
        }
        this.isElevationPossible = z;
        ContainerNode containerNode = this.containerDelegate;
        if (containerNode != null) {
            undelegate(containerNode);
        }
        this.containerDelegate = z ? (ContainerNode) delegate(new ContainerNode(this.content.getContainerState())) : null;
    }
}
