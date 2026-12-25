package com.android.systemui.biometrics;

import android.view.KeyEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AuthContainerView$$ExternalSyntheticLambda4 implements View.OnKeyListener {
    public /* synthetic */ AuthContainerView f$0;

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        AuthContainerView authContainerView = this.f$0;
        if (i != 4) {
            return false;
        }
        if (keyEvent.getAction() == 1) {
            authContainerView.onBackInvoked();
        }
        return true;
    }
}
