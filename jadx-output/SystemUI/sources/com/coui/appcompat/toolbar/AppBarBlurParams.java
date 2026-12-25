package com.coui.appcompat.toolbar;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppBarBlurParams {
    public static final Companion Companion = new Companion(null);
    private float endBlurRadius;
    private float gradientAlpha0;
    private float gradientAlpha1;
    private float gradientAlpha2;
    private float gradientBlurSpeed;
    private float gradientPos0;
    private float gradientPos1;
    private float gradientPos2;
    private float normalBackgroundAlphaFraction;
    private float normalBlurRadiusPx;
    private float startBlurRadius;

    public /* synthetic */ AppBarBlurParams(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 30.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 3.0f : f3, (i & 8) != 0 ? 0.0f : f4, (i & 16) != 0 ? 0.4f : f5, (i & 32) != 0 ? 1.0f : f6, (i & 64) != 0 ? 0.0f : f7, (i & 128) != 0 ? 0.7f : f8, (i & 256) != 0 ? 1.0f : f9, (i & 512) != 0 ? 50.0f : f10, (i & 1024) != 0 ? 0.8f : f11);
    }

    public static /* synthetic */ AppBarBlurParams copy$default(AppBarBlurParams appBarBlurParams, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, int i, Object obj) {
        if ((i & 1) != 0) {
            f = appBarBlurParams.startBlurRadius;
        }
        if ((i & 2) != 0) {
            f2 = appBarBlurParams.endBlurRadius;
        }
        if ((i & 4) != 0) {
            f3 = appBarBlurParams.gradientBlurSpeed;
        }
        if ((i & 8) != 0) {
            f4 = appBarBlurParams.gradientPos0;
        }
        if ((i & 16) != 0) {
            f5 = appBarBlurParams.gradientPos1;
        }
        if ((i & 32) != 0) {
            f6 = appBarBlurParams.gradientPos2;
        }
        if ((i & 64) != 0) {
            f7 = appBarBlurParams.gradientAlpha0;
        }
        if ((i & 128) != 0) {
            f8 = appBarBlurParams.gradientAlpha1;
        }
        if ((i & 256) != 0) {
            f9 = appBarBlurParams.gradientAlpha2;
        }
        if ((i & 512) != 0) {
            f10 = appBarBlurParams.normalBlurRadiusPx;
        }
        if ((i & 1024) != 0) {
            f11 = appBarBlurParams.normalBackgroundAlphaFraction;
        }
        float f12 = f10;
        float f13 = f11;
        float f14 = f8;
        float f15 = f9;
        float f16 = f6;
        float f17 = f7;
        float f18 = f5;
        float f19 = f3;
        return appBarBlurParams.copy(f, f2, f19, f4, f18, f16, f17, f14, f15, f12, f13);
    }

    public static /* synthetic */ void getEndBlurRadius$annotations() {
    }

    public static /* synthetic */ void getGradientAlpha0$annotations() {
    }

    public static /* synthetic */ void getGradientAlpha1$annotations() {
    }

    public static /* synthetic */ void getGradientAlpha2$annotations() {
    }

    public static /* synthetic */ void getGradientBlurSpeed$annotations() {
    }

    public static /* synthetic */ void getGradientPos0$annotations() {
    }

    public static /* synthetic */ void getGradientPos1$annotations() {
    }

    public static /* synthetic */ void getGradientPos2$annotations() {
    }

    public static /* synthetic */ void getNormalBackgroundAlphaFraction$annotations() {
    }

    public static /* synthetic */ void getNormalBlurRadiusPx$annotations() {
    }

    public static /* synthetic */ void getStartBlurRadius$annotations() {
    }

    public final float component1() {
        return this.startBlurRadius;
    }

    public final float component10() {
        return this.normalBlurRadiusPx;
    }

    public final float component11() {
        return this.normalBackgroundAlphaFraction;
    }

    public final float component2() {
        return this.endBlurRadius;
    }

    public final float component3() {
        return this.gradientBlurSpeed;
    }

    public final float component4() {
        return this.gradientPos0;
    }

    public final float component5() {
        return this.gradientPos1;
    }

    public final float component6() {
        return this.gradientPos2;
    }

    public final float component7() {
        return this.gradientAlpha0;
    }

    public final float component8() {
        return this.gradientAlpha1;
    }

    public final float component9() {
        return this.gradientAlpha2;
    }

    public final AppBarBlurParams copy(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        return new AppBarBlurParams(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBarBlurParams)) {
            return false;
        }
        AppBarBlurParams appBarBlurParams = (AppBarBlurParams) obj;
        return Float.compare(this.startBlurRadius, appBarBlurParams.startBlurRadius) == 0 && Float.compare(this.endBlurRadius, appBarBlurParams.endBlurRadius) == 0 && Float.compare(this.gradientBlurSpeed, appBarBlurParams.gradientBlurSpeed) == 0 && Float.compare(this.gradientPos0, appBarBlurParams.gradientPos0) == 0 && Float.compare(this.gradientPos1, appBarBlurParams.gradientPos1) == 0 && Float.compare(this.gradientPos2, appBarBlurParams.gradientPos2) == 0 && Float.compare(this.gradientAlpha0, appBarBlurParams.gradientAlpha0) == 0 && Float.compare(this.gradientAlpha1, appBarBlurParams.gradientAlpha1) == 0 && Float.compare(this.gradientAlpha2, appBarBlurParams.gradientAlpha2) == 0 && Float.compare(this.normalBlurRadiusPx, appBarBlurParams.normalBlurRadiusPx) == 0 && Float.compare(this.normalBackgroundAlphaFraction, appBarBlurParams.normalBackgroundAlphaFraction) == 0;
    }

    public final float getEndBlurRadius() {
        return this.endBlurRadius;
    }

    public final float getGradientAlpha0() {
        return this.gradientAlpha0;
    }

    public final float getGradientAlpha1() {
        return this.gradientAlpha1;
    }

    public final float getGradientAlpha2() {
        return this.gradientAlpha2;
    }

    public final float getGradientBlurSpeed() {
        return this.gradientBlurSpeed;
    }

    public final float getGradientPos0() {
        return this.gradientPos0;
    }

    public final float getGradientPos1() {
        return this.gradientPos1;
    }

    public final float getGradientPos2() {
        return this.gradientPos2;
    }

    public final float getNormalBackgroundAlphaFraction() {
        return this.normalBackgroundAlphaFraction;
    }

    public final float getNormalBlurRadiusPx() {
        return this.normalBlurRadiusPx;
    }

    public final float getStartBlurRadius() {
        return this.startBlurRadius;
    }

    public int hashCode() {
        return Float.hashCode(this.normalBackgroundAlphaFraction) + ChangeSize$$ExternalSyntheticOutline0.m(this.normalBlurRadiusPx, ChangeSize$$ExternalSyntheticOutline0.m(this.gradientAlpha2, ChangeSize$$ExternalSyntheticOutline0.m(this.gradientAlpha1, ChangeSize$$ExternalSyntheticOutline0.m(this.gradientAlpha0, ChangeSize$$ExternalSyntheticOutline0.m(this.gradientPos2, ChangeSize$$ExternalSyntheticOutline0.m(this.gradientPos1, ChangeSize$$ExternalSyntheticOutline0.m(this.gradientPos0, ChangeSize$$ExternalSyntheticOutline0.m(this.gradientBlurSpeed, ChangeSize$$ExternalSyntheticOutline0.m(this.endBlurRadius, Float.hashCode(this.startBlurRadius) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setEndBlurRadius(float f) {
        this.endBlurRadius = f;
    }

    public final void setGradientAlpha0(float f) {
        this.gradientAlpha0 = f;
    }

    public final void setGradientAlpha1(float f) {
        this.gradientAlpha1 = f;
    }

    public final void setGradientAlpha2(float f) {
        this.gradientAlpha2 = f;
    }

    public final void setGradientBlurSpeed(float f) {
        this.gradientBlurSpeed = f;
    }

    public final void setGradientPos0(float f) {
        this.gradientPos0 = f;
    }

    public final void setGradientPos1(float f) {
        this.gradientPos1 = f;
    }

    public final void setGradientPos2(float f) {
        this.gradientPos2 = f;
    }

    public final void setNormalBackgroundAlphaFraction(float f) {
        this.normalBackgroundAlphaFraction = f;
    }

    public final void setNormalBlurRadiusPx(float f) {
        this.normalBlurRadiusPx = f;
    }

    public final void setStartBlurRadius(float f) {
        this.startBlurRadius = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AppBarBlurParams(startBlurRadius=");
        sb.append(this.startBlurRadius);
        sb.append(", endBlurRadius=");
        sb.append(this.endBlurRadius);
        sb.append(", gradientBlurSpeed=");
        sb.append(this.gradientBlurSpeed);
        sb.append(", gradientPos0=");
        sb.append(this.gradientPos0);
        sb.append(", gradientPos1=");
        sb.append(this.gradientPos1);
        sb.append(", gradientPos2=");
        sb.append(this.gradientPos2);
        sb.append(", gradientAlpha0=");
        sb.append(this.gradientAlpha0);
        sb.append(", gradientAlpha1=");
        sb.append(this.gradientAlpha1);
        sb.append(", gradientAlpha2=");
        sb.append(this.gradientAlpha2);
        sb.append(", normalBlurRadiusPx=");
        sb.append(this.normalBlurRadiusPx);
        sb.append(", normalBackgroundAlphaFraction=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.normalBackgroundAlphaFraction, ')');
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AppBarBlurParams(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        this.startBlurRadius = f;
        this.endBlurRadius = f2;
        this.gradientBlurSpeed = f3;
        this.gradientPos0 = f4;
        this.gradientPos1 = f5;
        this.gradientPos2 = f6;
        this.gradientAlpha0 = f7;
        this.gradientAlpha1 = f8;
        this.gradientAlpha2 = f9;
        this.normalBlurRadiusPx = f10;
        this.normalBackgroundAlphaFraction = f11;
    }

    public AppBarBlurParams() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2047, null);
    }
}
