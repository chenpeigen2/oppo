package com.oplusos.systemui.common;

import com.android.systemui.shade.NotificationPanelViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BaseBinder {
    default void bind$1(NotificationPanelViewController notificationPanelViewController) {
        setBase(notificationPanelViewController);
    }

    Object getBase();

    void setBase(Object obj);
}
