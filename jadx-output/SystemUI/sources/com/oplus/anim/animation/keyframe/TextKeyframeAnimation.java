package com.oplus.anim.animation.keyframe;

import android.graphics.PointF;
import com.oplus.anim.model.DocumentData;
import com.oplus.anim.value.EffectiveFrameInfo;
import com.oplus.anim.value.EffectiveValueCallback;
import com.oplus.anim.value.Keyframe;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TextKeyframeAnimation extends KeyframeAnimation {
    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f) {
        Object obj;
        Object obj2 = keyframe.startValue;
        EffectiveValueCallback effectiveValueCallback = this.valueCallback;
        if (effectiveValueCallback == null) {
            return (f != 1.0f || (obj = keyframe.endValue) == null) ? (DocumentData) obj2 : (DocumentData) obj;
        }
        float f2 = keyframe.startFrame;
        Float f3 = keyframe.endFrame;
        float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
        DocumentData documentData = (DocumentData) obj2;
        Object obj3 = keyframe.endValue;
        return (DocumentData) effectiveValueCallback.getValueInternal(f2, fFloatValue, documentData, obj3 == null ? documentData : (DocumentData) obj3, f, getInterpolatedCurrentKeyframeProgress(), getProgress());
    }

    public void setStringValueCallback(final EffectiveValueCallback effectiveValueCallback) {
        final EffectiveFrameInfo effectiveFrameInfo = new EffectiveFrameInfo();
        final DocumentData documentData = new DocumentData();
        super.setValueCallback(new EffectiveValueCallback() { // from class: com.oplus.anim.animation.keyframe.TextKeyframeAnimation.1
            @Override // com.oplus.anim.value.EffectiveValueCallback
            public final Object getValue(EffectiveFrameInfo effectiveFrameInfo2) {
                float startFrame = effectiveFrameInfo2.getStartFrame();
                float endFrame = effectiveFrameInfo2.getEndFrame();
                String str = ((DocumentData) effectiveFrameInfo2.getStartValue()).text;
                String str2 = ((DocumentData) effectiveFrameInfo2.getEndValue()).text;
                float linearKeyframeProgress = effectiveFrameInfo2.getLinearKeyframeProgress();
                float interpolatedKeyframeProgress = effectiveFrameInfo2.getInterpolatedKeyframeProgress();
                float overallProgress = effectiveFrameInfo2.getOverallProgress();
                EffectiveFrameInfo effectiveFrameInfo3 = effectiveFrameInfo;
                effectiveFrameInfo3.startFrame = startFrame;
                effectiveFrameInfo3.endFrame = endFrame;
                effectiveFrameInfo3.startValue = str;
                effectiveFrameInfo3.endValue = str2;
                effectiveFrameInfo3.linearKeyframeProgress = linearKeyframeProgress;
                effectiveFrameInfo3.interpolatedKeyframeProgress = interpolatedKeyframeProgress;
                effectiveFrameInfo3.overallProgress = overallProgress;
                String str3 = (String) effectiveValueCallback.getValue(effectiveFrameInfo3);
                DocumentData documentData2 = (DocumentData) (effectiveFrameInfo2.getInterpolatedKeyframeProgress() == 1.0f ? effectiveFrameInfo2.getEndValue() : effectiveFrameInfo2.getStartValue());
                String str4 = documentData2.fontName;
                float f = documentData2.size;
                DocumentData.Justification justification = documentData2.justification;
                int i = documentData2.tracking;
                float f2 = documentData2.lineHeight;
                float f3 = documentData2.baselineShift;
                int i2 = documentData2.color;
                int i3 = documentData2.strokeColor;
                float f4 = documentData2.strokeWidth;
                boolean z = documentData2.strokeOverFill;
                PointF pointF = documentData2.boxPosition;
                PointF pointF2 = documentData2.boxSize;
                DocumentData documentData3 = documentData;
                documentData3.text = str3;
                documentData3.fontName = str4;
                documentData3.size = f;
                documentData3.justification = justification;
                documentData3.tracking = i;
                documentData3.lineHeight = f2;
                documentData3.baselineShift = f3;
                documentData3.color = i2;
                documentData3.strokeColor = i3;
                documentData3.strokeWidth = f4;
                documentData3.strokeOverFill = z;
                documentData3.boxPosition = pointF;
                documentData3.boxSize = pointF2;
                return documentData3;
            }
        });
    }
}
