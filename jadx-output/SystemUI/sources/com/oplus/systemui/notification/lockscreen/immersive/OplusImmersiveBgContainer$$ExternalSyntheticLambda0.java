package com.oplus.systemui.notification.lockscreen.immersive;

import com.oplus.systemui.notification.lockscreen.immersive.OplusImmersiveBgContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusImmersiveBgContainer$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusImmersiveBgContainer f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusImmersiveBgContainer oplusImmersiveBgContainer = this.f$0;
        OplusImmersiveBgContainer.Companion companion = OplusImmersiveBgContainer.Companion;
        oplusImmersiveBgContainer.requestLayout();
        return Unit.INSTANCE;
    }
}
