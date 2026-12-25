package com.android.systemui.unfold.system;

import android.app.ActivityManager;
import android.os.Trace;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.unfold.util.CurrentActivityTypeProvider;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ActivityManagerActivityTypeProvider implements CurrentActivityTypeProvider {
    private volatile Boolean _isHomeActivity;
    private final ActivityManager activityManager;
    private final ActivityManagerActivityTypeProvider$taskStackChangeListener$1 taskStackChangeListener;

    public ActivityManagerActivityTypeProvider(ActivityManager activityManager) {
        this.activityManager = activityManager;
        ActivityManagerActivityTypeProvider$taskStackChangeListener$1 activityManagerActivityTypeProvider$taskStackChangeListener$1 = new ActivityManagerActivityTypeProvider$taskStackChangeListener$1();
        activityManagerActivityTypeProvider$taskStackChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.taskStackChangeListener = activityManagerActivityTypeProvider$taskStackChangeListener$1;
    }

    public final void init() {
        Boolean boolValueOf;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ActivityManager activityManager = this.activityManager;
        try {
            Trace.beginSection("isOnHomeActivity");
            boolean z = true;
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
            if (runningTasks == null || (runningTaskInfo = (ActivityManager.RunningTaskInfo) CollectionsKt___CollectionsKt.firstOrNull((List) runningTasks)) == null) {
                boolValueOf = null;
            } else {
                if (runningTaskInfo.topActivityType != 2) {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            Trace.endSection();
            this._isHomeActivity = boolValueOf;
            TaskStackChangeListeners.getInstance().registerTaskStackListener(this.taskStackChangeListener);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // com.android.systemui.unfold.util.CurrentActivityTypeProvider
    public Boolean isHomeActivity() {
        return this._isHomeActivity;
    }
}
