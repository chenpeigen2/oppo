package com.oplus.keyguard.security.view;

import com.oplus.keyguard.security.anim.OplusKsState;
import com.oplus.keyguard.security.anim.OplusKsSwitcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusKeyguardInputViewController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusKeyguardInputViewController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusKsSwitcher switcher = this.f$0.getSwitcher();
        if (switcher != null) {
            switcher.enterState(OplusKsState.STATE_NORMAL, true);
        }
        return Unit.INSTANCE;
    }
}
