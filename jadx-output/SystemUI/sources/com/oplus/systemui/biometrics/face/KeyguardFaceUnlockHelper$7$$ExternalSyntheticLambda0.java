package com.oplus.systemui.biometrics.face;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplus.systemui.biometrics.face.KeyguardFaceUnlockHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class KeyguardFaceUnlockHelper$7$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardFaceUnlockHelper.AnonymousClass7 f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardFaceUnlockHelper.AnonymousClass7 anonymousClass7 = this.f$0;
        boolean z = this.f$1;
        KeyguardFaceUnlockHelper keyguardFaceUnlockHelper = anonymousClass7.this$0;
        KeyguardFaceUnlockHelper.AnonymousClass7 anonymousClass72 = keyguardFaceUnlockHelper.mSensorListener;
        boolean z2 = keyguardFaceUnlockHelper.mIsRegisterSensor;
        if (z) {
            if (z2) {
                keyguardFaceUnlockHelper.mSensorManager.unregisterListener(anonymousClass72);
                keyguardFaceUnlockHelper.mIsRegisterSensor = false;
            }
            keyguardFaceUnlockHelper.mOplusBiometricAuthController.setScreenOffFaceUnlock(false);
            return;
        }
        if (z2) {
            keyguardFaceUnlockHelper.mSensorManager.unregisterListener(anonymousClass72);
            keyguardFaceUnlockHelper.mIsRegisterSensor = false;
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardFaceUnlockHelper.mUpdateMonitor;
        if (keyguardUpdateMonitor.isFaceAuthOrDetectionRunning()) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardFaceUnlockHelper", "Unable to request screen off face, return");
            }
        } else {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardFaceUnlockHelper", "requestScreenOffFaceUnlock, requestFaceAuth");
            }
            keyguardUpdateMonitor.requestFaceAuth("Face auth triggered due to finger down on UDFPS");
        }
    }
}
