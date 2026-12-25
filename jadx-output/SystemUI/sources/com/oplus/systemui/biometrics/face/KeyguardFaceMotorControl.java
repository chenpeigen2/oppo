package com.oplus.systemui.biometrics.face;

import android.os.Handler;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardFaceMotorControl {
    public Handler mHandler;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public AnonymousClass2 mMotorStateReceiver;
    public AnonymousClass1 mRecheckTask;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.face.KeyguardFaceMotorControl$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ KeyguardFaceMotorControl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.this$0.mKeyguardUpdateMonitor.isKeyguardVisible$1() && LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardFaceUnlockMotorControl", "re-check, needs to down motor");
            }
        }
    }
}
