package com.android.systemui.statusbar;

import android.content.pm.UserInfo;
import android.util.SparseArray;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface NotificationLockscreenUserManager {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface NotificationStateChangedListener {
        void onNotificationStateChanged();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface UserChangedListener {
        default void onCurrentProfilesChanged(SparseArray sparseArray) {
        }

        default void onUserChanged(int i) {
        }

        default void onUserRemoved(int i) {
        }
    }

    SparseArray<UserInfo> getCurrentProfiles();

    int getCurrentUserId();

    void setUpWithPresenter(NotificationPresenter notificationPresenter);
}
