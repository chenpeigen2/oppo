package com.android.keyguard;

import android.util.Log;
import com.android.keyguard.KeyguardSecurityViewFlipperController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$$ExternalSyntheticLambda13 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Runnable f$0;

    public /* synthetic */ KeyguardSecurityContainerController$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
        int i = this.$r8$classId;
        Runnable runnable = this.f$0;
        switch (i) {
            case 0:
                boolean zStartDisappearAnimation = keyguardInputViewController.startDisappearAnimation(runnable);
                Log.i("KeyguardSecurityView", "startDisappearAnimation didRunAnimation:" + zStartDisappearAnimation + ",onFinishRunnable:" + runnable);
                if (!zStartDisappearAnimation && runnable != null) {
                    Log.i("KeyguardSecurityView", "View did not invoke onFinishRunnable directly");
                    runnable.run();
                    break;
                }
                break;
            default:
                keyguardInputViewController.startBouncerRetractAnimation(runnable);
                break;
        }
    }
}
