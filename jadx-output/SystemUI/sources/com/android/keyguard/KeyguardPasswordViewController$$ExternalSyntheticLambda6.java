package com.android.keyguard;

import android.view.KeyEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardPasswordViewController$$ExternalSyntheticLambda6 implements View.OnKeyListener {
    public /* synthetic */ KeyguardPasswordViewController f$0;

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        KeyguardPasswordViewController keyguardPasswordViewController = this.f$0;
        if (keyEvent == null || !KeyEvent.isConfirmKey(i) || i == 62 || keyEvent.getAction() != 1) {
            return false;
        }
        keyguardPasswordViewController.verifyPasswordAndUnlock();
        return true;
    }
}
