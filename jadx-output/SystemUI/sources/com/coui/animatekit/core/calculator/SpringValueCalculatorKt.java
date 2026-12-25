package com.coui.animatekit.core.calculator;

import com.coui.animatekit.curve.IAnimCurve;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SpringValueCalculatorKt {
    public static final SpringBlendConfig resolveSpringBlendConfig(IAnimCurve.Spring spring, SpringBlendState springBlendState, boolean z) {
        long remainingBlendNanos;
        if (!z || springBlendState == null) {
            return new SpringBlendConfig();
        }
        float response = spring.getResponse();
        if (response < 0.01f) {
            response = 0.01f;
        }
        if (springBlendState.getFinalResponse() == response) {
            remainingBlendNanos = springBlendState.getRemainingBlendNanos();
        } else {
            long blendDurationMs = spring.getBlendDurationMs();
            if (blendDurationMs < 0) {
                blendDurationMs = 0;
            }
            remainingBlendNanos = blendDurationMs * 1000000;
        }
        return (remainingBlendNanos <= 0 || springBlendState.getCurrentResponse() == response) ? new SpringBlendConfig() : new SpringBlendConfig(Float.valueOf(springBlendState.getCurrentResponse()), remainingBlendNanos);
    }
}
