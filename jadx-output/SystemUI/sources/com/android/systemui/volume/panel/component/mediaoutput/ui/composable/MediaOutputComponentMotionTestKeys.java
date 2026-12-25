package com.android.systemui.volume.panel.component.mediaoutput.ui.composable;

import platform.test.motion.compose.values.MotionTestValueKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaOutputComponentMotionTestKeys {
    public static final String IDLE_ICON_BACKGROUND_TAG = "IdleIconBackground";
    public static final String IDLE_ICON_TAG = "IdleIcon";
    public static final String PLAYING_ICON_BACKGROUND_TAG = "PlayingIconBackground";
    public static final String PLAYING_ICON_TAG = "PlayingIcon";
    public static final MediaOutputComponentMotionTestKeys INSTANCE = new MediaOutputComponentMotionTestKeys();
    private static final MotionTestValueKey isIconTransitionIdle = new MotionTestValueKey("is_icon_transition_idle");

    private MediaOutputComponentMotionTestKeys() {
    }

    public final MotionTestValueKey isIconTransitionIdle() {
        return isIconTransitionIdle;
    }
}
