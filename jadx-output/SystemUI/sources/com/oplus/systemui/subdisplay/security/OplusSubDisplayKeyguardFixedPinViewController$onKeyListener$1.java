package com.oplus.systemui.subdisplay.security;

import android.view.KeyEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayKeyguardFixedPinViewController$onKeyListener$1 implements View.OnKeyListener {
    public /* synthetic */ OplusSubDisplayKeyguardFixedPinViewController this$0;

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getAction() != 0) {
            return false;
        }
        return this.this$0.onKeyDown(i, keyEvent);
    }
}
