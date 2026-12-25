package com.oplus.systemui.notification.row.material.wrapper;

import android.content.Context;
import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationColorTransitionPalette;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface MaterialViewWrapper {
    boolean accept(View view);

    default void applyColorTransition(Context context, View view, ExpandableNotificationRow expandableNotificationRow, NotificationColorTransitionPalette notificationColorTransitionPalette) {
    }

    void applyMaterial(Context context, View view, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode);

    void applyNormal(Context context, View view, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode);
}
