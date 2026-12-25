package com.oplusos.systemui.common.feature;

import com.oplusos.systemui.common.util.BrandUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class FlavorZeroFeatureOption {
    public static boolean isFlavorZeroDevice() {
        BrandUtils.INSTANCE.getClass();
        return BrandUtils.isOppo;
    }

    public static boolean isFlavorZeroLightOsDevice() {
        if (!isFlavorZeroDevice()) {
            return false;
        }
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isLightOs();
    }
}
