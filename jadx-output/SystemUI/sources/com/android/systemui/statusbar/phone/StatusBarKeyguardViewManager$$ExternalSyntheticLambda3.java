package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarKeyguardViewManager$$ExternalSyntheticLambda3 implements ScrimBlurStateUtilEx.ScrimBlurAnimListener {
    public /* synthetic */ StatusBarKeyguardViewManager f$0;
    public /* synthetic */ boolean f$1;

    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx.ScrimBlurAnimListener
    public final void onAnimEnd() {
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.f$0;
        boolean z = this.f$1;
        statusBarKeyguardViewManager.updateStates();
        if (z) {
            statusBarKeyguardViewManager.mStatusBarStateController.setLeaveOpenOnKeyguardHide(false);
        }
    }
}
