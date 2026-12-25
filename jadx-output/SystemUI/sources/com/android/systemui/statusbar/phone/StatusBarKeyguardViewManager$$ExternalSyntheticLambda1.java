package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarKeyguardViewManager$$ExternalSyntheticLambda1 implements ScrimBlurStateUtilEx.ScrimBlurAnimListener {
    public /* synthetic */ StatusBarKeyguardViewManager f$0;

    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx.ScrimBlurAnimListener
    public final void onAnimEnd() {
        this.f$0.updateStates();
    }
}
