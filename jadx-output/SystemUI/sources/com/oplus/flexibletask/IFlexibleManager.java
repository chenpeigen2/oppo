package com.oplus.flexibletask;

import android.app.ActivityManager;
import android.content.res.Configuration;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IFlexibleManager {
    void notifySystemEvent(ActivityManager.RunningTaskInfo runningTaskInfo, int i);

    void onDisplayConfigurationChanged(int i, Configuration configuration);

    void onFlexibleTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl);

    void onFlexibleTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl);

    void onFlexibleTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onUserSwitchComplete(int i);
}
