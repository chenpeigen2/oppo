package com.android.systemui.bouncer.ui.composable;

import platform.test.motion.compose.values.MotionTestValueKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerMotionTestKeys {
    public static final BouncerMotionTestKeys INSTANCE = new BouncerMotionTestKeys();
    private static final MotionTestValueKey bouncerActionButtonAlpha = new MotionTestValueKey("bouncerContentActionBtnAlpha");
    private static final MotionTestValueKey bouncerActionButtonTranslationY = new MotionTestValueKey("bouncerContentActionBtnTranslationY");
    private static final MotionTestValueKey bouncerContentAlpha = new MotionTestValueKey("bouncerContentAlpha");

    private BouncerMotionTestKeys() {
    }

    public final MotionTestValueKey getBouncerActionButtonAlpha() {
        return bouncerActionButtonAlpha;
    }

    public final MotionTestValueKey getBouncerActionButtonTranslationY() {
        return bouncerActionButtonTranslationY;
    }

    public final MotionTestValueKey getBouncerContentAlpha() {
        return bouncerContentAlpha;
    }
}
