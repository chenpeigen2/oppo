package com.android.systemui.statusbar;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KeyguardIndicationController$$ExternalSyntheticLambda11 implements View.OnClickListener {
    public /* synthetic */ KeyguardIndicationController f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        KeyguardIndicationController keyguardIndicationController = this.f$0;
        if (keyguardIndicationController.mFalsingManager.isFalseTap(1)) {
            return;
        }
        keyguardIndicationController.mUserLogoutInteractor.logOut();
    }
}
