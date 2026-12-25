package com.android.keyguard;

import com.android.keyguard.KeyguardUpdateMonitor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$2$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ boolean f$3;

    public /* synthetic */ KeyguardUpdateMonitor$2$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((KeyguardUpdateMonitor.AnonymousClass2) this.f$0).lambda$onChanged$0(this.f$1, this.f$2, this.f$3);
                break;
            default:
                KeyguardUpdateMonitor.SafeFingerprintDetectCallback safeFingerprintDetectCallback = (KeyguardUpdateMonitor.SafeFingerprintDetectCallback) this.f$0;
                safeFingerprintDetectCallback.mDelegate.onFingerprintDetected(this.f$1, this.f$2, this.f$3);
                break;
        }
    }
}
