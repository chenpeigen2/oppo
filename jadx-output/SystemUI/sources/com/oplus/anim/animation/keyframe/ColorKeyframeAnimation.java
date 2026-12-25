package com.oplus.anim.animation.keyframe;

import com.oplus.anim.utils.GammaEvaluator;
import com.oplus.anim.utils.MiscUtils;
import com.oplus.anim.value.EffectiveValueCallback;
import com.oplus.anim.value.Keyframe;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ColorKeyframeAnimation extends KeyframeAnimation {
    public final int getIntValue(Keyframe keyframe, float f) {
        float f2;
        Object obj = keyframe.startValue;
        Object obj2 = keyframe.startValue;
        if (obj == null || keyframe.endValue == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Missing values for keyframe.");
            return 0;
        }
        EffectiveValueCallback effectiveValueCallback = this.valueCallback;
        if (effectiveValueCallback != null) {
            f2 = f;
            Integer num = (Integer) effectiveValueCallback.getValueInternal(keyframe.startFrame, keyframe.endFrame.floatValue(), (Integer) obj2, (Integer) keyframe.endValue, f2, getLinearCurrentKeyframeProgress(), getProgress());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f2 = f;
        }
        return GammaEvaluator.evaluate(MiscUtils.clamp(f2, 0.0f, 1.0f), ((Integer) obj2).intValue(), ((Integer) keyframe.endValue).intValue());
    }

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f) {
        return Integer.valueOf(getIntValue(keyframe, f));
    }

    public int getIntValue() {
        return getIntValue(getCurrentKeyframe(), getInterpolatedCurrentKeyframeProgress());
    }
}
