package com.oplus.systemui.notification.row.material.wrapper;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ProgressBar;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationColorPalette;
import com.oplus.systemui.notification.row.material.NotificationColorTransitionPalette;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ProgressBarMaterialWrapper implements MaterialViewWrapper {
    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public boolean accept(View view) {
        return view instanceof ProgressBar;
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyColorTransition(Context context, ProgressBar progressBar, ExpandableNotificationRow expandableNotificationRow, NotificationColorTransitionPalette notificationColorTransitionPalette) {
        progressBar.setProgressBackgroundTintMode(PorterDuff.Mode.SRC);
        progressBar.setProgressTintList(ColorStateList.valueOf(notificationColorTransitionPalette.getProcessForeground()));
        progressBar.setProgressBackgroundTintList(ColorStateList.valueOf(notificationColorTransitionPalette.getProcessBackground()));
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyMaterial(Context context, ProgressBar progressBar, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        NotificationColorPalette notificationColorPaletteFrom = NotificationColorPalette.Companion.from(materialColorMode);
        progressBar.setProgressBackgroundTintMode(PorterDuff.Mode.SRC);
        progressBar.setProgressTintList(ColorStateList.valueOf(notificationColorPaletteFrom.getProcessForeground()));
        progressBar.setProgressBackgroundTintList(ColorStateList.valueOf(notificationColorPaletteFrom.getProcessBackground()));
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyNormal(Context context, ProgressBar progressBar, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        NotificationColorPalette notificationColorPaletteFrom = NotificationColorPalette.Companion.from(materialColorMode);
        progressBar.setProgressBackgroundTintMode(PorterDuff.Mode.SRC);
        progressBar.setProgressBackgroundTintList(ColorStateList.valueOf(notificationColorPaletteFrom.getProcessBackground()));
        progressBar.setProgressTintList(ColorStateList.valueOf(notificationColorPaletteFrom.getProcessForeground()));
    }
}
