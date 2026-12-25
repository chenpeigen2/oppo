package com.android.keyguard;

import android.view.KeyEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardPinBasedInputViewController$$ExternalSyntheticLambda6 implements View.OnKeyListener {
    public /* synthetic */ KeyguardPinBasedInputViewController f$0;

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        KeyguardPinBasedInputViewController keyguardPinBasedInputViewController = this.f$0;
        if (keyEvent.getAction() == 0) {
            return ((KeyguardPinBasedInputView) keyguardPinBasedInputViewController.mView).onKeyDown(i, keyEvent);
        }
        if (keyEvent.getAction() == 1) {
            return ((KeyguardPinBasedInputView) keyguardPinBasedInputViewController.mView).onKeyUp(i, keyEvent);
        }
        return false;
    }
}
