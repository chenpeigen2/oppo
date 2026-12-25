package com.coui.appcompat.passworddial.gesture;

import com.coui.animatekit.progressive.HorizontalProgressiveConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class PasswordDialChainParamsKt {
    public static final void applyTo(PasswordDialChainParams passwordDialChainParams, HorizontalProgressiveConfig horizontalProgressiveConfig) {
        horizontalProgressiveConfig.setDragBaseResponse(passwordDialChainParams.getDragSpring().getResponse());
        horizontalProgressiveConfig.setDragBounce(passwordDialChainParams.getDragSpring().getBounce());
        horizontalProgressiveConfig.setDragResponseStep(passwordDialChainParams.getDragResponseStep());
        horizontalProgressiveConfig.setMaxDragResponse(passwordDialChainParams.getMaxDragResponse());
        horizontalProgressiveConfig.setReleaseResponse(passwordDialChainParams.getReleaseSpring().getResponse());
        horizontalProgressiveConfig.setReleaseBounce(passwordDialChainParams.getReleaseSpring().getBounce());
        horizontalProgressiveConfig.setReleaseResponseStep(passwordDialChainParams.getReleaseResponseStep());
        horizontalProgressiveConfig.setDragBlendDuration(passwordDialChainParams.getDragBlendDuration());
        horizontalProgressiveConfig.setReleaseBlendDuration(passwordDialChainParams.getReleaseBlendDuration());
        horizontalProgressiveConfig.setReleaseResponseVelocityDelta(passwordDialChainParams.getReleaseResponseVelocityDelta());
        horizontalProgressiveConfig.setReleaseBounceVelocityDelta(passwordDialChainParams.getReleaseBounceVelocityDelta());
    }

    public static final HorizontalProgressiveConfig toHorizontalProgressiveConfig(PasswordDialChainParams passwordDialChainParams) {
        HorizontalProgressiveConfig horizontalProgressiveConfig = new HorizontalProgressiveConfig();
        applyTo(passwordDialChainParams, horizontalProgressiveConfig);
        return horizontalProgressiveConfig;
    }
}
