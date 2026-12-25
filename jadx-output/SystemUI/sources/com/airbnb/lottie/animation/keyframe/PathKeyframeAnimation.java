package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PathKeyframeAnimation extends KeyframeAnimation {
    public PathMeasure pathMeasure;
    public PathKeyframe pathMeasureKeyframe;
    public PointF point;
    public float[] pos;
    public float[] tangent;

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f) {
        float f2;
        float[] fArr = this.pos;
        float[] fArr2 = this.tangent;
        PathKeyframe pathKeyframe = (PathKeyframe) keyframe;
        Path path = pathKeyframe.getPath();
        LottieValueCallback lottieValueCallback = this.valueCallback;
        if (lottieValueCallback == null || keyframe.endFrame == null) {
            f2 = f;
        } else {
            f2 = f;
            PointF pointF = (PointF) lottieValueCallback.getValueInternal(pathKeyframe.startFrame, pathKeyframe.endFrame.floatValue(), (PointF) pathKeyframe.startValue, (PointF) pathKeyframe.endValue, getLinearCurrentKeyframeProgress(), f2, getProgress());
            if (pointF != null) {
                return pointF;
            }
        }
        if (path == null) {
            return (PointF) keyframe.startValue;
        }
        if (this.pathMeasureKeyframe != pathKeyframe) {
            this.pathMeasure.setPath(path, false);
            this.pathMeasureKeyframe = pathKeyframe;
        }
        float length = this.pathMeasure.getLength();
        float f3 = f2 * length;
        this.pathMeasure.getPosTan(f3, fArr, fArr2);
        this.point.set(fArr[0], fArr[1]);
        if (f3 < 0.0f) {
            this.point.offset(fArr2[0] * f3, fArr2[1] * f3);
        } else if (f3 > length) {
            float f4 = f3 - length;
            this.point.offset(fArr2[0] * f4, fArr2[1] * f4);
        }
        return this.point;
    }
}
