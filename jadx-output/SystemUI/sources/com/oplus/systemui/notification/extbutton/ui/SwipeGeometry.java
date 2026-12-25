package com.oplus.systemui.notification.extbutton.ui;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SwipeGeometry {
    public final float cornerRadius;
    public final float translationX;

    public SwipeGeometry(float f, float f2) {
        this.translationX = f;
        this.cornerRadius = f2;
    }

    public final SwipeGeometry copy(float f, float f2) {
        return new SwipeGeometry(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SwipeGeometry)) {
            return false;
        }
        SwipeGeometry swipeGeometry = (SwipeGeometry) obj;
        return Float.compare(this.translationX, swipeGeometry.translationX) == 0 && Float.compare(this.cornerRadius, swipeGeometry.cornerRadius) == 0;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final float getTranslationX() {
        return this.translationX;
    }

    public final int hashCode() {
        return Float.hashCode(this.cornerRadius) + (Float.hashCode(this.translationX) * 31);
    }

    public String toString() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m("SwipeGeometry(translationX=", this.translationX, ", cornerRadius=", this.cornerRadius, ")");
    }
}
