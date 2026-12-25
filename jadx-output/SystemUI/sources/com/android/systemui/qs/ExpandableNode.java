package com.android.systemui.qs;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ExpandableNode {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnStateListener {
    }

    default float getBottomGap() {
        return 0.0f;
    }

    int getCollapseHeight();

    default int getExpandHeight() {
        return getCollapseHeight();
    }

    default float getTopGap(float f) {
        return 0.0f;
    }

    default boolean isRemoved() {
        return false;
    }
}
