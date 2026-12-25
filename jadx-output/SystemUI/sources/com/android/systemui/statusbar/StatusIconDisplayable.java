package com.android.systemui.statusbar;

import com.android.systemui.plugins.DarkIconDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface StatusIconDisplayable extends DarkIconDispatcher.DarkReceiver {
    String getSlot();

    default int getSlotTag() {
        return 0;
    }

    int getVisibleState();

    default boolean isIconBlocked() {
        return false;
    }

    boolean isIconVisible();

    void setDecorColor(int i);

    void setStaticDrawableColor(int i);

    default void setStaticDrawableColor(int i, int i2) {
        setStaticDrawableColor(i);
    }

    default void setVisibleState(int i) {
        setVisibleState(i, false);
    }

    void setVisibleState(int i, boolean z);
}
