package com.android.systemui.statusbar.notification.stack;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusAmbientStateEx {
    public float getHeadTrackingHeight() {
        return 0.0f;
    }

    public int getMaxHeadsUpPullHeight() {
        return 0;
    }

    public abstract boolean isNotAodUiState();

    public abstract boolean isOnLockscreenNtfCenter();

    public abstract void reload();

    public void setHeadTrackingHeight(float f) {
    }

    public void setIsShadeOpening(boolean z) {
    }

    public void setSpringBackAnimation(boolean z) {
    }
}
