package com.android.systemui.charging;

import com.android.systemui.charging.WiredChargingRippleController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class WiredChargingRippleController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ WiredChargingRippleController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        WiredChargingRippleController wiredChargingRippleController = this.f$0;
        WiredChargingRippleController.ChargingRippleCommand chargingRippleCommand = new WiredChargingRippleController.ChargingRippleCommand();
        chargingRippleCommand.this$0 = wiredChargingRippleController;
        VarHandle.storeStoreFence();
        return chargingRippleCommand;
    }
}
