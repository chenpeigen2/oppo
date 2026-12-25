package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashlightQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ FlashlightQuickAffordanceConfig f$0;
    public /* synthetic */ FlashlightQuickAffordanceConfig$lockScreenState$1$flashlightCallback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FlashlightQuickAffordanceConfig flashlightQuickAffordanceConfig = this.f$0;
        ((FlashlightControllerImpl) flashlightQuickAffordanceConfig.flashlightController).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
