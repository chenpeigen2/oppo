package com.oplus.systemui.notification.row.material.wrapper;

import android.content.Context;
import android.view.View;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.internal.widget.CachingIconView;
import com.android.internal.widget.NotificationRowIconView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationColorPalette;
import com.oplus.systemui.notification.row.material.NotificationColorTransitionPalette;
import com.oplus.systemui.notification.row.oplusgroup.OplusGroupNotificationRowIconView;
import com.oplus.systemui.utils.OplusContrastColorUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationIconMaterialWrapper implements MaterialViewWrapper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationIconMaterialWrapper";
    public final OplusContrastColorUtil oplusContrastColorUtil;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class IconPaletteTag {
        public final int iconColor;
        public final int materialColor;
        public final int notificationColor;

        public IconPaletteTag(int i, int i2, int i3) {
            this.iconColor = i;
            this.materialColor = i2;
            this.notificationColor = i3;
        }

        public final IconPaletteTag copy(int i, int i2, int i3) {
            return new IconPaletteTag(i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IconPaletteTag)) {
                return false;
            }
            IconPaletteTag iconPaletteTag = (IconPaletteTag) obj;
            return this.iconColor == iconPaletteTag.iconColor && this.materialColor == iconPaletteTag.materialColor && this.notificationColor == iconPaletteTag.notificationColor;
        }

        public final int getIconColor() {
            return this.iconColor;
        }

        public final int getMaterialColor() {
            return this.materialColor;
        }

        public final int getNotificationColor() {
            return this.notificationColor;
        }

        public final int hashCode() {
            return Integer.hashCode(this.notificationColor) + MonoSpline$$ExternalSyntheticOutline0.m(this.materialColor, Integer.hashCode(this.iconColor) * 31, 31);
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.notificationColor, ")", FloatList$$ExternalSyntheticOutline0.m("IconPaletteTag(iconColor=", this.iconColor, this.materialColor, ", materialColor=", ", notificationColor="));
        }
    }

    public NotificationIconMaterialWrapper(Context context) {
        this.oplusContrastColorUtil = OplusContrastColorUtil.getInstance(context);
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public boolean accept(View view) {
        if (view instanceof OplusGroupNotificationRowIconView) {
            return true;
        }
        if (view.getId() == 16908294) {
            return (view instanceof NotificationRowIconView) || (view instanceof CachingIconView);
        }
        return false;
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyColorTransition(Context context, CachingIconView cachingIconView, ExpandableNotificationRow expandableNotificationRow, NotificationColorTransitionPalette notificationColorTransitionPalette) {
        applyIconColor(context, cachingIconView, notificationColorTransitionPalette.getSmallIconColor(), expandableNotificationRow, ((double) notificationColorTransitionPalette.getProgress()) < 0.5d, notificationColorTransitionPalette.getIconFilterColor());
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applyIconColor(android.content.Context r18, com.android.internal.widget.CachingIconView r19, int r20, com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r21, boolean r22, int r23) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.material.wrapper.NotificationIconMaterialWrapper.applyIconColor(android.content.Context, com.android.internal.widget.CachingIconView, int, com.android.systemui.statusbar.notification.row.ExpandableNotificationRow, boolean, int):void");
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyMaterial(Context context, CachingIconView cachingIconView, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        NotificationColorPalette notificationColorPaletteFrom = NotificationColorPalette.Companion.from(materialColorMode);
        applyIconColor(context, cachingIconView, notificationColorPaletteFrom.getPrimaryColor(), expandableNotificationRow, true, notificationColorPaletteFrom.getPrimaryColor());
    }

    @Override // com.oplus.systemui.notification.row.material.wrapper.MaterialViewWrapper
    public void applyNormal(Context context, CachingIconView cachingIconView, ExpandableNotificationRow expandableNotificationRow, MaterialColorMode materialColorMode) {
        NotificationColorPalette notificationColorPaletteFrom = NotificationColorPalette.Companion.from(materialColorMode);
        applyIconColor(context, cachingIconView, notificationColorPaletteFrom.getSmallIconColor(), expandableNotificationRow, false, notificationColorPaletteFrom.getIconFilterColor());
    }
}
