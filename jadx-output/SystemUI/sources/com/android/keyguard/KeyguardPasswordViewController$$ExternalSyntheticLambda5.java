package com.android.keyguard;

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardPasswordViewController$$ExternalSyntheticLambda5 implements TextView.OnEditorActionListener {
    public /* synthetic */ KeyguardPasswordViewController f$0;

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        KeyguardPasswordViewController keyguardPasswordViewController = this.f$0;
        if (keyEvent != null) {
            return false;
        }
        if (i != 0 && i != 6 && i != 5) {
            return false;
        }
        keyguardPasswordViewController.verifyPasswordAndUnlock();
        return true;
    }
}
