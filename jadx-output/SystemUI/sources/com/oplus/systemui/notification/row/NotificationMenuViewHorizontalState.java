package com.oplus.systemui.notification.row;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.backlight.ui.view.KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationMenuViewHorizontalState {
    public final int left;
    public final int right;
    public final float translationX;

    public NotificationMenuViewHorizontalState(float f, int i, int i2) {
        this.translationX = f;
        this.left = i;
        this.right = i2;
    }

    public final NotificationMenuViewHorizontalState copy(float f, int i, int i2) {
        return new NotificationMenuViewHorizontalState(f, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationMenuViewHorizontalState)) {
            return false;
        }
        NotificationMenuViewHorizontalState notificationMenuViewHorizontalState = (NotificationMenuViewHorizontalState) obj;
        return Float.compare(this.translationX, notificationMenuViewHorizontalState.translationX) == 0 && this.left == notificationMenuViewHorizontalState.left && this.right == notificationMenuViewHorizontalState.right;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getRight() {
        return this.right;
    }

    public final float getTranslationX() {
        return this.translationX;
    }

    public final int hashCode() {
        return Integer.hashCode(this.right) + MonoSpline$$ExternalSyntheticOutline0.m(this.left, Float.hashCode(this.translationX) * 31, 31);
    }

    public String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.right, ")", KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0.m(this.translationX, this.left, "NotificationMenuViewHorizontalState(translationX=", ", left=", ", right="));
    }
}
