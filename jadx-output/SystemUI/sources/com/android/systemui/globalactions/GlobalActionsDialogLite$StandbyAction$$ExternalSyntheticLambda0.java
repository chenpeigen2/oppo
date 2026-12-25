package com.android.systemui.globalactions;

import android.os.SystemClock;
import android.util.Log;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.systemui.globalactions.shared.model.GlobalActionsEvent;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlobalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GlobalActionsDialogLite.StandbyAction f$0;

    public /* synthetic */ GlobalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        GlobalActionsDialogLite.StandbyAction standbyAction = this.f$0;
        switch (i) {
            case 0:
                GlobalActionsDialogLite globalActionsDialogLite = standbyAction.this$0;
                globalActionsDialogLite.mUiEventLogger.log(GlobalActionsEvent.GA_STANDBY_PRESS);
                Executor executor = globalActionsDialogLite.mBackgroundExecutor;
                GlobalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0 globalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0 = new GlobalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0(1);
                globalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0.f$0 = standbyAction;
                VarHandle.storeStoreFence();
                executor.execute(globalActionsDialogLite$StandbyAction$$ExternalSyntheticLambda0);
                break;
            default:
                Log.d("GlobalActionsDialogLite", "going to sleep due to power button press");
                standbyAction.this$0.mPowerManager.goToSleep(SystemClock.uptimeMillis(), 4, 0);
                break;
        }
    }
}
