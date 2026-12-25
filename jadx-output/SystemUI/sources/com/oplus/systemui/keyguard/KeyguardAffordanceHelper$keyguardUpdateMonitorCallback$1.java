package com.oplus.systemui.keyguard;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardAffordanceHelper$keyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSuperPowerSaveChanged(boolean z) {
        if (z) {
            KeyguardAffordanceHelper keyguardAffordanceHelper = this.this$0;
            KgdLogUtil.i(KeyguardAffordanceHelper.TAG, "forceReleaseQuickAffordanceSurfaceOnSuperPowerSave");
            keyguardAffordanceHelper.cancelSurfaceFadeOut();
            keyguardAffordanceHelper.isLaunchingQuickAffordanceApp = false;
            keyguardAffordanceHelper.pendingReleaseQuickAffordanceSurfaceOnAnimEnd = false;
            keyguardAffordanceHelper.isSeamlessAnim = false;
            keyguardAffordanceHelper.isStartWithWindow = false;
            keyguardAffordanceHelper.isTouching = false;
            keyguardAffordanceHelper.motionCancelled = true;
            keyguardAffordanceHelper.forceFinishQuickAffordanceSession();
            keyguardAffordanceHelper.releaseQuickAffordanceSurface(true);
            keyguardAffordanceHelper.forceResetAffordanceButtonTranslation$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic();
        }
    }
}
