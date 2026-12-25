package com.oplus.systemui.aod.common;

import android.util.Log;
import com.oplus.systemui.aod.controller.BaseAodController;
import com.oplusos.systemui.common.feature.AodFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DreamHelper {
    public static DreamHelper sDreamHelper;
    public BaseAodController mCreatedDreamPolicy;
    public IDreamPolicy mDreamPolicy;

    public static DreamHelper getInstance() {
        if (sDreamHelper == null) {
            sDreamHelper = new DreamHelper();
        }
        return sDreamHelper;
    }

    public IDreamPolicy getDreamPolicy() {
        return this.mDreamPolicy;
    }

    public final void shouldHideRootLayoutOrNot(boolean z) {
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isLcdScreenAodModeSupport()) {
            return;
        }
        IDreamPolicy iDreamPolicy = this.mDreamPolicy;
        if (iDreamPolicy != null) {
            iDreamPolicy.shouldHideRootLayoutOrNot(z);
            return;
        }
        StringBuilder sb = new StringBuilder("shouldHideRootLayoutOrNot mDreamPolicy is null:");
        sb.append(this.mDreamPolicy == null);
        Log.e("DreamHelper", sb.toString());
    }
}
