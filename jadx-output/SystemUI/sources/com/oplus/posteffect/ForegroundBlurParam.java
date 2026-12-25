package com.oplus.posteffect;

import android.graphics.BlendMode;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.oplus.posteffect.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ForegroundBlurParam {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ForegroundBlurParam";
    public final int blendColorA;
    public final int blendColorB;
    public final int blendMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public ForegroundBlurParam(int i, int i2, int i3) {
        this.blendMode = i;
        this.blendColorA = i2;
        this.blendColorB = i3;
    }

    public final ForegroundBlurParam copy(int i, int i2, int i3) {
        return new ForegroundBlurParam(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ForegroundBlurParam)) {
            return false;
        }
        ForegroundBlurParam foregroundBlurParam = (ForegroundBlurParam) obj;
        return this.blendMode == foregroundBlurParam.blendMode && this.blendColorA == foregroundBlurParam.blendColorA && this.blendColorB == foregroundBlurParam.blendColorB;
    }

    public final int getBlendColorA() {
        return this.blendColorA;
    }

    public final int getBlendColorB() {
        return this.blendColorB;
    }

    public final int getBlendMode() {
        return this.blendMode;
    }

    public final BlendMode getBlendModeA() {
        int i = this.blendMode;
        if (i == 1) {
            return BlendMode.LUMINOSITY;
        }
        if (i == 2) {
            return BlendMode.COLOR_DODGE;
        }
        if (i == 3) {
            return BlendMode.OVERLAY;
        }
        if (i == 4) {
            return BlendMode.LUMINOSITY;
        }
        Log.w(TAG, "[getBlendModeA] illegal blend mode=" + i);
        return null;
    }

    public final BlendMode getBlendModeB() {
        int i = this.blendMode;
        if (i == 1) {
            return BlendMode.COLOR_DODGE;
        }
        if (i != 2 && i != 3) {
            if (i == 4) {
                return BlendMode.OVERLAY;
            }
            Log.w(TAG, "[getBlendModeB] illegal blend mode=" + i);
            return null;
        }
        return BlendMode.LUMINOSITY;
    }

    public final int hashCode() {
        return Integer.hashCode(this.blendColorB) + MonoSpline$$ExternalSyntheticOutline0.m(this.blendColorA, Integer.hashCode(this.blendMode) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ForegroundBlurParam(blendMode=");
        sb.append(this.blendMode);
        sb.append(", blendColorA=");
        sb.append(this.blendColorA);
        sb.append(", blendColorB=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.blendColorB, ')');
    }
}
