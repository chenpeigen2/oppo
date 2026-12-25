package com.oplus.systemui.notification.row.material.wrapper;

import android.content.Context;
import android.view.View;
import com.android.internal.widget.NotificationExpandButton;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationColorPalette;
import com.oplus.systemui.notification.row.material.NotificationColorTransitionPalette;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ExpandButtonMaterialWrapper implements MaterialViewWrapper {
    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public boolean accept(View view) {
        return view instanceof NotificationExpandButton;
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyColorTransition(Context context, NotificationExpandButton notificationExpandButton, ExpandableNotificationRow expandableNotificationRow, NotificationColorTransitionPalette notificationColorTransitionPalette) {
        notificationExpandButton.setDefaultTextColor(notificationColorTransitionPalette.getSecondaryColor());
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyMaterial(Context context, NotificationExpandButton notificationExpandButton, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        notificationExpandButton.setDefaultTextColor(NotificationColorPalette.Companion.from(materialColorMode).getSecondaryColor());
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyNormal(Context context, NotificationExpandButton notificationExpandButton, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        notificationExpandButton.setDefaultTextColor(NotificationColorPalette.Companion.from(materialColorMode).getSecondaryColor());
    }
}
