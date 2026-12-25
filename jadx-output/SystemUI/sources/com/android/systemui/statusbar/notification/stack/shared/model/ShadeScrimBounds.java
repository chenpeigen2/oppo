package com.android.systemui.statusbar.notification.stack.shared.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Rect;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ShadeScrimBounds {
    public final float bottom;
    public final float height;
    public final float left;
    public final float right;
    public final float top;

    public ShadeScrimBounds(Rect rect) {
        this(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
    }

    public final ShadeScrimBounds copy(float f, float f2, float f3, float f4) {
        return new ShadeScrimBounds(f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadeScrimBounds)) {
            return false;
        }
        ShadeScrimBounds shadeScrimBounds = (ShadeScrimBounds) obj;
        return Float.compare(this.left, shadeScrimBounds.left) == 0 && Float.compare(this.top, shadeScrimBounds.top) == 0 && Float.compare(this.right, shadeScrimBounds.right) == 0 && Float.compare(this.bottom, shadeScrimBounds.bottom) == 0;
    }

    public final float getBottom() {
        return this.bottom;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getRight() {
        return this.right;
    }

    public final float getTop() {
        return this.top;
    }

    public final int hashCode() {
        return Float.hashCode(this.bottom) + ChangeSize$$ExternalSyntheticOutline0.m(this.right, ChangeSize$$ExternalSyntheticOutline0.m(this.top, Float.hashCode(this.left) * 31, 31), 31);
    }

    public final ShadeScrimBounds minus(int i, int i2) {
        if (i == 0 && i2 == 0) {
            return this;
        }
        float f = i;
        float f2 = i2;
        return new ShadeScrimBounds(this.left - f, this.top - f2, this.right - f, this.bottom - f2);
    }

    public String toString() {
        return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("ShadeScrimBounds(left=", this.left, ", top=", this.top, ", right="), this.right, ", bottom=", this.bottom, ")");
    }

    public ShadeScrimBounds(float f, float f2, float f3, float f4) {
        this.left = f;
        this.top = f2;
        this.right = f3;
        this.bottom = f4;
        this.height = f4 - f2;
    }
}
