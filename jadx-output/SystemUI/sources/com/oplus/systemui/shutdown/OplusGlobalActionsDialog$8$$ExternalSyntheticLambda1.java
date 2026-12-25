package com.oplus.systemui.shutdown;

import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import com.oplus.systemui.shutdown.OplusGlobalActionsDialog;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusGlobalActionsDialog$8$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusGlobalActionsDialog.AnonymousClass3 f$0;

    public /* synthetic */ OplusGlobalActionsDialog$8$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        int i2 = 0;
        OplusGlobalActionsDialog.AnonymousClass3 anonymousClass3 = this.f$0;
        switch (i) {
            case 0:
                OplusGlobalActionsDialog oplusGlobalActionsDialog = anonymousClass3.this$0;
                OplusGlobalActionsDialog.ActionsDialog actionsDialog = oplusGlobalActionsDialog.mDialog;
                if (actionsDialog != null && actionsDialog.isShowing()) {
                    oplusGlobalActionsDialog.mDialog.mShutDownOrRestart = false;
                    oplusGlobalActionsDialog.mShutdownViewControl.animateBack(1.0f);
                    break;
                } else if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_GLOBALACTIONS, "GlobalActionsDialog", "recoverAction skip, dialog already dismissed");
                    break;
                }
                break;
            default:
                anonymousClass3.getClass();
                OplusGlobalActionsDialog oplusGlobalActionsDialog2 = anonymousClass3.this$0;
                new ArrayList(oplusGlobalActionsDialog2.getActionExecutedListener()).forEach(new OplusGlobalActionsDialog$8$$ExternalSyntheticLambda2(i2));
                FeatureOption.INSTANCE.getClass();
                if (FeatureOption.isVersionSellMode()) {
                    Context context = oplusGlobalActionsDialog2.mContext;
                    OplusGlobalActionsDialog.AnonymousClass14 anonymousClass14 = new OplusGlobalActionsDialog.AnonymousClass14();
                    boolean z = (context.registerReceiver(anonymousClass14, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 2).getIntExtra("plugged", 0) & 15) != 0;
                    context.unregisterReceiver(anonymousClass14);
                    if (z) {
                        Log.w("GlobalActionsDialog", "OnShutdownListener  reboot in sVersionSellMode && isCharging ");
                        oplusGlobalActionsDialog2.mWindowManagerFuncs.reboot(false);
                        break;
                    }
                }
                oplusGlobalActionsDialog2.mWindowManagerFuncs.shutdown();
                break;
        }
    }
}
