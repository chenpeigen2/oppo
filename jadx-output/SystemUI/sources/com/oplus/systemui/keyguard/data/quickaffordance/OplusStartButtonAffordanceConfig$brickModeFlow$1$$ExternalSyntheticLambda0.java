package com.oplus.systemui.keyguard.data.quickaffordance;

import com.oplus.systemui.scene.OplusSceneModeObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusStartButtonAffordanceConfig$brickModeFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusStartButtonAffordanceConfig f$0;
    public /* synthetic */ OplusStartButtonAffordanceConfig$brickModeFlow$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusStartButtonAffordanceConfig oplusStartButtonAffordanceConfig = this.f$0;
        OplusSceneModeObserver.Companion.getInstance(oplusStartButtonAffordanceConfig.getContext()).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
