package com.oplus.keyguard.security.view;

import android.view.KeyEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardPasswordViewController$onKeyListener$1 implements View.OnKeyListener {
    public /* synthetic */ OplusKeyguardPasswordViewController this$0;

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent == null || !KeyEvent.isConfirmKey(i) || i == 62 || keyEvent.getAction() != 1) {
            return false;
        }
        this.this$0.sendInputTotalTimeWhenCheckCredential(System.currentTimeMillis());
        this.this$0.verifyPasswordAndUnlock();
        return true;
    }
}
