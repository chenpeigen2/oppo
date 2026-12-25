package com.android.keyguard;

import android.view.WindowInsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardPasswordView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardPasswordView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        KeyguardPasswordView keyguardPasswordView = this.f$0;
        switch (i) {
            case 0:
                if (keyguardPasswordView.mPasswordEntry.isAttachedToWindow() && !keyguardPasswordView.mPasswordEntry.getRootWindowInsets().isVisible(WindowInsets.Type.ime())) {
                    keyguardPasswordView.mPasswordEntry.requestFocus();
                    keyguardPasswordView.mPasswordEntry.getWindowInsetsController().show(WindowInsets.Type.ime());
                    break;
                }
                break;
            default:
                if (keyguardPasswordView.mPasswordEntry.isAttachedToWindow()) {
                    keyguardPasswordView.mPasswordEntry.clearFocus();
                    keyguardPasswordView.mPasswordEntry.getWindowInsetsController().hide(WindowInsets.Type.ime());
                    break;
                }
                break;
        }
    }
}
