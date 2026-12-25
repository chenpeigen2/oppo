package com.oplus.anim.animation.keyframe;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.oplus.anim.value.EffectiveValueCallback;
import com.oplus.anim.value.Keyframe;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PathKeyframeAnimation extends KeyframeAnimation {
    public PathMeasure pathMeasure;
    public PathKeyframe pathMeasureKeyframe;
    public PointF point;
    public float[] pos;

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f) {
        float f2;
        float[] fArr = this.pos;
        PathKeyframe pathKeyframe = (PathKeyframe) keyframe;
        Path path = pathKeyframe.getPath();
        if (path == null) {
            return (PointF) keyframe.startValue;
        }
        EffectiveValueCallback effectiveValueCallback = this.valueCallback;
        if (effectiveValueCallback != null) {
            f2 = f;
            PointF pointF = (PointF) effectiveValueCallback.getValueInternal(pathKeyframe.startFrame, pathKeyframe.endFrame.floatValue(), (PointF) pathKeyframe.startValue, (PointF) pathKeyframe.endValue, getLinearCurrentKeyframeProgress(), f2, getProgress());
            if (pointF != null) {
                return pointF;
            }
        } else {
            f2 = f;
        }
        if (this.pathMeasureKeyframe != pathKeyframe) {
            this.pathMeasure.setPath(path, false);
            this.pathMeasureKeyframe = pathKeyframe;
        }
        PathMeasure pathMeasure = this.pathMeasure;
        pathMeasure.getPosTan(pathMeasure.getLength() * f2, fArr, null);
        this.point.set(fArr[0], fArr[1]);
        return this.point;
    }
}
