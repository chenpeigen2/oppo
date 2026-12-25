package com.oplus.systemui.notification.lockscreen.capsule.metaball;

import com.oplus.posteffect.params.CornerParams;
import com.oplus.systemui.notification.base.radius.SmoothRoundExKt;
import com.oplusos.systemui.common.blurability.BlurConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleBlurCornerParams {
    public final boolean bindCornerParamsToBlurConfig(BlurConfig blurConfig) {
        if (SmoothRoundExKt.isCapsuleSmooth(blurConfig.getGradientStrokeCornerParam())) {
            return false;
        }
        blurConfig.getGradientStrokeCornerParam().setRadius(blurConfig.getCornerRadius());
        return true;
    }

    public final boolean clearCornerParamsFromBlurConfig(BlurConfig blurConfig) {
        boolean z;
        CornerParams gradientStrokeCornerParam = blurConfig.getGradientStrokeCornerParam();
        if (gradientStrokeCornerParam == null) {
            z = true;
        } else {
            z = !(gradientStrokeCornerParam.getRadius() == 0.0f);
        }
        if (!z) {
            return false;
        }
        blurConfig.getGradientStrokeCornerParam().setRadius(0.0f);
        return true;
    }

    public final boolean updateBlurDrawableCornerParams(BlurConfig blurConfig, boolean z) {
        return z ? clearCornerParamsFromBlurConfig(blurConfig) : bindCornerParamsToBlurConfig(blurConfig);
    }
}
