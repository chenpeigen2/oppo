package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextKeyframeAnimation extends KeyframeAnimation {
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f) {
        Object obj;
        Object obj2 = keyframe.startValue;
        LottieValueCallback lottieValueCallback = this.valueCallback;
        if (lottieValueCallback == null) {
            return (f != 1.0f || (obj = keyframe.endValue) == null) ? (DocumentData) obj2 : (DocumentData) obj;
        }
        float f2 = keyframe.startFrame;
        Float f3 = keyframe.endFrame;
        float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
        DocumentData documentData = (DocumentData) obj2;
        Object obj3 = keyframe.endValue;
        return (DocumentData) lottieValueCallback.getValueInternal(f2, fFloatValue, documentData, obj3 == null ? documentData : (DocumentData) obj3, f, getInterpolatedCurrentKeyframeProgress(), getProgress());
    }

    public void setStringValueCallback(final LottieValueCallback lottieValueCallback) {
        final LottieFrameInfo lottieFrameInfo = new LottieFrameInfo();
        final DocumentData documentData = new DocumentData();
        super.setValueCallback(new LottieValueCallback() { // from class: com.airbnb.lottie.animation.keyframe.TextKeyframeAnimation.1
            @Override // com.airbnb.lottie.value.LottieValueCallback
            public final Object getValue(LottieFrameInfo lottieFrameInfo2) {
                float startFrame = lottieFrameInfo2.getStartFrame();
                float endFrame = lottieFrameInfo2.getEndFrame();
                String str = ((DocumentData) lottieFrameInfo2.getStartValue()).text;
                String str2 = ((DocumentData) lottieFrameInfo2.getEndValue()).text;
                float linearKeyframeProgress = lottieFrameInfo2.getLinearKeyframeProgress();
                float interpolatedKeyframeProgress = lottieFrameInfo2.getInterpolatedKeyframeProgress();
                float overallProgress = lottieFrameInfo2.getOverallProgress();
                LottieFrameInfo lottieFrameInfo3 = lottieFrameInfo;
                lottieFrameInfo3.startFrame = startFrame;
                lottieFrameInfo3.endFrame = endFrame;
                lottieFrameInfo3.startValue = str;
                lottieFrameInfo3.endValue = str2;
                lottieFrameInfo3.linearKeyframeProgress = linearKeyframeProgress;
                lottieFrameInfo3.interpolatedKeyframeProgress = interpolatedKeyframeProgress;
                lottieFrameInfo3.overallProgress = overallProgress;
                String str3 = (String) lottieValueCallback.getValue(lottieFrameInfo3);
                DocumentData documentData2 = (DocumentData) (lottieFrameInfo2.getInterpolatedKeyframeProgress() == 1.0f ? lottieFrameInfo2.getEndValue() : lottieFrameInfo2.getStartValue());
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
