package com.android.systemui.flashback;

import android.app.ActivityTaskManager;
import android.content.ComponentName;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.flashback.FlashBackModule;
import com.oplus.splitscreen.SplitToggleHelper;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FlashBackHelper$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ FlashBackHelper f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ActivityTaskManager.RootTaskInfo rootTaskInfo;
        String string;
        ComponentName componentName;
        FlashBackHelper flashBackHelper = this.f$0;
        if (flashBackHelper.mInSplitScreenMode) {
            HashMap splitAppName = SplitToggleHelper.getInstance().getSplitAppName();
            flashBackHelper.hashMap = splitAppName;
            if (splitAppName != null) {
                String string2 = splitAppName.get("primaryAppName") != null ? flashBackHelper.hashMap.get("primaryAppName").toString() : null;
                string = flashBackHelper.hashMap.get("secondaryAppName") != null ? flashBackHelper.hashMap.get("secondaryAppName").toString() : null;
                packageName = string2;
            } else {
                string = null;
            }
            Log.d("FlashBackHelper", "split screen for flashback : primaryAppName = " + packageName + "secondaryAppName = " + string);
        } else {
            try {
                rootTaskInfo = ActivityTaskManager.getService().getRootTaskInfo(1, 0);
            } catch (RemoteException e) {
                Log.i("FlashBackHelper", "remote exception -> " + e);
                rootTaskInfo = null;
            }
            if (rootTaskInfo == null || (componentName = rootTaskInfo.topActivity) == null) {
                string = null;
            } else {
                packageName = componentName.getPackageName();
                string = null;
            }
        }
        FlashBackModule.INSTANCE.onTaskStackChanged(packageName, string);
    }
}
