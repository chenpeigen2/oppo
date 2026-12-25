package com.oplus.systemui.flashlight.feature;

import android.content.Context;
import com.oplus.systemui.flashlight.effect.FlashlightThreeFlashSwipeGeometryHelper;
import com.oplus.systemui.qs.detail.flashlight.FlashlightSwipeGeometryHelper;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.ScrimUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightThreeFlashFeature {
    public static volatile boolean enabled;
    public static volatile boolean factoriesInstalled;
    public static final FlashlightThreeFlashFeature INSTANCE = new FlashlightThreeFlashFeature();
    private static final FlashlightThreeFlashSwipeGeometryHelper swipeGeometryHelper = new FlashlightThreeFlashSwipeGeometryHelper();

    public static void reset() {
        enabled = false;
        FlashlightThreeFlashSwipeGeometryHelper flashlightThreeFlashSwipeGeometryHelper = swipeGeometryHelper;
        flashlightThreeFlashSwipeGeometryHelper.effectScaleEnabled = false;
        FlashlightSwipeGeometryHelper.Companion.install(flashlightThreeFlashSwipeGeometryHelper);
    }

    public final void configure(Context context) {
        boolean z = false;
        boolean zIsLowGaussianLevel = ScrimUtil.isLowGaussianLevel(context, false);
        FlavorOneFeatureOption.INSTANCE.getClass();
        enabled = FlavorOneFeatureOption.isThreeFlashSupport() && zIsLowGaussianLevel;
        FlashlightSwipeGeometryHelper.Companion companion = FlashlightSwipeGeometryHelper.Companion;
        FlashlightThreeFlashSwipeGeometryHelper flashlightThreeFlashSwipeGeometryHelper = swipeGeometryHelper;
        companion.install(flashlightThreeFlashSwipeGeometryHelper);
        boolean zIsThreeFlashSupport = FlavorOneFeatureOption.isThreeFlashSupport();
        flashlightThreeFlashSwipeGeometryHelper.getClass();
        if (zIsThreeFlashSupport && zIsLowGaussianLevel) {
            z = true;
        }
        flashlightThreeFlashSwipeGeometryHelper.effectScaleEnabled = z;
    }
}
