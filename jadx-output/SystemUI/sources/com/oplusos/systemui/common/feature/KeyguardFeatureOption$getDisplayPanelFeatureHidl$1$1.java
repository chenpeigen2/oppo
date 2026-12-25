package com.oplusos.systemui.common.feature;

import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import kotlin.jvm.internal.Ref$ObjectRef;
import vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardFeatureOption$getDisplayPanelFeatureHidl$1$1 implements IDisplayPanelFeature.getDisplayPanelFeatureValueCallback {
    public /* synthetic */ Ref$ObjectRef $feature;
    public /* synthetic */ int $featureCode;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, int[]] */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, int[], java.lang.Object] */
    @Override // vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature.getDisplayPanelFeatureValueCallback
    public final void onValues(ArrayList arrayList, int i) {
        Ref$ObjectRef ref$ObjectRef = this.$feature;
        if (i < 0 || arrayList == null) {
            ref$ObjectRef.element = new int[1];
            return;
        }
        ?? r6 = new int[arrayList.size()];
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            r6[i2] = ((Number) arrayList.get(i2)).intValue();
        }
        LogUtil.i$default("Keyguard", "FeatureOption", "getDisplayPanelFeatureHidl featureCode=" + this.$featureCode + ", values=" + ((Object) r6), null, 8);
        ref$ObjectRef.element = r6;
    }
}
