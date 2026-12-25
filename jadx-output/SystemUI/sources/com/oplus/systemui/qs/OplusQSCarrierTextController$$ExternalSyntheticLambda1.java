package com.oplus.systemui.qs;

import com.android.keyguard.KeyguardUpdateMonitor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusQSCarrierTextController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSCarrierTextController f$0;

    public /* synthetic */ OplusQSCarrierTextController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        OplusQSCarrierTextController oplusQSCarrierTextController = this.f$0;
        switch (i) {
            case 0:
                KeyguardUpdateMonitor keyguardUpdateMonitor = oplusQSCarrierTextController.mKeyguardUpdateMonitor;
                if (keyguardUpdateMonitor != null) {
                    keyguardUpdateMonitor.registerCallback(oplusQSCarrierTextController.mCallback);
                    break;
                }
                break;
            default:
                KeyguardUpdateMonitor keyguardUpdateMonitor2 = oplusQSCarrierTextController.mKeyguardUpdateMonitor;
                if (keyguardUpdateMonitor2 != null) {
                    keyguardUpdateMonitor2.removeCallback(oplusQSCarrierTextController.mCallback);
                    break;
                }
                break;
        }
    }
}
