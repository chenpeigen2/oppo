package com.android.systemui.keyguard;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.IActivityTaskManager;
import android.app.ProfilerInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class WorkLockActivityController {
    public final Context mContext;
    public final IActivityTaskManager mIatm;
    public final AnonymousClass1 mLockListener;
    public final UserTracker mUserTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.WorkLockActivityController$1, reason: invalid class name */
    public final class AnonymousClass1 implements TaskStackChangeListener {
        public /* synthetic */ WorkLockActivityController this$0;

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskProfileLocked(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
            WorkLockActivityController workLockActivityController = this.this$0;
            ComponentName componentName = runningTaskInfo.baseActivity;
            Intent intentAddFlags = new Intent("android.app.action.CONFIRM_DEVICE_CREDENTIAL_WITH_USER").setComponent(new ComponentName(workLockActivityController.mContext, (Class<?>) WorkLockActivity.class)).putExtra("android.intent.extra.USER_ID", i).putExtra("android.intent.extra.PACKAGE_NAME", componentName != null ? componentName.getPackageName() : "").addFlags(67239936);
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setLaunchTaskId(runningTaskInfo.taskId);
            activityOptionsMakeBasic.setTaskOverlay(true, false);
            Bundle bundle = activityOptionsMakeBasic.toBundle();
            int iStartActivityAsUser = -96;
            try {
                iStartActivityAsUser = workLockActivityController.mIatm.startActivityAsUser(workLockActivityController.mContext.getIApplicationThread(), workLockActivityController.mContext.getBasePackageName(), workLockActivityController.mContext.getAttributionTag(), intentAddFlags, intentAddFlags.resolveTypeIfNeeded(workLockActivityController.mContext.getContentResolver()), (IBinder) null, (String) null, 0, 268435456, (ProfilerInfo) null, bundle, workLockActivityController.mUserTracker.getUserId());
            } catch (RemoteException | Exception unused) {
            }
            if (ActivityManager.isStartResultSuccessful(iStartActivityAsUser)) {
                return;
            }
            Log.w("WorkLockActivityController", "Failed to start work lock activity, will remove task=" + runningTaskInfo.taskId);
            try {
                workLockActivityController.mIatm.removeTask(runningTaskInfo.taskId);
            } catch (RemoteException unused2) {
                ListPopupWindow$$ExternalSyntheticOutline0.m(runningTaskInfo.taskId, "WorkLockActivityController", new StringBuilder("Failed to remove task="));
            }
        }
    }

    @VisibleForTesting
    public WorkLockActivityController(Context context, UserTracker userTracker, TaskStackChangeListeners taskStackChangeListeners, IActivityTaskManager iActivityTaskManager) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLockListener = anonymousClass1;
        this.mContext = context;
        this.mUserTracker = userTracker;
        this.mIatm = iActivityTaskManager;
        taskStackChangeListeners.registerTaskStackListener(anonymousClass1);
    }
}
