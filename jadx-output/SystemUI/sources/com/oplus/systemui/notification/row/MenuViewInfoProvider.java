package com.oplus.systemui.notification.row;

import android.util.Size;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface MenuViewInfoProvider {
    int getIconMargin();

    int getIconMarginExtra();

    default float getIconScale() {
        return 1.0f;
    }

    Size getIconSize(boolean z);

    default void updateMetaBall() {
    }
}
