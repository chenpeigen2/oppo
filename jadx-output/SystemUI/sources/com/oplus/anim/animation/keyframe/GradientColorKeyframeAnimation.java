package com.oplus.anim.animation.keyframe;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.oplus.anim.model.content.GradientColor;
import com.oplus.anim.utils.GammaEvaluator;
import com.oplus.anim.utils.MiscUtils;
import com.oplus.anim.value.Keyframe;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GradientColorKeyframeAnimation extends KeyframeAnimation {
    public GradientColor gradientColor;

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f) {
        GradientColor gradientColor = this.gradientColor;
        GradientColor gradientColor2 = (GradientColor) keyframe.startValue;
        GradientColor gradientColor3 = (GradientColor) keyframe.endValue;
        gradientColor.getClass();
        int[] iArr = gradientColor2.colors;
        int length = iArr.length;
        int[] iArr2 = gradientColor3.colors;
        if (length != iArr2.length) {
            StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
            sb.append(iArr.length);
            sb.append(" vs ");
            Path$$ExternalSyntheticBUOutline0.m(SurfaceContainer$$ExternalSyntheticOutline0.m(iArr2.length, ")", sb));
            return null;
        }
        for (int i = 0; i < iArr.length; i++) {
            gradientColor.positions[i] = MiscUtils.lerp(gradientColor2.positions[i], gradientColor3.positions[i], f);
            gradientColor.colors[i] = GammaEvaluator.evaluate(f, iArr[i], iArr2[i]);
        }
        return gradientColor;
    }
}
