package com.android.keyguard;

import com.android.keyguard.KeyguardUpdateMonitor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$17$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((KeyguardUpdateMonitor.AnonymousClass17) obj).this$0.updateFingerprintListeningState(2);
                break;
            default:
                ((KeyguardUpdateMonitor.SafeFingerprintAuthCallback) obj).mDelegate.onAuthenticationFailed();
                break;
        }
    }
}
