package com.oplus.systemui.notification.row.material.wrapper;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.Button;
import com.android.internal.widget.EmphasizedNotificationButton;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationColorPalette;
import com.oplus.systemui.notification.row.material.NotificationColorTransitionPalette;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ButtonMaterialWrapper implements MaterialViewWrapper {
    public static final Companion Companion = new Companion();
    private static final Set<Integer> SUPPORTED_IDS = SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(R.id.alternate_expand_target), Integer.valueOf(com.android.systemui.R.id.smart_reply_view)});

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public boolean accept(View view) {
        if (!(view instanceof Button) || (view instanceof EmphasizedNotificationButton)) {
            return false;
        }
        Set<Integer> set = SUPPORTED_IDS;
        Button button = (Button) view;
        if (set.contains(Integer.valueOf(button.getId()))) {
            return true;
        }
        Set<Integer> set2 = set;
        Object parent = button.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        return CollectionsKt___CollectionsKt.contains(set2, view2 != null ? Integer.valueOf(view2.getId()) : null);
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyColorTransition(Context context, Button button, ExpandableNotificationRow expandableNotificationRow, NotificationColorTransitionPalette notificationColorTransitionPalette) {
        button.setTextColor(notificationColorTransitionPalette.getActionButtonTextColor());
        Drawable background = button.getBackground();
        Drawable drawableMutate = background != null ? background.mutate() : null;
        GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(notificationColorTransitionPalette.getButtonBackgroundColor());
        }
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyMaterial(Context context, Button button, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        NotificationColorPalette notificationColorPaletteFrom = NotificationColorPalette.Companion.from(materialColorMode);
        button.setTextColor(notificationColorPaletteFrom.getPrimaryLabelColor());
        Drawable background = button.getBackground();
        Drawable drawableMutate = background != null ? background.mutate() : null;
        GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(notificationColorPaletteFrom.getButtonBackgroundColor());
        }
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyNormal(Context context, Button button, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        NotificationColorPalette notificationColorPaletteFrom = NotificationColorPalette.Companion.from(materialColorMode);
        button.setTextColor(notificationColorPaletteFrom.getPrimaryColor());
        Drawable background = button.getBackground();
        Drawable drawableMutate = background != null ? background.mutate() : null;
        GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(notificationColorPaletteFrom.getButtonBackgroundColor());
        }
    }
}
