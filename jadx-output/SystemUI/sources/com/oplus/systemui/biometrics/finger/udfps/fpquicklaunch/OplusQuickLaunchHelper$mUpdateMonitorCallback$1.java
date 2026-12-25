package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch;

import android.hardware.biometrics.BiometricSourceType;
import android.os.Trace;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager$$ExternalSyntheticLambda0;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.DataStorageHelper;
import com.oplus.systemui.notification.collection.brickmode.BrickModeHelper;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQuickLaunchHelper$mUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusQuickLaunchHelper this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
        OplusQuickLaunchHelper oplusQuickLaunchHelper = this.this$0;
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            Trace.traceBegin(8L, "QuickLaunchManager#notifyFingerprintAuthSuccess");
            QuickLaunchManager companion = QuickLaunchManager.Companion.getInstance(oplusQuickLaunchHelper.context);
            if (companion.isQuickLaunchAppEnable() && !BrickModeHelper.Companion.getInstance().isBrickMode) {
                QuickLaunchManager$$ExternalSyntheticLambda0 quickLaunchManager$$ExternalSyntheticLambda0 = new QuickLaunchManager$$ExternalSyntheticLambda0(1);
                quickLaunchManager$$ExternalSyntheticLambda0.f$0 = companion;
                VarHandle.storeStoreFence();
                companion.runOnUIThread(quickLaunchManager$$ExternalSyntheticLambda0);
            }
            Trace.traceEnd(8L);
        }
        QuickLaunchManager.Companion.getInstance(oplusQuickLaunchHelper.context).getClass();
        QuickLaunchManager.dismissQuickLaunchTips();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeChanged() {
        QuickLaunchStatistic.onTimeChanged(this.this$0.context);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        DataStorageHelper.Companion.getInstance(this.this$0.context).switchUserResetShownToolTips();
    }
}
