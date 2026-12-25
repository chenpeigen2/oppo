package com.oplus.systemui.notification.row.material.wrapper;

import android.R;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationColorPalette;
import com.oplus.systemui.notification.row.material.NotificationColorTransitionPalette;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ImageViewMaterialWrapper implements MaterialViewWrapper {
    public static final Companion Companion = new Companion();
    private static final Set<Integer> SUPPORTED_IDS = SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(R.id.hardRestricted), Integer.valueOf(R.id.alternate_expand_target), Integer.valueOf(R.id.alternative), Integer.valueOf(R.id.always), Integer.valueOf(R.id.alwaysScroll), Integer.valueOf(R.id.alwaysUse), Integer.valueOf(R.id.content_preview_title_layout), Integer.valueOf(com.android.systemui.R.id.drag_view)});

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public static void applyDrawableColorFilter(ImageView imageView, int i) {
        Drawable drawableMutate;
        Drawable background = imageView.getBackground();
        if (background == null || (drawableMutate = background.mutate()) == null) {
            return;
        }
        imageView.setBackground(drawableMutate);
        drawableMutate.setColorFilter(i, PorterDuff.Mode.SRC_IN);
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public boolean accept(View view) {
        return (view instanceof ImageView) && SUPPORTED_IDS.contains(Integer.valueOf(((ImageView) view).getId()));
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyColorTransition(Context context, ImageView imageView, ExpandableNotificationRow expandableNotificationRow, NotificationColorTransitionPalette notificationColorTransitionPalette) {
        int id = imageView.getId();
        if (id == 16909091) {
            imageView.setColorFilter(notificationColorTransitionPalette.getSecondaryColor(), PorterDuff.Mode.SRC_IN);
        } else if (id == com.android.systemui.R.id.drag_view) {
            applyDrawableColorFilter(imageView, notificationColorTransitionPalette.getDragViewColor());
        } else {
            imageView.setColorFilter(notificationColorTransitionPalette.getImageActionColor(), PorterDuff.Mode.SRC_ATOP);
        }
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyMaterial(Context context, ImageView imageView, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        NotificationColorPalette notificationColorPaletteFrom = NotificationColorPalette.Companion.from(materialColorMode);
        int id = imageView.getId();
        if (id == 16909091) {
            imageView.setColorFilter(notificationColorPaletteFrom.getSecondaryColor(), PorterDuff.Mode.SRC_IN);
        } else if (id == com.android.systemui.R.id.drag_view) {
            applyDrawableColorFilter(imageView, notificationColorPaletteFrom.getSecondaryColor());
        } else {
            imageView.setColorFilter(notificationColorPaletteFrom.getPrimaryColor(), PorterDuff.Mode.SRC_ATOP);
        }
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyNormal(Context context, ImageView imageView, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        NotificationColorPalette notificationColorPaletteFrom = NotificationColorPalette.Companion.from(materialColorMode);
        int id = imageView.getId();
        if (id == 16909091) {
            imageView.setColorFilter(notificationColorPaletteFrom.getSecondaryColor(), PorterDuff.Mode.SRC_IN);
        } else if (id == com.android.systemui.R.id.drag_view) {
            applyDrawableColorFilter(imageView, notificationColorPaletteFrom.getProcessBackground());
        } else {
            imageView.setColorFilter(notificationColorPaletteFrom.getImageViewFilterColor(), PorterDuff.Mode.SRC_ATOP);
        }
    }
}
