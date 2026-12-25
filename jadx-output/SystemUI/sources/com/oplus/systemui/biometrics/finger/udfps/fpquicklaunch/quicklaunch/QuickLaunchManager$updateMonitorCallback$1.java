package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch;

import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.ToolTipsController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QuickLaunchManager$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ QuickLaunchManager this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onDreamingStateChanged(boolean z) {
        QuickLaunchManager quickLaunchManager = this.this$0;
        if (z) {
            QuickLaunchManager.dismissQuickLaunchTips();
        } else {
            quickLaunchManager.displayQuickLaunchTips();
        }
        if (LogUtil.getNormalDebug() && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onDreamingStateChanged: ", "QuickLaunchManager-->", "SystemUi--Keyguard", z);
        }
        ToolTipsController.Companion.getInstance().updateVisible(z);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardBouncerStateChanged(boolean z) {
        QuickLaunchManager.dismissQuickLaunchTips();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        QuickLaunchManager quickLaunchManager = this.this$0;
        boolean z2 = ((KeyguardStateControllerImpl) quickLaunchManager.getKeyguardStateController()).mOccluded;
        boolean z3 = z2 != quickLaunchManager.mKeyguardOccluded;
        quickLaunchManager.mKeyguardOccluded = z2;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onKeyguardVisibilityChanged isOccluded:", " ,occludeChanged:", "QuickLaunchManager-->", z2, z3));
        }
        if (z3) {
            if (z2) {
                quickLaunchManager.unregisterInputEvent(true);
            } else {
                quickLaunchManager.registerInputEvent();
            }
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onResolutionChanged() {
        QuickLaunchManager quickLaunchManager = this.this$0;
        QuickLaunchManager$$ExternalSyntheticLambda0 quickLaunchManager$$ExternalSyntheticLambda0 = new QuickLaunchManager$$ExternalSyntheticLambda0(8);
        quickLaunchManager$$ExternalSyntheticLambda0.f$0 = quickLaunchManager;
        VarHandle.storeStoreFence();
        quickLaunchManager.runOnUIThread(quickLaunchManager$$ExternalSyntheticLambda0);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStartedGoingToSleep(int i) {
        QuickLaunchManager quickLaunchManager = this.this$0;
        QuickLaunchManager.AnonymousClass1 anonymousClass1 = new QuickLaunchManager.AnonymousClass1(4);
        anonymousClass1.this$0 = quickLaunchManager;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(anonymousClass1);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        QuickLaunchManager quickLaunchManager = this.this$0;
        QuickLaunchManager$$ExternalSyntheticLambda0 quickLaunchManager$$ExternalSyntheticLambda0 = new QuickLaunchManager$$ExternalSyntheticLambda0(7);
        quickLaunchManager$$ExternalSyntheticLambda0.f$0 = quickLaunchManager;
        VarHandle.storeStoreFence();
        quickLaunchManager.runOnUIThread(quickLaunchManager$$ExternalSyntheticLambda0);
    }
}
