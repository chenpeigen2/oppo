package androidx.core.animation;

import androidx.core.animation.Keyframe;
import androidx.core.animation.Keyframes;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class IntKeyframeSet extends KeyframeSet implements Keyframes.IntKeyframes {
    @Override // androidx.core.animation.KeyframeSet
    /* renamed from: clone */
    public final IntKeyframeSet mo4625clone() {
        List list = this.mKeyframes;
        int size = list.size();
        Keyframe.IntKeyframe[] intKeyframeArr = new Keyframe.IntKeyframe[size];
        for (int i = 0; i < size; i++) {
            intKeyframeArr[i] = (Keyframe.IntKeyframe) ((Keyframe) list.get(i)).m4627clone();
        }
        return new IntKeyframeSet(intKeyframeArr);
    }

    public final int getIntValue(float f) {
        int intValue;
        int intValue2;
        float f2;
        List list = this.mKeyframes;
        if (f <= 0.0f) {
            Keyframe.IntKeyframe intKeyframe = (Keyframe.IntKeyframe) list.get(0);
            Keyframe.IntKeyframe intKeyframe2 = (Keyframe.IntKeyframe) this.mKeyframes.get(1);
            intValue = intKeyframe.getIntValue();
            intValue2 = intKeyframe2.getIntValue();
            float fraction = intKeyframe.getFraction();
            float fraction2 = intKeyframe2.getFraction();
            Interpolator interpolator = intKeyframe2.getInterpolator();
            if (interpolator != null) {
                f = interpolator.getInterpolation(f);
            }
            f2 = (f - fraction) / (fraction2 - fraction);
            TypeEvaluator typeEvaluator = this.mEvaluator;
            if (typeEvaluator != null) {
                return ((Integer) typeEvaluator.evaluate(f2, Integer.valueOf(intValue), Integer.valueOf(intValue2))).intValue();
            }
        } else if (f >= 1.0f) {
            Keyframe.IntKeyframe intKeyframe3 = (Keyframe.IntKeyframe) list.get(this.mNumKeyframes - 2);
            Keyframe.IntKeyframe intKeyframe4 = (Keyframe.IntKeyframe) this.mKeyframes.get(this.mNumKeyframes - 1);
            intValue = intKeyframe3.getIntValue();
            intValue2 = intKeyframe4.getIntValue();
            float fraction3 = intKeyframe3.getFraction();
            float fraction4 = intKeyframe4.getFraction();
            Interpolator interpolator2 = intKeyframe4.getInterpolator();
            if (interpolator2 != null) {
                f = interpolator2.getInterpolation(f);
            }
            f2 = (f - fraction3) / (fraction4 - fraction3);
            TypeEvaluator typeEvaluator2 = this.mEvaluator;
            if (typeEvaluator2 != null) {
                return ((Integer) typeEvaluator2.evaluate(f2, Integer.valueOf(intValue), Integer.valueOf(intValue2))).intValue();
            }
        } else {
            Keyframe.IntKeyframe intKeyframe5 = (Keyframe.IntKeyframe) list.get(0);
            int i = 1;
            while (true) {
                int i2 = this.mNumKeyframes;
                List list2 = this.mKeyframes;
                if (i >= i2) {
                    return ((Integer) ((Keyframe) list2.get(i2 - 1)).getValue()).intValue();
                }
                Keyframe.IntKeyframe intKeyframe6 = (Keyframe.IntKeyframe) list2.get(i);
                if (f < intKeyframe6.getFraction()) {
                    Interpolator interpolator3 = intKeyframe6.getInterpolator();
                    float fraction5 = (f - intKeyframe5.getFraction()) / (intKeyframe6.getFraction() - intKeyframe5.getFraction());
                    int intValue3 = intKeyframe5.getIntValue();
                    int intValue4 = intKeyframe6.getIntValue();
                    if (interpolator3 != null) {
                        fraction5 = interpolator3.getInterpolation(fraction5);
                    }
                    TypeEvaluator typeEvaluator3 = this.mEvaluator;
                    return typeEvaluator3 == null ? Math.round(fraction5 * (intValue4 - intValue3)) + intValue3 : ((Integer) typeEvaluator3.evaluate(fraction5, Integer.valueOf(intValue3), Integer.valueOf(intValue4))).intValue();
                }
                i++;
                intKeyframe5 = intKeyframe6;
            }
        }
        return intValue + ((int) (f2 * (intValue2 - intValue)));
    }

    @Override // androidx.core.animation.KeyframeSet, androidx.core.animation.Keyframes, androidx.core.animation.Keyframes.FloatKeyframes
    public Class<Integer> getType() {
        return Integer.class;
    }

    @Override // androidx.core.animation.KeyframeSet, androidx.core.animation.Keyframes
    public final Object getValue(float f) {
        return Integer.valueOf(getIntValue(f));
    }
}
