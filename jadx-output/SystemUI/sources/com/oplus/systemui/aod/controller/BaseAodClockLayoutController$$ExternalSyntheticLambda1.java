package com.oplus.systemui.aod.controller;

import com.oplus.systemui.aod.aodclock.off.BaseRootLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class BaseAodClockLayoutController$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ BaseAodClockLayoutController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BaseAodClockLayoutController baseAodClockLayoutController = this.f$0;
        synchronized (baseAodClockLayoutController) {
            BaseRootLayout rootLayout = baseAodClockLayoutController.getRootLayout();
            if (rootLayout != null) {
                rootLayout.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }
}
