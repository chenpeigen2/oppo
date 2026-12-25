package com.android.systemui.process;

import android.app.ActivityManager;
import android.os.Process;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ProcessWrapper {
    public final ActivityManager mActivityManager;

    public ProcessWrapper(ActivityManager activityManager) {
        this.mActivityManager = activityManager;
    }

    public static boolean isSystemUser() {
        return Process.myUserHandle().isSystem();
    }
}
