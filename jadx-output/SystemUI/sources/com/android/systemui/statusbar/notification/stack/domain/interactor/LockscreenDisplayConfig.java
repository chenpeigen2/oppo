package com.android.systemui.statusbar.notification.stack.domain.interactor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LockscreenDisplayConfig {
    public final boolean isOnLockscreen;
    public final int maxNotifications;

    public LockscreenDisplayConfig(boolean z, int i) {
        this.isOnLockscreen = z;
        this.maxNotifications = i;
    }

    public final LockscreenDisplayConfig copy(boolean z, int i) {
        return new LockscreenDisplayConfig(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LockscreenDisplayConfig)) {
            return false;
        }
        LockscreenDisplayConfig lockscreenDisplayConfig = (LockscreenDisplayConfig) obj;
        return this.isOnLockscreen == lockscreenDisplayConfig.isOnLockscreen && this.maxNotifications == lockscreenDisplayConfig.maxNotifications;
    }

    public final int getMaxNotifications() {
        return this.maxNotifications;
    }

    public final int hashCode() {
        return Integer.hashCode(this.maxNotifications) + (Boolean.hashCode(this.isOnLockscreen) * 31);
    }

    public String toString() {
        return "LockscreenDisplayConfig(isOnLockscreen=" + this.isOnLockscreen + ", maxNotifications=" + this.maxNotifications + ")";
    }
}
