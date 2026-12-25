package com.oplus.systemui.keyguard.data.quickaffordance;

import com.oplusos.systemui.common.observer.ChildrenModeObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusCameraQuickAffordanceConfig$childrenModeFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusCameraQuickAffordanceConfig$childrenModeFlow$1$callback$1 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ChildrenModeObserver.getInstance().removeListener(this.f$0);
        return Unit.INSTANCE;
    }
}
