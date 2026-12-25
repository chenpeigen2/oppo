package com.oplus.systemui.biometrics.face;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.biometrics.face.KeyguardFaceUnlockHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class KeyguardFaceUnlockHelper$2$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardFaceUnlockHelper.AnonymousClass2 f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardFaceUnlockHelper.AnonymousClass2 anonymousClass2 = this.f$0;
        int i = this.f$1;
        KeyguardFaceUnlockHelper keyguardFaceUnlockHelper = anonymousClass2.this$0;
        int i2 = keyguardFaceUnlockHelper.mLastFoldState;
        KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardFaceUnlockHelper.mUpdateMonitor;
        if (i2 != i) {
            if (!((KeyguardStateControllerImpl) keyguardFaceUnlockHelper.mKeyguardStateController).mShowing) {
                keyguardFaceUnlockHelper.mLastFoldState = i;
                return;
            }
            if (i2 == 0 && i == 3) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardFaceUnlockHelper", "startListeningForFaceUnlock when opening");
                }
                keyguardUpdateMonitor.cancelFaceAuth();
                keyguardUpdateMonitor.requestFaceAuth("Face auth start because foldable mode changed");
            } else if (i2 == 3 && i == 0) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardFaceUnlockHelper", "stopListeningForFaceUnlock when closing");
                }
                keyguardUpdateMonitor.cancelFaceAuth();
            }
            keyguardFaceUnlockHelper.mLastFoldState = i;
        }
    }
}
