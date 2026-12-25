package com.android.keyguard;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardPasswordViewController$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardPasswordViewController f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        KeyguardPasswordViewController keyguardPasswordViewController = this.f$0;
        switch (i) {
            case 0:
                keyguardPasswordViewController.mKeyguardSecurityCallback.userActivity();
                keyguardPasswordViewController.mInputMethodManager.showInputMethodPickerFromSystem(false, 0, ((KeyguardPasswordView) keyguardPasswordViewController.mView).getContext().getDisplayId());
                break;
            default:
                KeyguardSecurityCallback keyguardSecurityCallback = keyguardPasswordViewController.mKeyguardSecurityCallback;
                keyguardSecurityCallback.reset();
                keyguardSecurityCallback.onCancelClicked();
                break;
        }
    }
}
