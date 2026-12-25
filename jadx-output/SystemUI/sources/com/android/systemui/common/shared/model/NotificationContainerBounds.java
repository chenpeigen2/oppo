package com.android.systemui.common.shared.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationContainerBounds {
    public final float bottom;
    public final float height;
    public final boolean isAnimated;
    public final float top;

    public NotificationContainerBounds(float f, float f2, boolean z) {
        this.top = f;
        this.bottom = f2;
        this.isAnimated = z;
        this.height = f2 - f;
    }

    public static /* synthetic */ NotificationContainerBounds copy$default(NotificationContainerBounds notificationContainerBounds, float f, float f2, boolean z, int i) {
        if ((i & 1) != 0) {
            f = notificationContainerBounds.top;
        }
        if ((i & 2) != 0) {
            f2 = notificationContainerBounds.bottom;
        }
        if ((i & 4) != 0) {
            z = notificationContainerBounds.isAnimated;
        }
        return notificationContainerBounds.copy(f, f2, z);
    }

    public final NotificationContainerBounds copy(float f, float f2, boolean z) {
        return new NotificationContainerBounds(f, f2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationContainerBounds)) {
            return false;
        }
        NotificationContainerBounds notificationContainerBounds = (NotificationContainerBounds) obj;
        return Float.compare(this.top, notificationContainerBounds.top) == 0 && Float.compare(this.bottom, notificationContainerBounds.bottom) == 0 && this.isAnimated == notificationContainerBounds.isAnimated;
    }

    public final float getBottom() {
        return this.bottom;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getTop() {
        return this.top;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isAnimated) + ChangeSize$$ExternalSyntheticOutline0.m(this.bottom, Float.hashCode(this.top) * 31, 31);
    }

    public String toString() {
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", MonoSpline$$ExternalSyntheticOutline0.m("NotificationContainerBounds(top=", this.top, ", bottom=", this.bottom, ", isAnimated="), this.isAnimated);
    }

    public /* synthetic */ NotificationContainerBounds() {
        this(0.0f, 0.0f, false);
    }
}
