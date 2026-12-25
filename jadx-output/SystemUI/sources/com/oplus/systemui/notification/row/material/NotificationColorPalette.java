package com.oplus.systemui.notification.row.material;

import android.graphics.PorterDuffColorFilter;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationColorPalette {
    public static final Companion Companion = new Companion();
    private static NotificationColorPalette cachedMaterial;
    private static NotificationColorPalette cachedNormalDark;
    private static NotificationColorPalette cachedNormalLight;
    public final int buttonBackgroundColor;
    private final PorterDuffColorFilter expandAreaFilterColor;
    public final int iconFilterColor;
    public final int imageViewFilterColor;
    public final int primaryColor;
    public final int primaryLabelColor;
    public final int processBackground;
    public final int processForeground;
    public final int secondaryColor;
    public final int secondaryColorLabel;
    public final int settingIconMaterialColor;
    public final int smallIconColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final NotificationColorPalette from(MaterialColorMode materialColorMode) {
            int iOrdinal = materialColorMode.ordinal();
            if (iOrdinal == 1) {
                NotificationColorPalette notificationColorPalette = NotificationColorPalette.cachedNormalLight;
                if (notificationColorPalette != null) {
                    return notificationColorPalette;
                }
                NotificationColorPalette notificationColorPaletteNormalLight = normalLight();
                NotificationColorPalette.cachedNormalLight = notificationColorPaletteNormalLight;
                return notificationColorPaletteNormalLight;
            }
            if (iOrdinal == 2) {
                NotificationColorPalette notificationColorPalette2 = NotificationColorPalette.cachedNormalDark;
                if (notificationColorPalette2 != null) {
                    return notificationColorPalette2;
                }
                NotificationColorPalette notificationColorPaletteNormalDark = normalDark();
                NotificationColorPalette.cachedNormalDark = notificationColorPaletteNormalDark;
                return notificationColorPaletteNormalDark;
            }
            if (iOrdinal != 3) {
                NotificationColorPalette notificationColorPalette3 = NotificationColorPalette.cachedNormalLight;
                if (notificationColorPalette3 != null) {
                    return notificationColorPalette3;
                }
                NotificationColorPalette notificationColorPaletteNormalLight2 = normalLight();
                NotificationColorPalette.cachedNormalLight = notificationColorPaletteNormalLight2;
                return notificationColorPaletteNormalLight2;
            }
            NotificationColorPalette notificationColorPalette4 = NotificationColorPalette.cachedMaterial;
            if (notificationColorPalette4 != null) {
                return notificationColorPalette4;
            }
            NotificationColorPalette notificationColorPaletteMaterial = material();
            NotificationColorPalette.cachedMaterial = notificationColorPaletteMaterial;
            return notificationColorPaletteMaterial;
        }

        public final NotificationColorPalette material() {
            NotificationMaterialColorConfig notificationMaterialColorConfig = NotificationMaterialColorConfig.INSTANCE;
            return new NotificationColorPalette(notificationMaterialColorConfig.getCommonTextMaterialColor(), notificationMaterialColorConfig.getExpandBtnAreaMaterialColor(), notificationMaterialColorConfig.getButtonTextMaterialColor(), notificationMaterialColorConfig.getInputHintMaterialColor(), notificationMaterialColorConfig.getButtonBgMaterialColor(), notificationMaterialColorConfig.getCommonTextMaterialColor(), notificationMaterialColorConfig.getCommonTextMaterialColor(), notificationMaterialColorConfig.getProgressFgMaterialColor(), notificationMaterialColorConfig.getProgressBgMaterialColor(), notificationMaterialColorConfig.getCommonTextMaterialColor(), notificationMaterialColorConfig.getSettingIconMaterialColor(), notificationMaterialColorConfig.getButtonTextMaterialColorFilter());
        }

        public final NotificationColorPalette normalDark() {
            NotificationMaterialColorConfig notificationMaterialColorConfig = NotificationMaterialColorConfig.INSTANCE;
            return new NotificationColorPalette(notificationMaterialColorConfig.getCouiColorPrimaryNeutralDark(), notificationMaterialColorConfig.getCouiColorSecondaryNeutralDark(), notificationMaterialColorConfig.getCouiColorLabelPrimaryDark(), notificationMaterialColorConfig.getCouiColorLabelSecondaryDark(), notificationMaterialColorConfig.getCouiColorButtonSubDisableDark(), notificationMaterialColorConfig.getNotificationIconColorDark(), notificationMaterialColorConfig.getDefaultNotificationIconFilterColorDark(), notificationMaterialColorConfig.getProgressFgNormalColor(), notificationMaterialColorConfig.getCouiColorContainer16Dark(), notificationMaterialColorConfig.getSmallIconColorDark(), notificationMaterialColorConfig.getSettingIconColorDark(), notificationMaterialColorConfig.getCouiColorPrimaryNeutralFilterDark());
        }

        public final NotificationColorPalette normalLight() {
            NotificationMaterialColorConfig notificationMaterialColorConfig = NotificationMaterialColorConfig.INSTANCE;
            return new NotificationColorPalette(notificationMaterialColorConfig.getCouiColorPrimaryNeutralLight(), notificationMaterialColorConfig.getCouiColorSecondaryNeutralLight(), notificationMaterialColorConfig.getCouiColorLabelPrimaryLight(), notificationMaterialColorConfig.getCouiColorLabelSecondaryLight(), notificationMaterialColorConfig.getCouiColorButtonSubDisableLight(), notificationMaterialColorConfig.getNotificationIconColorLight(), notificationMaterialColorConfig.getDefaultNotificationIconFilterColorLight(), notificationMaterialColorConfig.getProgressFgNormalColor(), notificationMaterialColorConfig.getCouiColorContainer16Light(), notificationMaterialColorConfig.getSmallIconColorLight(), notificationMaterialColorConfig.getSettingIconColorLight(), notificationMaterialColorConfig.getCouiColorPrimaryNeutralFilterLight());
        }
    }

    public NotificationColorPalette(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, PorterDuffColorFilter porterDuffColorFilter) {
        this.primaryColor = i;
        this.secondaryColor = i2;
        this.primaryLabelColor = i3;
        this.secondaryColorLabel = i4;
        this.buttonBackgroundColor = i5;
        this.imageViewFilterColor = i6;
        this.iconFilterColor = i7;
        this.processForeground = i8;
        this.processBackground = i9;
        this.smallIconColor = i10;
        this.settingIconMaterialColor = i11;
        this.expandAreaFilterColor = porterDuffColorFilter;
    }

    public final PorterDuffColorFilter component12() {
        return this.expandAreaFilterColor;
    }

    public final NotificationColorPalette copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, PorterDuffColorFilter porterDuffColorFilter) {
        return new NotificationColorPalette(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, porterDuffColorFilter);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationColorPalette)) {
            return false;
        }
        NotificationColorPalette notificationColorPalette = (NotificationColorPalette) obj;
        return this.primaryColor == notificationColorPalette.primaryColor && this.secondaryColor == notificationColorPalette.secondaryColor && this.primaryLabelColor == notificationColorPalette.primaryLabelColor && this.secondaryColorLabel == notificationColorPalette.secondaryColorLabel && this.buttonBackgroundColor == notificationColorPalette.buttonBackgroundColor && this.imageViewFilterColor == notificationColorPalette.imageViewFilterColor && this.iconFilterColor == notificationColorPalette.iconFilterColor && this.processForeground == notificationColorPalette.processForeground && this.processBackground == notificationColorPalette.processBackground && this.smallIconColor == notificationColorPalette.smallIconColor && this.settingIconMaterialColor == notificationColorPalette.settingIconMaterialColor && Intrinsics.areEqual(this.expandAreaFilterColor, notificationColorPalette.expandAreaFilterColor);
    }

    public final int getButtonBackgroundColor() {
        return this.buttonBackgroundColor;
    }

    public final PorterDuffColorFilter getExpandAreaFilterColor() {
        return this.expandAreaFilterColor;
    }

    public final int getIconFilterColor() {
        return this.iconFilterColor;
    }

    public final int getImageViewFilterColor() {
        return this.imageViewFilterColor;
    }

    public final int getPrimaryColor() {
        return this.primaryColor;
    }

    public final int getPrimaryLabelColor() {
        return this.primaryLabelColor;
    }

    public final int getProcessBackground() {
        return this.processBackground;
    }

    public final int getProcessForeground() {
        return this.processForeground;
    }

    public final int getSecondaryColor() {
        return this.secondaryColor;
    }

    public final int getSecondaryColorLabel() {
        return this.secondaryColorLabel;
    }

    public final int getSettingIconMaterialColor() {
        return this.settingIconMaterialColor;
    }

    public final int getSmallIconColor() {
        return this.smallIconColor;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.settingIconMaterialColor, MonoSpline$$ExternalSyntheticOutline0.m(this.smallIconColor, MonoSpline$$ExternalSyntheticOutline0.m(this.processBackground, MonoSpline$$ExternalSyntheticOutline0.m(this.processForeground, MonoSpline$$ExternalSyntheticOutline0.m(this.iconFilterColor, MonoSpline$$ExternalSyntheticOutline0.m(this.imageViewFilterColor, MonoSpline$$ExternalSyntheticOutline0.m(this.buttonBackgroundColor, MonoSpline$$ExternalSyntheticOutline0.m(this.secondaryColorLabel, MonoSpline$$ExternalSyntheticOutline0.m(this.primaryLabelColor, MonoSpline$$ExternalSyntheticOutline0.m(this.secondaryColor, Integer.hashCode(this.primaryColor) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        PorterDuffColorFilter porterDuffColorFilter = this.expandAreaFilterColor;
        return iM + (porterDuffColorFilter == null ? 0 : porterDuffColorFilter.hashCode());
    }

    public String toString() {
        PorterDuffColorFilter porterDuffColorFilter = this.expandAreaFilterColor;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("NotificationColorPalette(primaryColor=", this.primaryColor, this.secondaryColor, ", secondaryColor=", ", primaryLabelColor=");
        RectList$$ExternalSyntheticOutline0.m(this.primaryLabelColor, this.secondaryColorLabel, ", secondaryColorLabel=", ", buttonBackgroundColor=", sbM);
        RectList$$ExternalSyntheticOutline0.m(this.buttonBackgroundColor, this.imageViewFilterColor, ", imageViewFilterColor=", ", iconFilterColor=", sbM);
        RectList$$ExternalSyntheticOutline0.m(this.iconFilterColor, this.processForeground, ", processForeground=", ", processBackground=", sbM);
        RectList$$ExternalSyntheticOutline0.m(this.processBackground, this.smallIconColor, ", smallIconColor=", ", settingIconMaterialColor=", sbM);
        sbM.append(this.settingIconMaterialColor);
        sbM.append(", expandAreaFilterColor=");
        sbM.append(porterDuffColorFilter);
        sbM.append(")");
        return sbM.toString();
    }
}
