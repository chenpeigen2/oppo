package com.oplus.systemui.notification.avater;

import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class SystemAvaterNotificationHelper {
    public static SystemAvaterNotificationHelper sInstance;
    public final String[] mBlackList;
    public int mCurrentUserId;
    public final LockPatternUtils mLockPatternUtils;
    public final NotificationManager mNotificationManager;
    public int mMultiSystemUserId = -10000;
    public int mMultiSystemNotifications = 0;
    public int mMainSystemNotifications = 0;
    public int mSendNotificationUserId = -10000;

    public SystemAvaterNotificationHelper(Context context) {
        this.mCurrentUserId = -10000;
        this.mBlackList = context.getResources().getStringArray(R.array.system_avater_package_black_list);
        this.mNotificationManager = (NotificationManager) context.getApplicationContext().getSystemService(NotificationManager.class);
        this.mCurrentUserId = ActivityManagerWrapper.getInstance().getCurrentUserId();
        this.mLockPatternUtils = new LockPatternUtils(context);
    }

    public static synchronized SystemAvaterNotificationHelper getInstance(Context context) {
        try {
            if (sInstance == null) {
                synchronized (SystemAvaterNotificationHelper.class) {
                    try {
                        if (sInstance == null) {
                            sInstance = new SystemAvaterNotificationHelper(context);
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    private int getMultiSystemUserId() {
        for (UserInfo userInfo : ((UserTracker) Dependency.sDependency.getDependencyInner(UserTracker.class)).getUserProfiles()) {
            if (userInfo != null && (userInfo.flags & 536870912) != 0) {
                return userInfo.id;
            }
        }
        return -10000;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void checkAndShowSystemAvatarNotification(android.content.Context r14, android.service.notification.StatusBarNotification r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.avater.SystemAvaterNotificationHelper.checkAndShowSystemAvatarNotification(android.content.Context, android.service.notification.StatusBarNotification):void");
    }

    public final void clearNotificationCount(boolean z) {
        int i;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("clearNotificationCount  mSendNotificationUserId=");
            sb.append(this.mSendNotificationUserId);
            sb.append("  currentUser:");
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mCurrentUserId, LogUtil.TAG_NOTIFICATION, "SystemAvaterNotificationHelper", sb);
        }
        int i2 = this.mSendNotificationUserId;
        if (i2 == -10000) {
            return;
        }
        if (z || (((i = this.mCurrentUserId) == 0 || i == this.mMultiSystemUserId) && i != i2)) {
            this.mNotificationManager.cancelAsUser("TAG_SYSTEM_AVATER_NOTIFICATION", 10010, UserHandle.of(i2));
            this.mMultiSystemNotifications = 0;
            this.mMainSystemNotifications = 0;
            this.mSendNotificationUserId = -10000;
        }
    }

    public void setCurrentUserId(int i) {
        this.mCurrentUserId = i;
    }
}
