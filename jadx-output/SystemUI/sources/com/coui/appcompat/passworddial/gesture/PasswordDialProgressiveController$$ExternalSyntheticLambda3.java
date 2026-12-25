package com.coui.appcompat.passworddial.gesture;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PasswordDialProgressiveController$$ExternalSyntheticLambda3 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ PasswordDialProgressiveController f$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        PasswordDialProgressiveController passwordDialProgressiveController = this.f$0;
        int i = PasswordDialProgressiveController.$r8$clinit;
        passwordDialProgressiveController.refreshDebugOverlay();
    }
}
