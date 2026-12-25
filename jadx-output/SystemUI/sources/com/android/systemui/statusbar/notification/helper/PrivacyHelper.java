package com.android.systemui.statusbar.notification.helper;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PrivacyHelper {
    public static /* synthetic */ boolean needEncrypted$default(PrivacyHelper privacyHelper, String str, int i, String str2, NotificationEntry notificationEntry, int i2) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            notificationEntry = null;
        }
        return privacyHelper.needEncrypted(str, i, str2, notificationEntry, false);
    }

    public void addAppHideListener(Runnable runnable) {
    }

    public void addEncryptedChangedListener(Runnable runnable) {
    }

    public boolean isAppHidden(String str, int i) {
        return false;
    }

    public boolean isAppLocked(String str, int i) {
        return false;
    }

    public final boolean needEncrypted(String str, int i) {
        return needEncrypted$default(this, str, i, null, null, 28);
    }

    public boolean needsRedactionOverride(NotificationEntry notificationEntry) {
        return false;
    }

    public void removeAppHideListener(Runnable runnable) {
    }

    public void removeEncryptedChangedListener(Runnable runnable) {
    }

    public boolean shouldHideNotiContentWhenLockScreen(NotificationEntry notificationEntry, String str) {
        return false;
    }

    public final boolean needEncrypted(String str, int i, String str2) {
        return needEncrypted$default(this, str, i, str2, null, 24);
    }

    public final boolean needEncrypted(String str, int i, String str2, NotificationEntry notificationEntry) {
        return needEncrypted$default(this, str, i, str2, notificationEntry, 16);
    }

    public boolean needEncrypted(String str, int i, String str2, NotificationEntry notificationEntry, boolean z) {
        return false;
    }
}
