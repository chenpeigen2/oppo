package com.oplus.systemui.biometrics.finger.udfps;

import com.oplusos.systemui.common.util.PendingResult;
import java.util.ArrayList;
import vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnScreenHighLightControl$Companion$getDisplayPanelFeature$1 implements IDisplayPanelFeature.getDisplayPanelFeatureValueCallback {
    public /* synthetic */ PendingResult $pendingResult;

    @Override // vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature.getDisplayPanelFeatureValueCallback
    public final void onValues(ArrayList arrayList, int i) {
        PendingResult pendingResult = this.$pendingResult;
        if (i < 0 || arrayList == null) {
            pendingResult.setResult(null);
            return;
        }
        int[] iArr = new int[arrayList.size()];
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Number) arrayList.get(i2)).intValue();
        }
        pendingResult.setResult(iArr);
    }
}
