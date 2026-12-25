package com.android.keyguard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$$ExternalSyntheticLambda12 implements Runnable {
    public /* synthetic */ KeyguardUpdateMonitor f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.f$0;
        boolean z = this.f$1;
        int i = this.f$2;
        keyguardUpdateMonitor.mLogger.logReportSuccessfulBiometricUnlock(i, z);
        keyguardUpdateMonitor.mLockPatternUtils.reportSuccessfulBiometricUnlock(z, i);
    }
}
