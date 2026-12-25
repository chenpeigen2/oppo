package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.statusbar.policy.FlashlightController;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusFlashlightQuickAffordanceConfig$lockScreenState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusFlashlightQuickAffordanceConfig f$0;
    public /* synthetic */ OplusFlashlightQuickAffordanceConfig$lockScreenState$1$flashlightCallback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusFlashlightQuickAffordanceConfig oplusFlashlightQuickAffordanceConfig = this.f$0;
        ((FlashlightControllerImpl) ((FlashlightController) oplusFlashlightQuickAffordanceConfig.flashlightController.get())).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
