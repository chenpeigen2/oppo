package com.coui.appcompat.passworddial.gesture;

import android.graphics.RectF;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.PathSegment$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PasswordDialGestureRegionSnapshot {
    private final TouchArea activeTouchArea;
    private final RectF centerBand;
    private final float[] columnDividerXs;
    private final RectF dialMatrixBounds;
    private final RectF gestureHostBounds;
    private final List<RectF> keyDeferRects;
    private final Pair<Float, Float> lastTouchInHost;
    private final RectF leftBand;
    public final boolean panelRevealMode;
    private final RectF revealPanelBounds;
    private final RectF rightBand;

    /* JADX WARN: Multi-variable type inference failed */
    public PasswordDialGestureRegionSnapshot(RectF rectF, RectF rectF2, RectF rectF3, RectF rectF4, RectF rectF5, float[] fArr, RectF rectF6, List<? extends RectF> list, TouchArea touchArea, Pair<Float, Float> pair, boolean z) {
        this.gestureHostBounds = rectF;
        this.revealPanelBounds = rectF2;
        this.leftBand = rectF3;
        this.centerBand = rectF4;
        this.rightBand = rectF5;
        this.columnDividerXs = fArr;
        this.dialMatrixBounds = rectF6;
        this.keyDeferRects = list;
        this.activeTouchArea = touchArea;
        this.lastTouchInHost = pair;
        this.panelRevealMode = z;
    }

    public final RectF component1() {
        return this.gestureHostBounds;
    }

    public final Pair<Float, Float> component10() {
        return this.lastTouchInHost;
    }

    public final RectF component2() {
        return this.revealPanelBounds;
    }

    public final RectF component3() {
        return this.leftBand;
    }

    public final RectF component4() {
        return this.centerBand;
    }

    public final RectF component5() {
        return this.rightBand;
    }

    public final float[] component6() {
        return this.columnDividerXs;
    }

    public final RectF component7() {
        return this.dialMatrixBounds;
    }

    public final List<RectF> component8() {
        return this.keyDeferRects;
    }

    public final TouchArea component9() {
        return this.activeTouchArea;
    }

    public final PasswordDialGestureRegionSnapshot copy(RectF rectF, RectF rectF2, RectF rectF3, RectF rectF4, RectF rectF5, float[] fArr, RectF rectF6, List<? extends RectF> list, TouchArea touchArea, Pair<Float, Float> pair, boolean z) {
        return new PasswordDialGestureRegionSnapshot(rectF, rectF2, rectF3, rectF4, rectF5, fArr, rectF6, list, touchArea, pair, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordDialGestureRegionSnapshot)) {
            return false;
        }
        PasswordDialGestureRegionSnapshot passwordDialGestureRegionSnapshot = (PasswordDialGestureRegionSnapshot) obj;
        return Intrinsics.areEqual(this.gestureHostBounds, passwordDialGestureRegionSnapshot.gestureHostBounds) && Intrinsics.areEqual(this.revealPanelBounds, passwordDialGestureRegionSnapshot.revealPanelBounds) && Intrinsics.areEqual(this.leftBand, passwordDialGestureRegionSnapshot.leftBand) && Intrinsics.areEqual(this.centerBand, passwordDialGestureRegionSnapshot.centerBand) && Intrinsics.areEqual(this.rightBand, passwordDialGestureRegionSnapshot.rightBand) && Intrinsics.areEqual(this.columnDividerXs, passwordDialGestureRegionSnapshot.columnDividerXs) && Intrinsics.areEqual(this.dialMatrixBounds, passwordDialGestureRegionSnapshot.dialMatrixBounds) && Intrinsics.areEqual(this.keyDeferRects, passwordDialGestureRegionSnapshot.keyDeferRects) && this.activeTouchArea == passwordDialGestureRegionSnapshot.activeTouchArea && Intrinsics.areEqual(this.lastTouchInHost, passwordDialGestureRegionSnapshot.lastTouchInHost) && this.panelRevealMode == passwordDialGestureRegionSnapshot.panelRevealMode;
    }

    public final TouchArea getActiveTouchArea() {
        return this.activeTouchArea;
    }

    public final RectF getCenterBand() {
        return this.centerBand;
    }

    public final float[] getColumnDividerXs() {
        return this.columnDividerXs;
    }

    public final RectF getDialMatrixBounds() {
        return this.dialMatrixBounds;
    }

    public final RectF getGestureHostBounds() {
        return this.gestureHostBounds;
    }

    public final List<RectF> getKeyDeferRects() {
        return this.keyDeferRects;
    }

    public final Pair<Float, Float> getLastTouchInHost() {
        return this.lastTouchInHost;
    }

    public final RectF getLeftBand() {
        return this.leftBand;
    }

    public final boolean getPanelRevealMode() {
        return this.panelRevealMode;
    }

    public final RectF getRevealPanelBounds() {
        return this.revealPanelBounds;
    }

    public final RectF getRightBand() {
        return this.rightBand;
    }

    public final int hashCode() {
        int iHashCode = this.gestureHostBounds.hashCode() * 31;
        RectF rectF = this.revealPanelBounds;
        int iM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.columnDividerXs, (this.rightBand.hashCode() + ((this.centerBand.hashCode() + ((this.leftBand.hashCode() + ((iHashCode + (rectF == null ? 0 : rectF.hashCode())) * 31)) * 31)) * 31)) * 31, 31);
        RectF rectF2 = this.dialMatrixBounds;
        int iM2 = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iM + (rectF2 == null ? 0 : rectF2.hashCode())) * 31, 31, this.keyDeferRects);
        TouchArea touchArea = this.activeTouchArea;
        int iHashCode2 = (iM2 + (touchArea == null ? 0 : touchArea.hashCode())) * 31;
        Pair<Float, Float> pair = this.lastTouchInHost;
        return Boolean.hashCode(this.panelRevealMode) + ((iHashCode2 + (pair != null ? pair.hashCode() : 0)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PasswordDialGestureRegionSnapshot(gestureHostBounds=");
        sb.append(this.gestureHostBounds);
        sb.append(", revealPanelBounds=");
        sb.append(this.revealPanelBounds);
        sb.append(", leftBand=");
        sb.append(this.leftBand);
        sb.append(", centerBand=");
        sb.append(this.centerBand);
        sb.append(", rightBand=");
        sb.append(this.rightBand);
        sb.append(", columnDividerXs=");
        PathSegment$$ExternalSyntheticOutline0.m(this.columnDividerXs, sb, ", dialMatrixBounds=");
        sb.append(this.dialMatrixBounds);
        sb.append(", keyDeferRects=");
        sb.append(this.keyDeferRects);
        sb.append(", activeTouchArea=");
        sb.append(this.activeTouchArea);
        sb.append(", lastTouchInHost=");
        sb.append(this.lastTouchInHost);
        sb.append(", panelRevealMode=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.panelRevealMode, ')');
    }
}
