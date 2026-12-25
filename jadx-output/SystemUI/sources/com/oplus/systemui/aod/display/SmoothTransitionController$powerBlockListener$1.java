package com.oplus.systemui.aod.display;

import android.util.Log;
import com.oplus.keyguard.OplusPowerBlockController;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmoothTransitionController$powerBlockListener$1 implements OplusPowerBlockController.PowerBlockListener {
    public /* synthetic */ SmoothTransitionController this$0;

    @Override // com.oplus.keyguard.OplusPowerBlockController.PowerBlockListener
    public final void onPowerBlockCallback(boolean z, String str) {
        SmoothTransitionController smoothTransitionController = this.this$0;
        if (smoothTransitionController.powerBlockRunnable != null) {
            if (AodThreadUtil.sWorkHandler.hasCallbacks(smoothTransitionController.powerBlockRunnable)) {
                AodThreadUtil.removeCallbacksInWorkThread(smoothTransitionController.powerBlockRunnable);
            }
        }
        SmoothTransitionController.RunnableC20101 runnableC20101 = new SmoothTransitionController.RunnableC20101(2);
        runnableC20101.$finalAnim = z;
        runnableC20101.$finalUIState = str;
        runnableC20101.this$0 = smoothTransitionController;
        VarHandle.storeStoreFence();
        smoothTransitionController.powerBlockRunnable = runnableC20101;
        if (z || !Intrinsics.areEqual(str, "BiometricAcquired")) {
            Runnable runnable = smoothTransitionController.powerBlockRunnable;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "SmoothTransitionController-->onPowerBlockCallback delay unblock");
        }
        AodThreadUtil.sWorkHandler.postDelayed(smoothTransitionController.powerBlockRunnable, 50L);
    }
}
