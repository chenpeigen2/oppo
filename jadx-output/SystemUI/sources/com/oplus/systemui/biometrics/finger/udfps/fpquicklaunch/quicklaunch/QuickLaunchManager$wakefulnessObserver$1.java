package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch;

import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QuickLaunchManager$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ QuickLaunchManager this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        QuickLaunchManager quickLaunchManager = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onFinishedWakingUp isKeyguardShowing=", ", getUserHasTrust=", "QuickLaunchManager-->", ((KeyguardStateControllerImpl) quickLaunchManager.getKeyguardStateController()).mShowing, quickLaunchManager.getUpdateMonitor().getUserHasTrust(KeyguardUpdateMonitor.getCurrentUser())));
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        QuickLaunchManager quickLaunchManager = this.this$0;
        QuickLaunchManager$$ExternalSyntheticLambda0 quickLaunchManager$$ExternalSyntheticLambda0 = new QuickLaunchManager$$ExternalSyntheticLambda0(9);
        quickLaunchManager$$ExternalSyntheticLambda0.f$0 = quickLaunchManager;
        VarHandle.storeStoreFence();
        quickLaunchManager.runOnUIThread(quickLaunchManager$$ExternalSyntheticLambda0);
    }
}
