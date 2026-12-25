package com.oplus.posteffect;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Shader;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import com.oplus.posteffect.manager.BlurDrawableManager;
import com.oplus.posteffect.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BlurParam {
    public static final Companion Companion = new Companion();
    private BaseParam baseParam;
    private BlendParam blendParam;
    private final Rect blurArea;
    public int blurRadius;
    public int blurType;
    private PointF brightnessScope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public enum Wrapping {
        REPEAT(0),
        STRETCH(1),
        MIRRORED_REPEAT(2),
        BLACK(3);

        private final int value;

        Wrapping(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }

        public final Shader.TileMode toShaderTileMode() {
            int i = this.value;
            if (i == REPEAT.value) {
                return Shader.TileMode.REPEAT;
            }
            if (i == STRETCH.value) {
                return Shader.TileMode.CLAMP;
            }
            if (i != MIRRORED_REPEAT.value && i == BLACK.value) {
                return Shader.TileMode.DECAL;
            }
            return Shader.TileMode.MIRROR;
        }
    }

    public /* synthetic */ BlurParam(int i, int i2) {
        this(new BaseParam(1.0f, Wrapping.MIRRORED_REPEAT, -1), new BlendParam(), (i2 & 4) != 0 ? 0 : i, 0, new Rect(0, 0, 0, 0), new PointF(0.0f, 1.0f));
    }

    public static /* synthetic */ BlurParam copy$default(BlurParam blurParam, BlendParam blendParam, int i, int i2) {
        BaseParam baseParam = blurParam.baseParam;
        if ((i2 & 2) != 0) {
            blendParam = blurParam.blendParam;
        }
        BlendParam blendParam2 = blendParam;
        if ((i2 & 4) != 0) {
            i = blurParam.blurRadius;
        }
        return blurParam.copy(baseParam, blendParam2, i, blurParam.blurType, blurParam.blurArea, blurParam.brightnessScope);
    }

    public final BaseParam component1() {
        return this.baseParam;
    }

    public final BlendParam component2() {
        return this.blendParam;
    }

    public final Rect component5() {
        return this.blurArea;
    }

    public final PointF component6() {
        return this.brightnessScope;
    }

    public final BlurParam copy(BaseParam baseParam, BlendParam blendParam, int i, int i2, Rect rect, PointF pointF) {
        return new BlurParam(baseParam, blendParam, i, i2, rect, pointF);
    }

    public final void copyFrom(BlurParam blurParam) {
        this.baseParam.copyFrom(blurParam.baseParam);
        this.blendParam.copyFrom(blurParam.blendParam);
        this.blurType = blurParam.blurType;
        this.blurRadius = blurParam.blurRadius;
        this.blurArea.set(blurParam.blurArea);
        PointF pointF = this.brightnessScope;
        PointF pointF2 = blurParam.brightnessScope;
        pointF.set(pointF2.x, pointF2.y);
    }

    public final BlurParam detachedCopy$app_sdk_release() {
        BaseParam baseParam = this.baseParam;
        BaseParam baseParamCopy = baseParam.copy(baseParam.zoomScale, baseParam.wrappingType, baseParam.rotation);
        BlendParam blendParamCopy$default = BlendParam.copy$default(this.blendParam, 0, 0, 0, 0, 63);
        int i = this.blurRadius;
        int i2 = this.blurType;
        Rect rect = new Rect(this.blurArea);
        PointF pointF = this.brightnessScope;
        return new BlurParam(baseParamCopy, blendParamCopy$default, i, i2, rect, new PointF(pointF.x, pointF.y));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BlurParam)) {
            return false;
        }
        BlurParam blurParam = (BlurParam) obj;
        return Intrinsics.areEqual(this.baseParam, blurParam.baseParam) && Intrinsics.areEqual(this.blendParam, blurParam.blendParam) && this.blurRadius == blurParam.blurRadius && this.blurType == blurParam.blurType && Intrinsics.areEqual(this.blurArea, blurParam.blurArea) && Intrinsics.areEqual(this.brightnessScope, blurParam.brightnessScope);
    }

    public final BaseParam getBaseParam() {
        return this.baseParam;
    }

    public final BlendParam getBlendParam() {
        return this.blendParam;
    }

    public final Rect getBlurArea() {
        return this.blurArea;
    }

    public final int getBlurRadius() {
        return this.blurRadius;
    }

    public final int getBlurType() {
        return this.blurType;
    }

    public final PointF getBrightnessScope() {
        return this.brightnessScope;
    }

    public final Rect getCaptureRegion() {
        return new Rect(this.blurArea);
    }

    public final int getParamsSize() {
        return 30;
    }

    public final int hashCode() {
        return this.brightnessScope.hashCode() + EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.blurArea, MonoSpline$$ExternalSyntheticOutline0.m(this.blurType, MonoSpline$$ExternalSyntheticOutline0.m(this.blurRadius, (this.blendParam.hashCode() + (this.baseParam.hashCode() * 31)) * 31, 31), 31), 31);
    }

    public final boolean isDiffBlend(BlurParam blurParam) {
        return this.blendParam.isDiffBlend(blurParam.blendParam);
    }

    public final boolean isDiffBlur(BlurParam blurParam) {
        return (this.blurRadius == blurParam.blurRadius && this.blurType == blurParam.blurType && this.baseParam.getRotation() == blurParam.baseParam.getRotation() && Intrinsics.areEqual(this.blurArea, blurParam.blurArea)) ? false : true;
    }

    public final void setBaseParam(BaseParam baseParam) {
        this.baseParam = baseParam;
    }

    public final void setBlendParam(BlendParam blendParam) {
        this.blendParam = blendParam;
    }

    public final void setBlurRadius(int i) {
        this.blurRadius = i;
    }

    public final void setBlurType(int i) {
        this.blurType = i;
    }

    public final void setBrightnessScope(PointF pointF) {
        this.brightnessScope = pointF;
    }

    public final void setCaptureRegion(Rect rect) {
        if (rect == null || rect.isEmpty()) {
            this.blurArea.setEmpty();
        } else {
            this.blurArea.set(rect);
        }
    }

    public final void setForegroundBlendParams(ForegroundBlurParam foregroundBlurParam) {
        this.blendParam.setForegroundBlendParams(foregroundBlurParam);
    }

    public final void setMaterialParams(int i, int i2, int i3, Wrapping wrapping, float f, int i4) {
        BlendParam blendParam = this.blendParam;
        blendParam.blendMode = i;
        blendParam.blendColorA = i2;
        blendParam.blendColorB = i3;
        this.baseParam.setWrappingType(wrapping);
        this.baseParam.setZoomScale(f);
        this.baseParam.setRotation(i4);
    }

    public final float[] toFloatArray(boolean z) {
        int sBlendTypeValue = BlurDrawableManager.Companion.getSBlendTypeValue();
        boolean z2 = !Log.DEBUG || sBlendTypeValue == -1 ? !z : sBlendTypeValue == 2;
        float[] fArr = new float[30];
        if (z2) {
            this.blendParam.writeToFloatArray(fArr);
        }
        fArr[0] = this.blurType;
        fArr[1] = 1.0f;
        fArr[2] = this.blurRadius;
        Rect rect = this.blurArea;
        fArr[3] = rect.left;
        fArr[4] = rect.top;
        fArr[5] = rect.right;
        fArr[6] = rect.bottom;
        fArr[16] = this.baseParam.getWrappingType().getValue();
        fArr[17] = z2 ? this.baseParam.getZoomScale() : 1.0f;
        fArr[18] = this.baseParam.getRotation();
        PointF pointF = this.brightnessScope;
        fArr[28] = pointF.x;
        fArr[29] = pointF.y;
        return fArr;
    }

    public String toString() {
        return "BlurParam(baseParam=" + this.baseParam + ", blendParam=" + this.blendParam + ", blurRadius=" + this.blurRadius + ", blurType=" + this.blurType + ", blurArea=" + this.blurArea + ", brightnessScope=" + this.brightnessScope + ')';
    }

    public BlurParam(BaseParam baseParam, BlendParam blendParam, int i, int i2, Rect rect, PointF pointF) {
        this.baseParam = baseParam;
        this.blendParam = blendParam;
        this.blurRadius = i;
        this.blurType = i2;
        this.blurArea = rect;
        this.brightnessScope = pointF;
    }

    public BlurParam(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Rect rect, float f, Wrapping wrapping, int i9, PointF pointF) {
        this(new BaseParam(f, wrapping, i9), new BlendParam(i, i2, i3, i4, i5, i6), i7, i8, rect, pointF);
    }
}
