package com.oplus.anim.animation.keyframe;

import android.graphics.PointF;
import com.oplus.anim.utils.MiscUtils;
import com.oplus.anim.value.EffectiveValueCallback;
import com.oplus.anim.value.Keyframe;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class IntegerKeyframeAnimation extends KeyframeAnimation {
    public final int getIntValue(Keyframe keyframe, float f) {
        float f2;
        if (keyframe.startValue == null || keyframe.endValue == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Missing values for keyframe.");
            return 0;
        }
        EffectiveValueCallback effectiveValueCallback = this.valueCallback;
        if (effectiveValueCallback != null) {
            f2 = f;
            Integer num = (Integer) effectiveValueCallback.getValueInternal(keyframe.startFrame, keyframe.endFrame.floatValue(), (Integer) keyframe.startValue, (Integer) keyframe.endValue, f2, getLinearCurrentKeyframeProgress(), getProgress());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f2 = f;
        }
        int startValueInt = keyframe.getStartValueInt();
        int endValueInt = keyframe.getEndValueInt();
        PointF pointF = MiscUtils.pathFromDataCurrentPoint;
        return (int) (((endValueInt - startValueInt) * f2) + startValueInt);
    }

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f) {
        return Integer.valueOf(getIntValue(keyframe, f));
    }

    public int getIntValue() {
        return getIntValue(getCurrentKeyframe(), getInterpolatedCurrentKeyframeProgress());
    }
}
