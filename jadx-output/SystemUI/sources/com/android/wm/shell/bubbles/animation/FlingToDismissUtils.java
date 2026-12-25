package com.android.wm.shell.bubbles.animation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FlingToDismissUtils {
    private static final float FLING_TO_DISMISS_TARGET_WIDTH_LARGE = 6.0f;
    private static final float FLING_TO_DISMISS_TARGET_WIDTH_MEDIUM = 4.5f;
    private static final float FLING_TO_DISMISS_TARGET_WIDTH_SMALL = 3.0f;
    public static final FlingToDismissUtils INSTANCE = new FlingToDismissUtils();

    private FlingToDismissUtils() {
    }

    public static final float getFlingToDismissTargetWidth(int i) {
        if (i >= 2000) {
            return FLING_TO_DISMISS_TARGET_WIDTH_LARGE;
        }
        if (i >= 1500) {
            return FLING_TO_DISMISS_TARGET_WIDTH_MEDIUM;
        }
        return 3.0f;
    }
}
