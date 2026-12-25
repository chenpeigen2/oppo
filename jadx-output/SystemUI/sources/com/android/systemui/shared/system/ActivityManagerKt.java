package com.android.systemui.shared.system;

import android.app.ActivityManager;
import android.content.ComponentName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ActivityManagerKt {
    public static final ActivityManagerKt INSTANCE = new ActivityManagerKt();

    public final boolean isInForeground(ActivityManager activityManager, String str) throws SecurityException {
        List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
        if (!runningTasks.isEmpty()) {
            ComponentName componentName = runningTasks.get(0).topActivity;
            if (Intrinsics.areEqual(str, componentName != null ? componentName.getPackageName() : null)) {
                return true;
            }
        }
        return false;
    }
}
