package com.android.keyguard;

import android.view.KeyEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$$ExternalSyntheticLambda14 implements View.OnKeyListener {
    public /* synthetic */ KeyguardSecurityContainerController f$0;

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return this.f$0.interceptMediaKey(keyEvent);
    }
}
