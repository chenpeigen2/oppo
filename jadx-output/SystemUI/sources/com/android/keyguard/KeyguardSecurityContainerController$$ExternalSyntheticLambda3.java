package com.android.keyguard;

import android.content.res.ColorStateList;
import com.android.keyguard.KeyguardSecurityViewFlipperController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$$ExternalSyntheticLambda3 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
    public /* synthetic */ CharSequence f$0;
    public /* synthetic */ ColorStateList f$1;
    public /* synthetic */ boolean f$2;

    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
        keyguardInputViewController.showMessage(this.f$0, this.f$1, this.f$2);
    }
}
