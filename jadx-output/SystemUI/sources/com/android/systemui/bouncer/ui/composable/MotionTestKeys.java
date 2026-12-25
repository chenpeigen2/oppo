package com.android.systemui.bouncer.ui.composable;

import platform.test.motion.compose.values.MotionTestValueKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MotionTestKeys {
    public static final MotionTestKeys INSTANCE = new MotionTestKeys();
    private static final MotionTestValueKey entryCompleted = new MotionTestValueKey("PinBouncer::entryAnimationCompleted");
    private static final MotionTestValueKey dotAppearFadeIn = new MotionTestValueKey("PinBouncer::dotAppearFadeIn");
    private static final MotionTestValueKey dotAppearMoveUp = new MotionTestValueKey("PinBouncer::dotAppearMoveUp");
    private static final MotionTestValueKey dotScaling = new MotionTestValueKey("PinBouncer::dotScaling");

    private MotionTestKeys() {
    }

    public final MotionTestValueKey getDotAppearFadeIn() {
        return dotAppearFadeIn;
    }

    public final MotionTestValueKey getDotAppearMoveUp() {
        return dotAppearMoveUp;
    }

    public final MotionTestValueKey getDotScaling() {
        return dotScaling;
    }

    public final MotionTestValueKey getEntryCompleted() {
        return entryCompleted;
    }
}
