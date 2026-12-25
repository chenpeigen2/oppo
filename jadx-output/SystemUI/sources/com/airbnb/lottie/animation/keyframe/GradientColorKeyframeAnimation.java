package com.airbnb.lottie.animation.keyframe;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.utils.GammaEvaluator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class GradientColorKeyframeAnimation extends KeyframeAnimation {
    public GradientColor gradientColor;

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f) {
        GradientColor gradientColor = this.gradientColor;
        GradientColor gradientColor2 = (GradientColor) keyframe.startValue;
        GradientColor gradientColor3 = (GradientColor) keyframe.endValue;
        int[] iArr = gradientColor.colors;
        float[] fArr = gradientColor.positions;
        boolean zEquals = gradientColor2.equals(gradientColor3);
        int[] iArr2 = gradientColor2.colors;
        if (zEquals) {
            gradientColor.copyFrom(gradientColor2);
            return gradientColor;
        }
        if (f <= 0.0f) {
            gradientColor.copyFrom(gradientColor2);
            return gradientColor;
        }
        if (f >= 1.0f) {
            gradientColor.copyFrom(gradientColor3);
            return gradientColor;
        }
        int length = iArr2.length;
        int[] iArr3 = gradientColor3.colors;
        if (length != iArr3.length) {
            StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
            sb.append(iArr2.length);
            sb.append(" vs ");
            Path$$ExternalSyntheticBUOutline0.m(SurfaceContainer$$ExternalSyntheticOutline0.m(iArr3.length, ")", sb));
            return null;
        }
        for (int i = 0; i < iArr2.length; i++) {
            fArr[i] = MiscUtils.lerp(gradientColor2.positions[i], gradientColor3.positions[i], f);
            iArr[i] = GammaEvaluator.evaluate(f, iArr2[i], iArr3[i]);
        }
        for (int length2 = iArr2.length; length2 < fArr.length; length2++) {
            fArr[length2] = fArr[iArr2.length - 1];
            iArr[length2] = iArr[iArr2.length - 1];
        }
        return gradientColor;
    }
}
