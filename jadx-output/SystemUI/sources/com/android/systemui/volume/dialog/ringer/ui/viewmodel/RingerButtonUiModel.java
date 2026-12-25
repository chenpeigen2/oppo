package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import android.R;
import android.content.Context;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RingerButtonUiModel {
    public static final Companion Companion = new Companion();
    public final int backgroundColor;
    public final int cornerRadius;
    public final int tintColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final RingerButtonUiModel getSelectedButton(Context context) {
            return new RingerButtonUiModel(context.getColor(R.color.primary_text_default_material_dark), context.getColor(R.color.profile_badge_2), context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.volume_dialog_ringer_selected_button_background_radius));
        }

        public final RingerButtonUiModel getUnselectedButton(Context context) {
            return new RingerButtonUiModel(context.getColor(R.color.primary_text_holo_light), context.getColor(R.color.search_url_text), context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.volume_dialog_background_square_corner_radius));
        }
    }

    public RingerButtonUiModel(int i, int i2, int i3) {
        this.tintColor = i;
        this.backgroundColor = i2;
        this.cornerRadius = i3;
    }

    public final RingerButtonUiModel copy(int i, int i2, int i3) {
        return new RingerButtonUiModel(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RingerButtonUiModel)) {
            return false;
        }
        RingerButtonUiModel ringerButtonUiModel = (RingerButtonUiModel) obj;
        return this.tintColor == ringerButtonUiModel.tintColor && this.backgroundColor == ringerButtonUiModel.backgroundColor && this.cornerRadius == ringerButtonUiModel.cornerRadius;
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final int getCornerRadius() {
        return this.cornerRadius;
    }

    public final int getTintColor() {
        return this.tintColor;
    }

    public final int hashCode() {
        return Integer.hashCode(this.cornerRadius) + MonoSpline$$ExternalSyntheticOutline0.m(this.backgroundColor, Integer.hashCode(this.tintColor) * 31, 31);
    }

    public String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.cornerRadius, ")", FloatList$$ExternalSyntheticOutline0.m("RingerButtonUiModel(tintColor=", this.tintColor, this.backgroundColor, ", backgroundColor=", ", cornerRadius="));
    }
}
