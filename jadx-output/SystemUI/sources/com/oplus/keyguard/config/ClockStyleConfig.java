package com.oplus.keyguard.config;

import android.text.TextUtils;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.transition.Transitions;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplus.keyguard.compat.graphics.CompatTypeface;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ClockStyleConfig extends Config {
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_VERSION = 0;
    private final int clockStyle;
    private final int coloringType;
    private final int darkWallpaperColor;
    private final int extraMessageType;
    private final int lightWallpaperColor;
    private final int primaryColor;
    private final float[] primaryColorDepthHSL;
    private final String timeFamilyName;
    private final int timeFontWeight;
    private final int versionCode;

    public /* synthetic */ ClockStyleConfig(int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, float[] fArr, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i, (i9 & 2) != 0 ? CompatTypeface.DEFAULT_FAMILY : str, (i9 & 4) != 0 ? 500 : i2, (i9 & 8) != 0 ? 3 : i3, (i9 & 16) != 0 ? -1 : i4, (i9 & 32) != 0 ? -1 : i5, (i9 & 64) != 0 ? -1 : i6, (i9 & 128) != 0 ? 0 : i7, (i9 & 256) != 0 ? new float[]{0.0f, 0.0f, 1.0f} : fArr, (i9 & 512) != 0 ? 0 : i8);
    }

    public static /* synthetic */ ClockStyleConfig copy$default(ClockStyleConfig clockStyleConfig, int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, float[] fArr, int i8, int i9, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: copy");
            return null;
        }
        if ((i9 & 1) != 0) {
            i = clockStyleConfig.clockStyle;
        }
        if ((i9 & 2) != 0) {
            str = clockStyleConfig.timeFamilyName;
        }
        if ((i9 & 4) != 0) {
            i2 = clockStyleConfig.timeFontWeight;
        }
        if ((i9 & 8) != 0) {
            i3 = clockStyleConfig.coloringType;
        }
        if ((i9 & 16) != 0) {
            i4 = clockStyleConfig.primaryColor;
        }
        if ((i9 & 32) != 0) {
            i5 = clockStyleConfig.darkWallpaperColor;
        }
        if ((i9 & 64) != 0) {
            i6 = clockStyleConfig.lightWallpaperColor;
        }
        if ((i9 & 128) != 0) {
            i7 = clockStyleConfig.extraMessageType;
        }
        if ((i9 & 256) != 0) {
            fArr = clockStyleConfig.primaryColorDepthHSL;
        }
        if ((i9 & 512) != 0) {
            i8 = clockStyleConfig.versionCode;
        }
        float[] fArr2 = fArr;
        int i10 = i8;
        int i11 = i6;
        int i12 = i7;
        int i13 = i4;
        int i14 = i5;
        return clockStyleConfig.copy(i, str, i2, i3, i13, i14, i11, i12, fArr2, i10);
    }

    public final ClockStyleConfig copy(int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, float[] fArr, int i8) {
        return new ClockStyleConfig(i, str, i2, i3, i4, i5, i6, i7, fArr, i8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClockStyleConfig)) {
            return false;
        }
        ClockStyleConfig clockStyleConfig = (ClockStyleConfig) obj;
        return this.clockStyle == clockStyleConfig.clockStyle && TextUtils.equals(this.timeFamilyName, clockStyleConfig.timeFamilyName) && this.timeFontWeight == clockStyleConfig.timeFontWeight && this.coloringType == clockStyleConfig.coloringType && this.primaryColor == clockStyleConfig.primaryColor && this.darkWallpaperColor == clockStyleConfig.darkWallpaperColor && this.lightWallpaperColor == clockStyleConfig.lightWallpaperColor && this.extraMessageType == clockStyleConfig.extraMessageType && Arrays.equals(this.primaryColorDepthHSL, clockStyleConfig.primaryColorDepthHSL) && this.versionCode == clockStyleConfig.versionCode;
    }

    public final int getClockStyle() {
        return this.clockStyle;
    }

    public final int getColoringType() {
        return this.coloringType;
    }

    public final int getDarkWallpaperColor() {
        return this.darkWallpaperColor;
    }

    public final int getExtraMessageType() {
        return this.extraMessageType;
    }

    public final int getLightWallpaperColor() {
        return this.lightWallpaperColor;
    }

    public final int getPrimaryColor() {
        return this.primaryColor;
    }

    public final float[] getPrimaryColorDepthHSL() {
        return this.primaryColorDepthHSL;
    }

    public final String getTimeFamilyName() {
        return this.timeFamilyName;
    }

    public final int getTimeFontWeight() {
        return this.timeFontWeight;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.clockStyle) * 31;
        String str = this.timeFamilyName;
        return Integer.hashCode(this.versionCode) + DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.primaryColorDepthHSL, MonoSpline$$ExternalSyntheticOutline0.m(this.extraMessageType, MonoSpline$$ExternalSyntheticOutline0.m(this.lightWallpaperColor, MonoSpline$$ExternalSyntheticOutline0.m(this.darkWallpaperColor, MonoSpline$$ExternalSyntheticOutline0.m(this.primaryColor, MonoSpline$$ExternalSyntheticOutline0.m(this.coloringType, MonoSpline$$ExternalSyntheticOutline0.m(this.timeFontWeight, (iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        int i = this.clockStyle;
        String str = this.timeFamilyName;
        int i2 = this.timeFontWeight;
        int i3 = this.coloringType;
        int i4 = this.primaryColor;
        int i5 = this.darkWallpaperColor;
        int i6 = this.lightWallpaperColor;
        int i7 = this.extraMessageType;
        String string = Arrays.toString(this.primaryColorDepthHSL);
        int i8 = this.versionCode;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "clockStyle=", ", timeFamilyName=", str, ", timeFontWeight=");
        RectList$$ExternalSyntheticOutline0.m(i2, i3, ", coloringType=", ", primaryColor=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i4, i5, ", darkWallpaperColor=", ", lightWallpaperColor=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i6, i7, ", extraMessageType=", ", primaryColorDepthHSL=", sbM);
        sbM.append(string);
        sbM.append(", versionCode=");
        sbM.append(i8);
        return sbM.toString();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ClockStyleConfig() {
        this(0, null, 0, 0, 0, 0, 0, 0, null, 0, Transitions.TRANSIT_MOVE_LETTERBOX_REACHABILITY, null);
    }

    public ClockStyleConfig(int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, float[] fArr, int i8) {
        this.clockStyle = i;
        this.timeFamilyName = str;
        this.timeFontWeight = i2;
        this.coloringType = i3;
        this.primaryColor = i4;
        this.darkWallpaperColor = i5;
        this.lightWallpaperColor = i6;
        this.extraMessageType = i7;
        this.primaryColorDepthHSL = fArr;
        this.versionCode = i8;
    }
}
