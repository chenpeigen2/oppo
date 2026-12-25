package com.android.keyguard;

import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityViewFlipperController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$$ExternalSyntheticLambda7 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ KeyguardSecurityContainerController$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                KeyguardSecurityContainerController keyguardSecurityContainerController = (KeyguardSecurityContainerController) obj;
                keyguardSecurityContainerController.mExt.setHasDismissAction(keyguardSecurityContainerController.mDismissAction != null, keyguardInputViewController);
                keyguardInputViewController.startAppearAnimation();
                break;
            case 1:
                ((KeyguardSecurityContainerController.AnonymousClass1) obj).this$0.onResume(2);
                break;
            default:
                ((KeyguardSecurityContainer) ((KeyguardSecurityContainerController.AnonymousClass5) obj).this$0.mView).mViewMode.onDensityOrFontScaleChanged();
                break;
        }
    }
}
