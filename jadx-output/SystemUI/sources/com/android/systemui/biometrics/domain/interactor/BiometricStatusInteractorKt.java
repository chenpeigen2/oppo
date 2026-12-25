package com.android.systemui.biometrics.domain.interactor;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.content.ComponentName;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BiometricStatusInteractorKt {
    public static final String topClass(ActivityTaskManager activityTaskManager) {
        ComponentName componentName;
        String className;
        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) CollectionsKt___CollectionsKt.firstOrNull(activityTaskManager.getTasks(1));
        return (runningTaskInfo == null || (componentName = runningTaskInfo.topActivity) == null || (className = componentName.getClassName()) == null) ? "" : className;
    }
}
