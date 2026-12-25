package com.android.systemui.shade.carrier;

import com.android.systemui.shade.carrier.ShadeCarrierGroupController;
import java.lang.invoke.VarHandle;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeCarrierGroupController$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ ShadeCarrierGroupController f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        ShadeCarrierGroupController shadeCarrierGroupController = this.f$0;
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        int slotIndex = shadeCarrierGroupController.getSlotIndex(num.intValue());
        ShadeCarrierGroupController.IconData iconData = new ShadeCarrierGroupController.IconData();
        iconData.subId = iIntValue;
        iconData.slotIndex = slotIndex;
        VarHandle.storeStoreFence();
        return iconData;
    }
}
