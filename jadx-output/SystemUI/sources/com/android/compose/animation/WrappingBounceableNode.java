package com.android.compose.animation;

import androidx.compose.foundation.gestures.Orientation;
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
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WrappingBounceableNode extends Modifier.Node implements ApproachLayoutModifierNode {
    public boolean bounceEnd;
    private Bounceable bounceable;
    private Bounceable nextBounceable;
    private Orientation orientation;
    private Bounceable previousBounceable;

    public WrappingBounceableNode(Bounceable bounceable, Bounceable bounceable2, Bounceable bounceable3, Orientation orientation, boolean z) {
        this.bounceable = bounceable;
        this.previousBounceable = bounceable2;
        this.nextBounceable = bounceable3;
        this.orientation = orientation;
        this.bounceEnd = z;
    }

    public static final boolean isMeasurementApproachInProgress_ozmzZPI$isBouncing(Bounceable bounceable) {
        return (bounceable == null || Dp.m4515equalsimpl0(bounceable.mo4845getBounceD9Ej5fM(), Dp.m4514constructorimpl(0.0f))) ? false : true;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: approachMeasure-3p2s80s */
    public MeasureResult mo67approachMeasure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j) {
        return BounceableKt.m4846access$measurejqspCDo(approachMeasureScope, j, measurable, this.bounceable, this.previousBounceable, this.nextBounceable, this.orientation, this.bounceEnd, approachMeasureScope.mo3814getLookaheadSizeYbymL2g());
    }

    public final boolean getBounceEnd() {
        return this.bounceEnd;
    }

    public final Bounceable getBounceable() {
        return this.bounceable;
    }

    public final Bounceable getNextBounceable() {
        return this.nextBounceable;
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    public final Bounceable getPreviousBounceable() {
        return this.previousBounceable;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: isMeasurementApproachInProgress-ozmzZPI */
    public final boolean mo68isMeasurementApproachInProgressozmzZPI(long j) {
        return isMeasurementApproachInProgress_ozmzZPI$isBouncing(this.bounceable) || isMeasurementApproachInProgress_ozmzZPI$isBouncing(this.previousBounceable) || isMeasurementApproachInProgress_ozmzZPI$isBouncing(this.nextBounceable);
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

    public final void setBounceEnd(boolean z) {
        this.bounceEnd = z;
    }

    public final void setBounceable(Bounceable bounceable) {
        this.bounceable = bounceable;
    }

    public final void setNextBounceable(Bounceable bounceable) {
        this.nextBounceable = bounceable;
    }

    public final void setOrientation(Orientation orientation) {
        this.orientation = orientation;
    }

    public final void setPreviousBounceable(Bounceable bounceable) {
        this.previousBounceable = bounceable;
    }
}
