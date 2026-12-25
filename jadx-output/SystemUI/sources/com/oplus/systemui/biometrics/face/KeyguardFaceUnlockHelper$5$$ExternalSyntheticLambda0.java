package com.oplus.systemui.biometrics.face;

import com.android.systemui.keyguard.KeyguardViewMediator;
import com.oplus.systemui.biometrics.face.KeyguardFaceUnlockHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyguardFaceUnlockHelper$5$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardFaceUnlockHelper.AnonymousClass5 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardFaceUnlockHelper.AnonymousClass5 anonymousClass5 = this.f$0;
        KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) anonymousClass5.this$0.mKeyguardViewMediatorLazy.get();
        if (keyguardViewMediator == null || !keyguardViewMediator.mDeviceInteractive) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardFaceUnlockHelper", "onStartedGoingToSleep cancelFaceAuth");
            }
            anonymousClass5.this$0.mUpdateMonitor.cancelFaceAuth();
        } else if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("KeyguardFaceUnlockHelper", "onStartedGoingToSleep device is interactive, not cancelFaceAuth");
        }
    }
}
