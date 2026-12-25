package com.oplus.systemui.statusbar;

import android.app.Notification;
import android.app.admin.DevicePolicyManager;
import android.content.pm.UserInfo;
import android.util.SparseArray;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.OplusNotificationLockscreenUserManagerEx;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.helper.PrivacyHelper;
import dagger.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusNotificationLockscreenUserManagerExImpl extends OplusNotificationLockscreenUserManagerEx {
    private final Lazy devicePolicyManager;
    private NotificationLockscreenUserManager notificationLockscreenUserManager;
    private final Lazy privacyHelper;

    public OplusNotificationLockscreenUserManagerExImpl(Lazy lazy, Lazy lazy2) {
        this.devicePolicyManager = lazy;
        this.privacyHelper = lazy2;
    }

    @Override // com.android.systemui.statusbar.OplusNotificationLockscreenUserManagerEx
    public void init(NotificationLockscreenUserManager notificationLockscreenUserManager) {
        this.notificationLockscreenUserManager = notificationLockscreenUserManager;
    }

    @Override // com.android.systemui.statusbar.OplusNotificationLockscreenUserManagerEx
    public boolean needsRedaction(NotificationEntry notificationEntry, int i, SparseArray<UserInfo> sparseArray) {
        if (notificationEntry == null) {
            return false;
        }
        if (((PrivacyHelper) this.privacyHelper.get()).shouldHideNotiContentWhenLockScreen(notificationEntry, notificationEntry.getKey())) {
            return true;
        }
        int userId = notificationEntry.getSbn().getUserId();
        NotificationLockscreenUserManager notificationLockscreenUserManager = this.notificationLockscreenUserManager;
        boolean z = (notificationLockscreenUserManager == null || ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).userAllowsPrivateNotificationsInPublic(i)) ? false : true;
        boolean zContains = sparseArray.contains(userId);
        NotificationLockscreenUserManager notificationLockscreenUserManager2 = this.notificationLockscreenUserManager;
        boolean z2 = (!zContains && z) || (notificationLockscreenUserManager2 != null && !((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager2).userAllowsPrivateNotificationsInPublic(userId));
        Notification notification = notificationEntry.getSbn().getNotification();
        return notification != null && notification.visibility == 0 && z2;
    }

    @Override // com.android.systemui.statusbar.OplusNotificationLockscreenUserManagerEx
    public final boolean updateLockscreenNotificationSetting(int i) {
        boolean z = (((DevicePolicyManager) this.devicePolicyManager.get()).getKeyguardDisabledFeatures(null, i) & 4) == 0;
        NotificationLockscreenUserManager notificationLockscreenUserManager = this.notificationLockscreenUserManager;
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = notificationLockscreenUserManager instanceof NotificationLockscreenUserManagerImpl ? (NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager : null;
        Boolean boolValueOf = notificationLockscreenUserManagerImpl != null ? Boolean.valueOf(notificationLockscreenUserManagerImpl.mShowLockscreenNotifications) : null;
        if (notificationLockscreenUserManagerImpl != null) {
            notificationLockscreenUserManagerImpl.setShowLockscreenNotifications(z);
        }
        return !Intrinsics.areEqual(boolValueOf, Boolean.valueOf(z));
    }
}
