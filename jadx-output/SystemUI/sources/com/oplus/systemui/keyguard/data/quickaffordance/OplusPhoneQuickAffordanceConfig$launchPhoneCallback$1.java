package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.plugins.ActivityStarter;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPhoneQuickAffordanceConfig$launchPhoneCallback$1 implements ActivityStarter.Callback {
    public /* synthetic */ OplusPhoneQuickAffordanceConfig this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.Callback
    public final void onActivityStarted(int i) {
        KgdLogUtil.i(OplusPhoneQuickAffordanceConfig.TAG, "readyForKeyguardDone");
        ((KeyguardViewMediator.AnonymousClass5) ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).getViewMediatorCallback()).readyForKeyguardDone();
    }
}
