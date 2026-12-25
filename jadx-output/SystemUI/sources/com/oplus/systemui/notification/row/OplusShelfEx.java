package com.oplus.systemui.notification.row;

import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusShelfEx {
    void tryForceDisableFeature(NotificationShelf notificationShelf, NotificationIconContainer notificationIconContainer);

    default boolean updateAppearanceJustClipChildren(NotificationShelf notificationShelf, NotificationStackScrollLayout notificationStackScrollLayout, AmbientState ambientState, int i, Function3 function3, Function1 function1) {
        return false;
    }
}
