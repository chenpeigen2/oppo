package com.oplus.systemui.keyguard.domain.interactor;

import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusKeyguardQuickAffordanceInteractor$language$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusKeyguardQuickAffordanceInteractor f$0;
    public /* synthetic */ OplusKeyguardQuickAffordanceInteractor$language$1$configurationListener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusKeyguardQuickAffordanceInteractor oplusKeyguardQuickAffordanceInteractor = this.f$0;
        ((ConfigurationController) oplusKeyguardQuickAffordanceInteractor.configurationController.get()).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
