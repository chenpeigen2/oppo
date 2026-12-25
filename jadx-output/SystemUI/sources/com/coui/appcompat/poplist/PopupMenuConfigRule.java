package com.coui.appcompat.poplist;

import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface PopupMenuConfigRule extends PopupMenuRule {
    int getBarrierDirection();

    Rect getDisplayFrame();

    Rect getOutsets();

    boolean getPopupMenuRuleEnabled();

    default boolean getPopupMenuVerticalRuleEnabled() {
        return true;
    }

    int getType();

    void setPopupMenuRuleEnabled(boolean z);

    default void setPopupMenuVerticalRuleEnabled(boolean z) {
    }
}
