package com.android.keyguard;

import com.android.keyguard.KeyguardSecurityViewFlipperController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$$ExternalSyntheticLambda2 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    public /* synthetic */ KeyguardSecurityContainerController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
        int i = this.$r8$classId;
        int i2 = this.f$0;
        switch (i) {
            case 0:
                keyguardInputViewController.showPromptReason(i2);
                break;
            default:
                keyguardInputViewController.onResume(i2);
                break;
        }
    }
}
