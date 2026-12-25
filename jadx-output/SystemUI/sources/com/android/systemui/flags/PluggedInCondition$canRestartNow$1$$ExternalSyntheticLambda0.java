package com.android.systemui.flags;

import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PluggedInCondition$canRestartNow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PluggedInCondition f$0;
    public /* synthetic */ PluggedInCondition$canRestartNow$1$batteryCallback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PluggedInCondition pluggedInCondition = this.f$0;
        ((BatteryControllerImpl) ((BatteryController) pluggedInCondition.batteryControllerLazy.get())).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
