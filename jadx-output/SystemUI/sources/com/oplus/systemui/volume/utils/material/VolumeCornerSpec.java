package com.oplus.systemui.volume.utils.material;

import android.content.Context;
import android.view.View;
import com.android.systemui.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumeCornerSpec {
    public static final Companion Companion = new Companion();
    public final float cornerRadius;
    private final Float radiusWeight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final VolumeCornerSpec bar(Context context, float f, View view) {
            return new VolumeCornerSpec(f, null);
        }

        public final VolumeCornerSpec barViewRoot(Context context, float f, View view) {
            return new VolumeCornerSpec(f, Float.valueOf(view.getResources().getFloat(R.dimen.volume_vertical_row_radius_weight_os17)));
        }

        public final VolumeCornerSpec panel(float f) {
            return new VolumeCornerSpec(f, null);
        }

        public final VolumeCornerSpec progress(Context context, float f, View view) {
            return bar(context, f, view);
        }

        public final VolumeCornerSpec settingsButton(Context context) {
            return new VolumeCornerSpec(OplusVolumeSettingsButtonDrawableHelper.cornerRadiusPx(context), null);
        }

        public final VolumeCornerSpec sideAccessory(Context context) {
            return new VolumeCornerSpec(context.getResources().getDimension(R.dimen.volume_vertical_button_radius), null);
        }
    }

    public VolumeCornerSpec(float f, Float f2) {
        this.cornerRadius = f;
        this.radiusWeight = f2;
    }

    public final Float component2() {
        return this.radiusWeight;
    }

    public final VolumeCornerSpec copy(float f, Float f2) {
        return new VolumeCornerSpec(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeCornerSpec)) {
            return false;
        }
        VolumeCornerSpec volumeCornerSpec = (VolumeCornerSpec) obj;
        return Float.compare(this.cornerRadius, volumeCornerSpec.cornerRadius) == 0 && Intrinsics.areEqual((Object) this.radiusWeight, (Object) volumeCornerSpec.radiusWeight);
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final Float getPlatformRadiusWeight() {
        Float f = this.radiusWeight;
        if (f == null || f.floatValue() <= 0.0f) {
            return null;
        }
        return f;
    }

    public final Float getRadiusWeight() {
        return this.radiusWeight;
    }

    public final float getSmoothWeightForViewRoot() {
        Float f = this.radiusWeight;
        if (f != null) {
            if (f.floatValue() <= 0.0f) {
                f = null;
            }
            if (f != null) {
                return f.floatValue();
            }
        }
        return 0.0f;
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.cornerRadius) * 31;
        Float f = this.radiusWeight;
        return iHashCode + (f == null ? 0 : f.hashCode());
    }

    public String toString() {
        return "VolumeCornerSpec(cornerRadius=" + this.cornerRadius + ", radiusWeight=" + this.radiusWeight + ")";
    }
}
