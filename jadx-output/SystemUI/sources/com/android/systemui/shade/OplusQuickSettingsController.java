package com.android.systemui.shade;

import com.android.systemui.plugins.qs.QS;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface OplusQuickSettingsController {
    default float computeExpansionFraction() {
        return 0.0f;
    }

    default void flingQs(float f, int i, Runnable runnable, boolean z) {
    }

    default boolean getFullyExpanded() {
        return false;
    }

    default int getMinExpansionHeight() {
        return 0;
    }

    default QS getQs() {
        return null;
    }

    default boolean isQsVisible() {
        return false;
    }

    default boolean isSplitShadeEnabled() {
        return false;
    }

    default void updateQsState() {
    }
}
