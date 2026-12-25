package com.oplus.systemui.notification.row.material;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.core.graphics.ColorUtils;
import com.android.systemui.keyboard.backlight.ui.view.KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationColorTransitionPalette {
    public static final Companion Companion = new Companion();
    private static final NotificationColorTransitionPalette transitionPalette = new NotificationColorTransitionPalette(0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
    public int actionButtonTextColor;
    public int bodyTextColor;
    public int buttonBackgroundColor;
    public int dragViewColor;
    public int editHintColor;
    public int iconFilterColor;
    public int imageActionColor;
    public int primaryColor;
    public int processBackground;
    public int processForeground;
    public float progress;
    public int secondaryColor;
    public int smallIconColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static int blendArgb(float f, int i, int i2) {
            return i == i2 ? i : ColorUtils.blendARGB(i, i2, f);
        }

        public final NotificationColorTransitionPalette getTransitionPalette() {
            return NotificationColorTransitionPalette.transitionPalette;
        }
    }

    public NotificationColorTransitionPalette(float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.progress = f;
        this.primaryColor = i;
        this.secondaryColor = i2;
        this.buttonBackgroundColor = i3;
        this.processBackground = i4;
        this.processForeground = i5;
        this.bodyTextColor = i6;
        this.actionButtonTextColor = i7;
        this.editHintColor = i8;
        this.imageActionColor = i9;
        this.dragViewColor = i10;
        this.smallIconColor = i11;
        this.iconFilterColor = i12;
    }

    public final NotificationColorTransitionPalette copy(float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        return new NotificationColorTransitionPalette(f, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationColorTransitionPalette)) {
            return false;
        }
        NotificationColorTransitionPalette notificationColorTransitionPalette = (NotificationColorTransitionPalette) obj;
        return Float.compare(this.progress, notificationColorTransitionPalette.progress) == 0 && this.primaryColor == notificationColorTransitionPalette.primaryColor && this.secondaryColor == notificationColorTransitionPalette.secondaryColor && this.buttonBackgroundColor == notificationColorTransitionPalette.buttonBackgroundColor && this.processBackground == notificationColorTransitionPalette.processBackground && this.processForeground == notificationColorTransitionPalette.processForeground && this.bodyTextColor == notificationColorTransitionPalette.bodyTextColor && this.actionButtonTextColor == notificationColorTransitionPalette.actionButtonTextColor && this.editHintColor == notificationColorTransitionPalette.editHintColor && this.imageActionColor == notificationColorTransitionPalette.imageActionColor && this.dragViewColor == notificationColorTransitionPalette.dragViewColor && this.smallIconColor == notificationColorTransitionPalette.smallIconColor && this.iconFilterColor == notificationColorTransitionPalette.iconFilterColor;
    }

    public final int getActionButtonTextColor() {
        return this.actionButtonTextColor;
    }

    public final int getBodyTextColor() {
        return this.bodyTextColor;
    }

    public final int getButtonBackgroundColor() {
        return this.buttonBackgroundColor;
    }

    public final int getDragViewColor() {
        return this.dragViewColor;
    }

    public final int getEditHintColor() {
        return this.editHintColor;
    }

    public final int getIconFilterColor() {
        return this.iconFilterColor;
    }

    public final int getImageActionColor() {
        return this.imageActionColor;
    }

    public final int getPrimaryColor() {
        return this.primaryColor;
    }

    public final int getProcessBackground() {
        return this.processBackground;
    }

    public final int getProcessForeground() {
        return this.processForeground;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final int getSecondaryColor() {
        return this.secondaryColor;
    }

    public final int getSmallIconColor() {
        return this.smallIconColor;
    }

    public final int hashCode() {
        return Integer.hashCode(this.iconFilterColor) + MonoSpline$$ExternalSyntheticOutline0.m(this.smallIconColor, MonoSpline$$ExternalSyntheticOutline0.m(this.dragViewColor, MonoSpline$$ExternalSyntheticOutline0.m(this.imageActionColor, MonoSpline$$ExternalSyntheticOutline0.m(this.editHintColor, MonoSpline$$ExternalSyntheticOutline0.m(this.actionButtonTextColor, MonoSpline$$ExternalSyntheticOutline0.m(this.bodyTextColor, MonoSpline$$ExternalSyntheticOutline0.m(this.processForeground, MonoSpline$$ExternalSyntheticOutline0.m(this.processBackground, MonoSpline$$ExternalSyntheticOutline0.m(this.buttonBackgroundColor, MonoSpline$$ExternalSyntheticOutline0.m(this.secondaryColor, MonoSpline$$ExternalSyntheticOutline0.m(this.primaryColor, Float.hashCode(this.progress) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setActionButtonTextColor(int i) {
        this.actionButtonTextColor = i;
    }

    public final void setBodyTextColor(int i) {
        this.bodyTextColor = i;
    }

    public final void setButtonBackgroundColor(int i) {
        this.buttonBackgroundColor = i;
    }

    public final void setDragViewColor(int i) {
        this.dragViewColor = i;
    }

    public final void setEditHintColor(int i) {
        this.editHintColor = i;
    }

    public final void setIconFilterColor(int i) {
        this.iconFilterColor = i;
    }

    public final void setImageActionColor(int i) {
        this.imageActionColor = i;
    }

    public final void setPrimaryColor(int i) {
        this.primaryColor = i;
    }

    public final void setProcessBackground(int i) {
        this.processBackground = i;
    }

    public final void setProcessForeground(int i) {
        this.processForeground = i;
    }

    public final void setProgress(float f) {
        this.progress = f;
    }

    public final void setSecondaryColor(int i) {
        this.secondaryColor = i;
    }

    public final void setSmallIconColor(int i) {
        this.smallIconColor = i;
    }

    public String toString() {
        float f = this.progress;
        int i = this.primaryColor;
        int i2 = this.secondaryColor;
        int i3 = this.buttonBackgroundColor;
        int i4 = this.processBackground;
        int i5 = this.processForeground;
        int i6 = this.bodyTextColor;
        int i7 = this.actionButtonTextColor;
        int i8 = this.editHintColor;
        int i9 = this.imageActionColor;
        int i10 = this.dragViewColor;
        int i11 = this.smallIconColor;
        int i12 = this.iconFilterColor;
        StringBuilder sbM = KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0.m(f, i, "NotificationColorTransitionPalette(progress=", ", primaryColor=", ", secondaryColor=");
        RectList$$ExternalSyntheticOutline0.m(i2, i3, ", buttonBackgroundColor=", ", processBackground=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i4, i5, ", processForeground=", ", bodyTextColor=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i6, i7, ", actionButtonTextColor=", ", editHintColor=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i8, i9, ", imageActionColor=", ", dragViewColor=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i10, i11, ", smallIconColor=", ", iconFilterColor=", sbM);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(i12, ")", sbM);
    }

    public final void update(MaterialColorMode materialColorMode, MaterialColorMode materialColorMode2, NotificationColorPalette notificationColorPalette, NotificationColorPalette notificationColorPalette2, float f) {
        this.progress = f;
        Companion companion = Companion;
        int primaryColor = notificationColorPalette.getPrimaryColor();
        int primaryColor2 = notificationColorPalette2.getPrimaryColor();
        companion.getClass();
        this.primaryColor = Companion.blendArgb(f, primaryColor, primaryColor2);
        this.secondaryColor = Companion.blendArgb(f, notificationColorPalette.getSecondaryColor(), notificationColorPalette2.getSecondaryColor());
        this.buttonBackgroundColor = Companion.blendArgb(f, notificationColorPalette.getButtonBackgroundColor(), notificationColorPalette2.getButtonBackgroundColor());
        this.processBackground = Companion.blendArgb(f, notificationColorPalette.getProcessBackground(), notificationColorPalette2.getProcessBackground());
        this.processForeground = Companion.blendArgb(f, notificationColorPalette.getProcessForeground(), notificationColorPalette2.getProcessForeground());
        MaterialColorMode materialColorMode3 = MaterialColorMode.MATERIAL;
        this.bodyTextColor = Companion.blendArgb(f, materialColorMode == materialColorMode3 ? notificationColorPalette.getPrimaryColor() : notificationColorPalette.getSecondaryColor(), materialColorMode2 == materialColorMode3 ? notificationColorPalette2.getPrimaryColor() : notificationColorPalette2.getSecondaryColor());
        this.actionButtonTextColor = Companion.blendArgb(f, materialColorMode == materialColorMode3 ? notificationColorPalette.getPrimaryLabelColor() : notificationColorPalette.getPrimaryColor(), materialColorMode2 == materialColorMode3 ? notificationColorPalette2.getPrimaryLabelColor() : notificationColorPalette2.getPrimaryColor());
        this.editHintColor = Companion.blendArgb(f, materialColorMode == materialColorMode3 ? notificationColorPalette.getSecondaryColorLabel() : notificationColorPalette.getSecondaryColor(), materialColorMode2 == materialColorMode3 ? notificationColorPalette2.getSecondaryColorLabel() : notificationColorPalette2.getSecondaryColor());
        this.imageActionColor = Companion.blendArgb(f, materialColorMode == materialColorMode3 ? notificationColorPalette.getPrimaryColor() : notificationColorPalette.getImageViewFilterColor(), materialColorMode2 == materialColorMode3 ? notificationColorPalette2.getPrimaryColor() : notificationColorPalette2.getImageViewFilterColor());
        this.dragViewColor = Companion.blendArgb(f, materialColorMode == materialColorMode3 ? notificationColorPalette.getSecondaryColor() : notificationColorPalette.getProcessBackground(), materialColorMode2 == materialColorMode3 ? notificationColorPalette2.getSecondaryColor() : notificationColorPalette2.getProcessBackground());
        this.smallIconColor = Companion.blendArgb(f, materialColorMode == materialColorMode3 ? notificationColorPalette.getPrimaryColor() : notificationColorPalette.getSmallIconColor(), materialColorMode2 == materialColorMode3 ? notificationColorPalette2.getPrimaryColor() : notificationColorPalette2.getSmallIconColor());
        this.iconFilterColor = Companion.blendArgb(f, materialColorMode == materialColorMode3 ? notificationColorPalette.getPrimaryColor() : notificationColorPalette.getIconFilterColor(), materialColorMode2 == materialColorMode3 ? notificationColorPalette2.getPrimaryColor() : notificationColorPalette2.getIconFilterColor());
    }
}
