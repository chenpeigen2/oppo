package com.android.systemui.statusbar.notification.stack.shared.model;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ShadeScrollState {
    public final boolean isScrolledToTop;
    public final int maxScrollPosition;
    public final int scrollPosition;

    public ShadeScrollState(int i, int i2, boolean z) {
        this.isScrolledToTop = z;
        this.scrollPosition = i;
        this.maxScrollPosition = i2;
    }

    public final ShadeScrollState copy(boolean z, int i, int i2) {
        return new ShadeScrollState(i, i2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadeScrollState)) {
            return false;
        }
        ShadeScrollState shadeScrollState = (ShadeScrollState) obj;
        return this.isScrolledToTop == shadeScrollState.isScrolledToTop && this.scrollPosition == shadeScrollState.scrollPosition && this.maxScrollPosition == shadeScrollState.maxScrollPosition;
    }

    public final int getMaxScrollPosition() {
        return this.maxScrollPosition;
    }

    public final int getScrollPosition() {
        return this.scrollPosition;
    }

    public final int hashCode() {
        return Integer.hashCode(this.maxScrollPosition) + MonoSpline$$ExternalSyntheticOutline0.m(this.scrollPosition, Boolean.hashCode(this.isScrolledToTop) * 31, 31);
    }

    public String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.maxScrollPosition, ")", OplusLockIconView$$ExternalSyntheticOutline0.m("ShadeScrollState(isScrolledToTop=", this.scrollPosition, ", scrollPosition=", ", maxScrollPosition=", this.isScrolledToTop));
    }

    public /* synthetic */ ShadeScrollState() {
        this(0, 0, true);
    }
}
