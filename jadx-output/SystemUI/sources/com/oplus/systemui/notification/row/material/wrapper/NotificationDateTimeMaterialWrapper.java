package com.oplus.systemui.notification.row.material.wrapper;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.view.View;
import android.widget.OplusNotificationDateTimeView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationColorPalette;
import com.oplus.systemui.notification.row.material.NotificationColorTransitionPalette;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationDateTimeMaterialWrapper implements MaterialViewWrapper {
    public static VectorDrawable getDrawable(OplusNotificationDateTimeView oplusNotificationDateTimeView) {
        Drawable drawable;
        Drawable[] compoundDrawables = oplusNotificationDateTimeView.getCompoundDrawables();
        int length = compoundDrawables.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                drawable = null;
                break;
            }
            drawable = compoundDrawables[i];
            if (drawable != null) {
                break;
            }
            i++;
        }
        if (drawable instanceof VectorDrawable) {
            return (VectorDrawable) drawable;
        }
        return null;
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public boolean accept(View view) {
        return view instanceof OplusNotificationDateTimeView;
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyColorTransition(Context context, OplusNotificationDateTimeView oplusNotificationDateTimeView, ExpandableNotificationRow expandableNotificationRow, NotificationColorTransitionPalette notificationColorTransitionPalette) {
        int secondaryColor = notificationColorTransitionPalette.getSecondaryColor();
        oplusNotificationDateTimeView.setTextColor(secondaryColor);
        VectorDrawable drawable = getDrawable(oplusNotificationDateTimeView);
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(secondaryColor, PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyMaterial(Context context, OplusNotificationDateTimeView oplusNotificationDateTimeView, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        NotificationColorPalette notificationColorPaletteFrom = NotificationColorPalette.Companion.from(materialColorMode);
        oplusNotificationDateTimeView.setTextColor(notificationColorPaletteFrom.getSecondaryColor());
        VectorDrawable drawable = getDrawable(oplusNotificationDateTimeView);
        if (drawable != null) {
            drawable.setColorFilter(notificationColorPaletteFrom.getExpandAreaFilterColor());
        }
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyNormal(Context context, OplusNotificationDateTimeView oplusNotificationDateTimeView, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        NotificationColorPalette notificationColorPaletteFrom = NotificationColorPalette.Companion.from(materialColorMode);
        oplusNotificationDateTimeView.setTextColor(notificationColorPaletteFrom.getSecondaryColor());
        VectorDrawable drawable = getDrawable(oplusNotificationDateTimeView);
        if (drawable != null) {
            drawable.setColorFilter(notificationColorPaletteFrom.getExpandAreaFilterColor());
        }
    }
}
