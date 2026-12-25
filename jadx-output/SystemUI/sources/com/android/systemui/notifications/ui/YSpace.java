package com.android.systemui.notifications.ui;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class YSpace {
    public static final Companion Companion = new Companion();
    private static final YSpace Zero = new YSpace(0.0f, 0.0f);
    public final float bottom;
    public final float top;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final YSpace getZero() {
            return YSpace.Zero;
        }
    }

    public YSpace(float f, float f2) {
        this.top = f;
        this.bottom = f2;
    }

    public final YSpace copy(float f, float f2) {
        return new YSpace(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YSpace)) {
            return false;
        }
        YSpace ySpace = (YSpace) obj;
        return Float.compare(this.top, ySpace.top) == 0 && Float.compare(this.bottom, ySpace.bottom) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.bottom) + (Float.hashCode(this.top) * 31);
    }

    public String toString() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m("YSpace(top=", this.top, ", bottom=", this.bottom, ")");
    }
}
