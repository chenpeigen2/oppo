package com.android.systemui.globalactions;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Handler;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class GlobalActionsDialogLite$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GlobalActionsDialogLite f$0;

    public /* synthetic */ GlobalActionsDialogLite$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ComponentName componentName;
        int i = this.$r8$classId;
        GlobalActionsDialogLite globalActionsDialogLite = this.f$0;
        switch (i) {
            case 0:
                List listQueryBroadcastReceiversAsUser = globalActionsDialogLite.mPackageManager.queryBroadcastReceiversAsUser(GlobalActionsDialogLite.FEEDBACK_INTENT, 786432, globalActionsDialogLite.mUserTracker.getUserId());
                Log.d("GlobalActionsDialogLite", "send feedback receivers: " + listQueryBroadcastReceiversAsUser);
                if (listQueryBroadcastReceiversAsUser.isEmpty()) {
                    componentName = null;
                } else {
                    ActivityInfo activityInfo = ((ResolveInfo) listQueryBroadcastReceiversAsUser.get(0)).activityInfo;
                    componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                }
                if (!Objects.equals(globalActionsDialogLite.mFirstFeedbackReceiver, componentName)) {
                    Handler handler = globalActionsDialogLite.mMainHandler;
                    GlobalActionsDialogLite$$ExternalSyntheticLambda5 globalActionsDialogLite$$ExternalSyntheticLambda5 = new GlobalActionsDialogLite$$ExternalSyntheticLambda5();
                    globalActionsDialogLite$$ExternalSyntheticLambda5.f$0 = globalActionsDialogLite;
                    globalActionsDialogLite$$ExternalSyntheticLambda5.f$1 = componentName;
                    VarHandle.storeStoreFence();
                    handler.post(globalActionsDialogLite$$ExternalSyntheticLambda5);
                    break;
                }
                break;
            case 1:
                Intent intent = GlobalActionsDialogLite.FEEDBACK_INTENT;
                globalActionsDialogLite.createActionItems();
                break;
            case 2:
                int i2 = globalActionsDialogLite.mGlobalActionDialogTimeout;
                if (i2 > 0) {
                    globalActionsDialogLite.mHandler.removeMessages(2);
                    globalActionsDialogLite.mHandler.sendEmptyMessageDelayed(2, i2);
                    break;
                }
                break;
            case 3:
                Intent intent2 = GlobalActionsDialogLite.FEEDBACK_INTENT;
                globalActionsDialogLite.onAirplaneModeChanged();
                break;
            default:
                GlobalActionsDialogLite.m5780$$Nest$mlockProfiles(globalActionsDialogLite);
                break;
        }
    }
}
