package com.android.keyguard;

import com.android.keyguard.KeyguardUpdateMonitor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$SafeFingerprintAuthCallback$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardUpdateMonitor.SafeFingerprintAuthCallback f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ CharSequence f$2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                KeyguardUpdateMonitor.SafeFingerprintAuthCallback safeFingerprintAuthCallback = this.f$0;
                safeFingerprintAuthCallback.mDelegate.onAuthenticationHelp(this.f$1, this.f$2);
                break;
            default:
                KeyguardUpdateMonitor.SafeFingerprintAuthCallback safeFingerprintAuthCallback2 = this.f$0;
                safeFingerprintAuthCallback2.mDelegate.onAuthenticationError(this.f$1, this.f$2);
                break;
        }
    }
}
