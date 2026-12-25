package com.oplus.systemui.notification.row.material.wrapper;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.EditText;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationColorPalette;
import com.oplus.systemui.notification.row.material.NotificationColorTransitionPalette;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EditTextMaterialWrapper implements MaterialViewWrapper {
    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public boolean accept(View view) {
        return view instanceof EditText;
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyColorTransition(Context context, EditText editText, ExpandableNotificationRow expandableNotificationRow, NotificationColorTransitionPalette notificationColorTransitionPalette) {
        editText.setTextColor(notificationColorTransitionPalette.getActionButtonTextColor());
        editText.setHintTextColor(notificationColorTransitionPalette.getEditHintColor());
        editText.setBackgroundTintList(ColorStateList.valueOf(notificationColorTransitionPalette.getButtonBackgroundColor()));
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyMaterial(Context context, EditText editText, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        NotificationColorPalette notificationColorPaletteFrom = NotificationColorPalette.Companion.from(materialColorMode);
        editText.setTextColor(notificationColorPaletteFrom.getPrimaryLabelColor());
        editText.setHintTextColor(notificationColorPaletteFrom.getSecondaryColorLabel());
        editText.setBackgroundTintList(ColorStateList.valueOf(notificationColorPaletteFrom.getButtonBackgroundColor()));
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyNormal(Context context, EditText editText, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        NotificationColorPalette notificationColorPaletteFrom = NotificationColorPalette.Companion.from(materialColorMode);
        editText.setTextColor(notificationColorPaletteFrom.getPrimaryColor());
        editText.setHintTextColor(notificationColorPaletteFrom.getSecondaryColor());
        editText.setBackgroundTintList(ColorStateList.valueOf(notificationColorPaletteFrom.getButtonBackgroundColor()));
    }
}
