package com.oplus.keyguard.security.view;

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardPasswordViewController$onEditorActionListener$1 implements TextView.OnEditorActionListener {
    public /* synthetic */ OplusKeyguardPasswordViewController this$0;

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (keyEvent != null) {
            return false;
        }
        if (i != 0 && i != 6 && i != 5) {
            return false;
        }
        this.this$0.sendInputTotalTimeWhenCheckCredential(System.currentTimeMillis());
        this.this$0.verifyPasswordAndUnlock();
        return true;
    }
}
