package com.android.systemui.common.ui.compose.windowinsets;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DisplayCutout {
    public final int bottom;
    public final int height;
    public final int left;
    private final CutoutLocation location;
    public final int right;
    public final int top;
    private final android.view.DisplayCutout viewDisplayCutoutKeyguardStatusBarView;
    public final int width;

    public DisplayCutout(int i, int i2, int i3, int i4, CutoutLocation cutoutLocation, android.view.DisplayCutout displayCutout) {
        this.left = i;
        this.top = i2;
        this.right = i3;
        this.bottom = i4;
        this.location = cutoutLocation;
        this.viewDisplayCutoutKeyguardStatusBarView = displayCutout;
        this.width = Math.abs(i3 - i);
        this.height = Math.abs(i4 - i2);
    }

    public final CutoutLocation component5() {
        return this.location;
    }

    public final android.view.DisplayCutout component6() {
        return this.viewDisplayCutoutKeyguardStatusBarView;
    }

    public final DisplayCutout copy(int i, int i2, int i3, int i4, CutoutLocation cutoutLocation, android.view.DisplayCutout displayCutout) {
        return new DisplayCutout(i, i2, i3, i4, cutoutLocation, displayCutout);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayCutout)) {
            return false;
        }
        DisplayCutout displayCutout = (DisplayCutout) obj;
        return this.left == displayCutout.left && this.top == displayCutout.top && this.right == displayCutout.right && this.bottom == displayCutout.bottom && this.location == displayCutout.location && Intrinsics.areEqual(this.viewDisplayCutoutKeyguardStatusBarView, displayCutout.viewDisplayCutoutKeyguardStatusBarView);
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getLeft() {
        return this.left;
    }

    public final CutoutLocation getLocation() {
        return this.location;
    }

    public final int getRight() {
        return this.right;
    }

    public final int getTop() {
        return this.top;
    }

    public final android.view.DisplayCutout getViewDisplayCutoutKeyguardStatusBarView() {
        return this.viewDisplayCutoutKeyguardStatusBarView;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int iHashCode = (this.location.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.bottom, MonoSpline$$ExternalSyntheticOutline0.m(this.right, MonoSpline$$ExternalSyntheticOutline0.m(this.top, Integer.hashCode(this.left) * 31, 31), 31), 31)) * 31;
        android.view.DisplayCutout displayCutout = this.viewDisplayCutoutKeyguardStatusBarView;
        return iHashCode + (displayCutout == null ? 0 : displayCutout.hashCode());
    }

    public String toString() {
        CutoutLocation cutoutLocation = this.location;
        android.view.DisplayCutout displayCutout = this.viewDisplayCutoutKeyguardStatusBarView;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("DisplayCutout(left=", this.left, this.top, ", top=", ", right=");
        RectList$$ExternalSyntheticOutline0.m(this.right, this.bottom, ", bottom=", ", location=", sbM);
        sbM.append(cutoutLocation);
        sbM.append(", viewDisplayCutoutKeyguardStatusBarView=");
        sbM.append(displayCutout);
        sbM.append(")");
        return sbM.toString();
    }
}
