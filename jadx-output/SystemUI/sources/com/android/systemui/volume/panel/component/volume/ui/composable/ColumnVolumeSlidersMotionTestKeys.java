package com.android.systemui.volume.panel.component.volume.ui.composable;

import platform.test.motion.compose.values.MotionTestValueKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ColumnVolumeSlidersMotionTestKeys {
    public static final String TOGGLE_EXPANSION_BUTTON_TAG = "sliders_toggle_button";
    public static final ColumnVolumeSlidersMotionTestKeys INSTANCE = new ColumnVolumeSlidersMotionTestKeys();
    private static final MotionTestValueKey isSlidersTransitionIdle = new MotionTestValueKey("is_sliders_transition_idle");

    private ColumnVolumeSlidersMotionTestKeys() {
    }

    public final MotionTestValueKey isSlidersTransitionIdle() {
        return isSlidersTransitionIdle;
    }
}
