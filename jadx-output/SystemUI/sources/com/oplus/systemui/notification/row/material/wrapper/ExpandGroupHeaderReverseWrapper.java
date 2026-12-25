package com.oplus.systemui.notification.row.material.wrapper;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationColorTransitionPalette;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorConfig;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplusos.systemui.common.util.TextShadowUtils;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ExpandGroupHeaderReverseWrapper implements MaterialViewWrapper {
    private final Lazy materialColorEx;

    public ExpandGroupHeaderReverseWrapper(Lazy lazy) {
        this.materialColorEx = lazy;
    }

    public static void applyReverseColor(ViewGroup viewGroup) {
        NotificationMaterialColorConfig notificationMaterialColorConfig = NotificationMaterialColorConfig.INSTANCE;
        int expandHeaderTextReverseColor = notificationMaterialColorConfig.getExpandHeaderTextReverseColor();
        int expandHeaderArrowReverseColor = notificationMaterialColorConfig.getExpandHeaderArrowReverseColor();
        View viewFindViewById = viewGroup.findViewById(R.id.oplus_notification_expand_group_header_title);
        TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        if (textView != null) {
            textView.setTextColor(expandHeaderTextReverseColor);
            TextShadowUtils.setInverseColorTextShadow(textView, true, 18.0f);
        }
        View viewFindViewById2 = viewGroup.findViewById(R.id.oplus_notification_expand_group_header_button);
        ImageView imageView = viewFindViewById2 instanceof ImageView ? (ImageView) viewFindViewById2 : null;
        if (imageView != null) {
            imageView.setImageTintList(ColorStateList.valueOf(expandHeaderArrowReverseColor));
        }
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public boolean accept(View view) {
        return (view instanceof ViewGroup) && ((ViewGroup) view).getId() == R.id.oplus_notification_expand_group_header && ((Boolean) ((NotificationMaterialColorEx) this.materialColorEx.get()).isKeyguardReverseColor().getValue()).booleanValue();
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public /* bridge */ /* synthetic */ void applyColorTransition(Context context, View view, ExpandableNotificationRow expandableNotificationRow, NotificationColorTransitionPalette notificationColorTransitionPalette) {
        super.applyColorTransition(context, view, expandableNotificationRow, notificationColorTransitionPalette);
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyMaterial(Context context, ViewGroup viewGroup, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        applyReverseColor(viewGroup);
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyNormal(Context context, ViewGroup viewGroup, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        applyReverseColor(viewGroup);
    }
}
