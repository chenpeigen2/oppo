package com.android.compose.animation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BounceableNode extends Modifier.Node implements LayoutModifierNode {
    public boolean bounceEnd;
    private Bounceable bounceable;
    private Bounceable nextBounceable;
    private Orientation orientation;
    private Bounceable previousBounceable;

    public BounceableNode(Bounceable bounceable, Bounceable bounceable2, Bounceable bounceable3, Orientation orientation, boolean z) {
        this.bounceable = bounceable;
        this.previousBounceable = bounceable2;
        this.nextBounceable = bounceable3;
        this.orientation = orientation;
        this.bounceEnd = z;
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
        int iOrdinal = this.orientation.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            if (!Constraints.m4496getHasFixedWidthimpl(j)) {
                Path$$ExternalSyntheticBUOutline0.m$1("Modifier.bounceable() should receive a fixed width from its parent. Make sure that it is used *after* a fixed-width Modifier in the horizontal axis (like Modifier.fillMaxWidth() or Modifier.width()). If doing so is impossible and the bounceable has to wrap its content, set isWrappingContent to `true`.");
                return null;
            }
        } else if (!Constraints.m4495getHasFixedHeightimpl(j)) {
            Path$$ExternalSyntheticBUOutline0.m$1("Modifier.bounceable() should receive a fixed height from its parent. Make sure that it is used *after* a fixed-height Modifier in the vertical axis (like Modifier.fillMaxHeight() or Modifier.height()). If doing so is impossible and the bounceable has to wrap its content, set isWrappingContent to `true`.");
            return null;
        }
        return BounceableKt.m4846access$measurejqspCDo(measureScope, j, measurable, this.bounceable, this.previousBounceable, this.nextBounceable, this.orientation, this.bounceEnd, (Constraints.m4498getMaxWidthimpl(j) << 32) | (Constraints.m4497getMaxHeightimpl(j) & 4294967295L));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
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
