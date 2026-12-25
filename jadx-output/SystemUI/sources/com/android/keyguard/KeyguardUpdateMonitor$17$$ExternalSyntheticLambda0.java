package com.android.keyguard;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.DependencyEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$17$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ KeyguardUpdateMonitor$17$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                KeyguardUpdateMonitor.AnonymousClass17 anonymousClass17 = (KeyguardUpdateMonitor.AnonymousClass17) this.f$0;
                int i = this.f$1;
                ExifInterface$$ExternalSyntheticOutline1.m(i, "onAllAuthenticatorsRegistered modality:", "KeyguardUpdateMonitor");
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().checkFeatureAndInit(i);
                anonymousClass17.this$0.updateFingerprintListeningState(2);
                break;
            case 1:
                KeyguardUpdateMonitor.SafeFingerprintAuthCallback safeFingerprintAuthCallback = (KeyguardUpdateMonitor.SafeFingerprintAuthCallback) this.f$0;
                safeFingerprintAuthCallback.mDelegate.onAuthenticationAcquired(this.f$1);
                break;
            default:
                KeyguardUpdateMonitor.SafeFingerprintDetectCallback safeFingerprintDetectCallback = (KeyguardUpdateMonitor.SafeFingerprintDetectCallback) this.f$0;
                safeFingerprintDetectCallback.mDelegate.onDetectionError(this.f$1);
                break;
        }
    }
}
