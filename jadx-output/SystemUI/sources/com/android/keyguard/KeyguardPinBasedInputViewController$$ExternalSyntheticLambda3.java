package com.android.keyguard;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardPinBasedInputViewController$$ExternalSyntheticLambda3 implements View.OnLongClickListener {
    public /* synthetic */ KeyguardPinBasedInputViewController f$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        KeyguardPinBasedInputViewController keyguardPinBasedInputViewController = this.f$0;
        if (keyguardPinBasedInputViewController.mPasswordEntry.isEnabled()) {
            ((KeyguardPinBasedInputView) keyguardPinBasedInputViewController.mView).resetPasswordText(true, true);
        }
        keyguardPinBasedInputViewController.mBouncerHapticPlayer.playDeleteKeyLongPressedFeedback();
        return true;
    }
}
