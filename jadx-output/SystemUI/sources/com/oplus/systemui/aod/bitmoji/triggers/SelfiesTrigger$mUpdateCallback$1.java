package com.oplus.systemui.aod.bitmoji.triggers;

import android.hardware.biometrics.BiometricSourceType;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout$3$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.bitmoji.triggers.SelfiesTrigger;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SelfiesTrigger$mUpdateCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ SelfiesTrigger this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) {
        SelfiesTrigger selfiesTrigger = this.this$0;
        SelfiesTrigger.Companion companion = SelfiesTrigger.Companion;
        String str = selfiesTrigger.mTag;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            AodClockLayout$3$$ExternalSyntheticOutline0.m("onBiometricRunningStateChanged: running= ", "SystemUi--Aod", Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR), z);
        }
        if (biometricSourceType == BiometricSourceType.FACE) {
            selfiesTrigger.mUsedForBiometricFace = z;
            selfiesTrigger.mCameraOpenFront = false;
            selfiesTrigger.mCameraOpenBack = false;
        }
    }
}
