package com.oplus.anim.value;

import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class EffectiveValueCallback {
    public BaseKeyframeAnimation animation;
    public final EffectiveFrameInfo frameInfo;
    public Object value;

    public EffectiveValueCallback() {
        this.frameInfo = new EffectiveFrameInfo();
        this.value = null;
    }

    public Object getValue(EffectiveFrameInfo effectiveFrameInfo) {
        return this.value;
    }

    public final Object getValueInternal(float f, float f2, Object obj, Object obj2, float f3, float f4, float f5) {
        EffectiveFrameInfo effectiveFrameInfo = this.frameInfo;
        effectiveFrameInfo.startFrame = f;
        effectiveFrameInfo.endFrame = f2;
        effectiveFrameInfo.startValue = obj;
        effectiveFrameInfo.endValue = obj2;
        effectiveFrameInfo.linearKeyframeProgress = f3;
        effectiveFrameInfo.interpolatedKeyframeProgress = f4;
        effectiveFrameInfo.overallProgress = f5;
        return getValue(effectiveFrameInfo);
    }

    public final void setAnimation(BaseKeyframeAnimation baseKeyframeAnimation) {
        this.animation = baseKeyframeAnimation;
    }

    public final void setValue(Object obj) {
        this.value = obj;
        BaseKeyframeAnimation baseKeyframeAnimation = this.animation;
        if (baseKeyframeAnimation != null) {
            baseKeyframeAnimation.notifyListeners();
        }
    }

    public EffectiveValueCallback(Object obj) {
        this.frameInfo = new EffectiveFrameInfo();
        this.value = obj;
    }
}
