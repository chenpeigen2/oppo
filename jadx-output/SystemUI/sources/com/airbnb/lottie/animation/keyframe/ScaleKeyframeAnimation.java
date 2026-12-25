package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.ScaleXY;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ScaleKeyframeAnimation extends KeyframeAnimation {
    public ScaleXY scaleXY;

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f) {
        Object obj;
        float f2;
        ScaleXY scaleXY = this.scaleXY;
        Object obj2 = keyframe.startValue;
        if (obj2 == null || (obj = keyframe.endValue) == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Missing values for keyframe.");
            return null;
        }
        ScaleXY scaleXY2 = (ScaleXY) obj2;
        ScaleXY scaleXY3 = (ScaleXY) obj;
        LottieValueCallback lottieValueCallback = this.valueCallback;
        if (lottieValueCallback != null) {
            f2 = f;
            ScaleXY scaleXY4 = (ScaleXY) lottieValueCallback.getValueInternal(keyframe.startFrame, keyframe.endFrame.floatValue(), scaleXY2, scaleXY3, f2, getLinearCurrentKeyframeProgress(), getProgress());
            if (scaleXY4 != null) {
                return scaleXY4;
            }
        } else {
            f2 = f;
        }
        float fLerp = MiscUtils.lerp(scaleXY2.getScaleX(), scaleXY3.getScaleX(), f2);
        float fLerp2 = MiscUtils.lerp(scaleXY2.getScaleY(), scaleXY3.getScaleY(), f2);
        scaleXY.scaleX = fLerp;
        scaleXY.scaleY = fLerp2;
        return scaleXY;
    }
}
