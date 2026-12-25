package com.android.systemui.shade.ui.composable;

import platform.test.motion.compose.values.MotionTestValueKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OverlayShadeMotionTestKeys {
    public static final OverlayShadeMotionTestKeys INSTANCE = new OverlayShadeMotionTestKeys();
    private static final MotionTestValueKey scrimAlpha = new MotionTestValueKey("scrim_alpha");

    private OverlayShadeMotionTestKeys() {
    }

    public final MotionTestValueKey getScrimAlpha() {
        return scrimAlpha;
    }
}
