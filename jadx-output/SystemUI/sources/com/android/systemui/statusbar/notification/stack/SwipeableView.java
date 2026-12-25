package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SwipeableView {
    NotificationMenuRowPlugin createMenu();

    float getTranslation();

    boolean hasFinishedInitialization();

    boolean isRemoved();

    void resetTranslation();

    void setTranslation(float f);
}
