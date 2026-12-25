package com.android.systemui.brightness.ui.compose;

import platform.test.motion.compose.values.MotionTestValueKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BrightnessSliderMotionTestKeys {
    public static final BrightnessSliderMotionTestKeys INSTANCE = new BrightnessSliderMotionTestKeys();
    private static final MotionTestValueKey ActiveIconAlpha = new MotionTestValueKey("activeIconAlpha");
    private static final MotionTestValueKey InactiveIconAlpha = new MotionTestValueKey("inactiveIconAlpha");

    private BrightnessSliderMotionTestKeys() {
    }

    public final MotionTestValueKey getActiveIconAlpha() {
        return ActiveIconAlpha;
    }

    public final MotionTestValueKey getInactiveIconAlpha() {
        return InactiveIconAlpha;
    }
}
