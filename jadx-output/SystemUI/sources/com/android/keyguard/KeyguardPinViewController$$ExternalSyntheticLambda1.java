package com.android.keyguard;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardPinViewController$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public /* synthetic */ KeyguardPinViewController f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        KeyguardPinViewController keyguardPinViewController = this.f$0;
        keyguardPinViewController.getKeyguardSecurityCallback().reset();
        keyguardPinViewController.getKeyguardSecurityCallback().onCancelClicked();
    }
}
