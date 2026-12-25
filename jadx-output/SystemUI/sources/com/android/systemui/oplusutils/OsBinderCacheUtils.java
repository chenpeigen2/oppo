package com.android.systemui.oplusutils;

import android.app.ActivityManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OsBinderCacheUtils {
    public static final OsBinderCacheUtils INSTANCE = new OsBinderCacheUtils();
    public static int currentUserId = ActivityManager.getCurrentUser();
    public static int studySpaceUserId = -1;

    public static final int getCurrentUserId() {
        return currentUserId;
    }

    public static final int getStudySpaceUserId() {
        return studySpaceUserId;
    }

    public static final void setCurrentUserId(int i) {
        currentUserId = i;
    }

    public static final void setStudySpaceUserId(int i) {
        studySpaceUserId = i;
    }
}
