package com.oplus.systemui.monitor;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.os.Handler;
import android.util.Log;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AppLaunchMonitor$listener$1 implements TaskStackChangeListener {
    public /* synthetic */ AppLaunchMonitor this$0;

    @Override // com.android.systemui.shared.system.TaskStackChangeListener
    public final void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        String packageName;
        AppLaunchMonitor appLaunchMonitor = this.this$0;
        ComponentName componentName = runningTaskInfo.topActivity;
        if (componentName == null || (packageName = componentName.getPackageName()) == null || !packageName.equals("com.opluskgd.onetaplocking") || !AppLaunchMonitor.access$doesPackageSignatureMatch(appLaunchMonitor)) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "AppLaunchMonitor-->onTaskMovedToFront");
        }
        Handler handler = appLaunchMonitor.handler;
        AppLaunchMonitor$listener$1$onTaskMovedToFront$2 appLaunchMonitor$listener$1$onTaskMovedToFront$2 = new AppLaunchMonitor$listener$1$onTaskMovedToFront$2();
        appLaunchMonitor$listener$1$onTaskMovedToFront$2.this$0 = appLaunchMonitor;
        VarHandle.storeStoreFence();
        handler.post(appLaunchMonitor$listener$1$onTaskMovedToFront$2);
    }
}
