package com.android.systemui.flashlight.ui.composable;

import platform.test.motion.compose.values.MotionTestValueKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class VerticalFlashlightSliderMotionTestKeys {
    public static final String TRACK_TEST_TAG = "TrapezoidTrack";
    public static final VerticalFlashlightSliderMotionTestKeys INSTANCE = new VerticalFlashlightSliderMotionTestKeys();
    private static final MotionTestValueKey TrackEndAlpha = new MotionTestValueKey("trackEndAlpha");
    private static final MotionTestValueKey TrackHeight = new MotionTestValueKey("trackHeight");
    private static final MotionTestValueKey TrackWidth = new MotionTestValueKey("trackWidth");

    private VerticalFlashlightSliderMotionTestKeys() {
    }

    public final MotionTestValueKey getTrackEndAlpha() {
        return TrackEndAlpha;
    }

    public final MotionTestValueKey getTrackHeight() {
        return TrackHeight;
    }

    public final MotionTestValueKey getTrackWidth() {
        return TrackWidth;
    }
}
