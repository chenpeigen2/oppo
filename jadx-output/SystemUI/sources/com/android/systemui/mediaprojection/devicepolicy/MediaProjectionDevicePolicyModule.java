package com.android.systemui.mediaprojection.devicepolicy;

import android.content.pm.UserInfo;
import android.os.UserHandle;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaProjectionDevicePolicyModule {
    public final UserHandle personalUserHandle(ActivityManagerWrapper activityManagerWrapper) {
        return UserHandle.of(activityManagerWrapper.getCurrentUserId());
    }

    public final UserHandle workProfileUserHandle(UserTracker userTracker) {
        Object next;
        Iterator<T> it = userTracker.getUserProfiles().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((UserInfo) next).isManagedProfile()) {
                break;
            }
        }
        UserInfo userInfo = (UserInfo) next;
        if (userInfo != null) {
            return userInfo.getUserHandle();
        }
        return null;
    }
}
