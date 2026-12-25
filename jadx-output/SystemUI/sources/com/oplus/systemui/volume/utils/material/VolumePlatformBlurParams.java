package com.oplus.systemui.volume.utils.material;

import android.content.Context;
import android.graphics.Color;
import androidx.core.graphics.ColorUtils;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.BlurMixConfig;
import com.oplusos.systemui.common.blurability.MixColorWithShader;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumePlatformBlurParams {
    public static final VolumePlatformBlurParams INSTANCE = new VolumePlatformBlurParams();

    public final void applyBarPlatformDefaults(BlurConfig blurConfig, Context context, float f, int i, int i2, float f2, Float f3, float f4) {
        blurConfig.setPlatformMixConfig(barMixConfig(context, f));
        blurConfig.setBlurRadius(230);
        blurConfig.setPlatformBlurDrawableFullOpacity(true);
        blurConfig.setEnableStaticBlurCorner(true);
        blurConfig.setScaleBlurRadiusWithAmount(VolumeMaterialCapability.Companion.resolveMotionPlatform(context));
        VolumeBlurLightParams.INSTANCE.applyBarLight(blurConfig, context, f, f2, f3, i, i2, true, f4);
    }

    public final void applyPanelPlatformDefaults(BlurConfig blurConfig, Context context, boolean z) {
        blurConfig.setPlatformMixConfig(panelMixConfig(z, context));
        blurConfig.setPlatformBlurDrawableFullOpacity(false);
        blurConfig.setEnableStaticBlurCorner(false);
        blurConfig.setScaleBlurRadiusWithAmount(z);
        VolumeBlurLightParams.INSTANCE.clearLightPackage(blurConfig);
    }

    public final void applyProgressPlatformDefaults(BlurConfig blurConfig, Context context, float f, int i, int i2, float f2, Float f3, float f4) {
        blurConfig.setPlatformMixConfig(progressMixConfig(context, f));
        blurConfig.setBlurRadius(230);
        blurConfig.setPlatformBlurDrawableFullOpacity(true);
        blurConfig.setEnableStaticBlurCorner(true);
        blurConfig.setScaleBlurRadiusWithAmount(VolumeMaterialCapability.Companion.resolveMotionPlatform(context));
        VolumeBlurLightParams.INSTANCE.applyProgressLight(blurConfig, context, f, f2, f3, i, i2, true, f4);
    }

    public final void applySettingsButtonPlatformDefaults(BlurConfig blurConfig, Context context, int i, int i2, float f) {
        blurConfig.setPlatformMixConfig(settingsButtonMixConfig(context));
        blurConfig.setBlurRadius(230);
        blurConfig.setPlatformBlurDrawableFullOpacity(true);
        blurConfig.setEnableStaticBlurCorner(true);
        blurConfig.setScaleBlurRadiusWithAmount(VolumeMaterialCapability.Companion.resolveMotionPlatform(context));
        VolumeBlurLightParams.INSTANCE.applySettingsButtonLight(blurConfig, context, f, i, i2, true);
    }

    public final void applySideAccessoryPlatformDefaults(BlurConfig blurConfig, Context context, float f, int i, int i2, float f2, Float f3) {
        blurConfig.setPlatformMixConfig(barMixConfig(context, f));
        blurConfig.setBlurRadius(230);
        blurConfig.setPlatformBlurDrawableFullOpacity(true);
        blurConfig.setEnableStaticBlurCorner(true);
        blurConfig.setScaleBlurRadiusWithAmount(VolumeMaterialCapability.Companion.resolveMotionPlatform(context));
        VolumeBlurLightParams.INSTANCE.applySideAccessoryLight(blurConfig, context, f, f2, f3, i, i2, true);
    }

    public final MixColorWithShader barForegroundAt(float f, Context context) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        MixColorWithShader mixColorWithShaderBarForegroundMix = barForegroundMix(context);
        if (fCoerceIn <= 0.0f) {
            return mixColorWithShaderBarForegroundMix;
        }
        MixColorWithShader mixColorWithShaderBarPanelForegroundMix = barPanelForegroundMix(context);
        return fCoerceIn >= 1.0f ? mixColorWithShaderBarPanelForegroundMix : new MixColorWithShader(mixColorWithShaderBarPanelForegroundMix.getTopMode(), ColorUtils.blendARGB(mixColorWithShaderBarForegroundMix.getTopLayerColor(), mixColorWithShaderBarPanelForegroundMix.getTopLayerColor(), fCoerceIn), mixColorWithShaderBarPanelForegroundMix.getBottomMode(), ColorUtils.blendARGB(mixColorWithShaderBarForegroundMix.getBottomLayerColor(), mixColorWithShaderBarPanelForegroundMix.getBottomLayerColor(), fCoerceIn));
    }

    public final MixColorWithShader barForegroundMix(Context context) {
        VolumeBlurMixColorParams volumeBlurMixColorParams = VolumeBlurMixColorParams.INSTANCE;
        return new MixColorWithShader(3, VolumeBlurMixColorParams.resolveBarForegroundTop$default(volumeBlurMixColorParams), 5, VolumeBlurMixColorParams.resolveBarForegroundBottom$default(volumeBlurMixColorParams));
    }

    public final BlurMixConfig.BlurMixMultiWithShader barMixConfig(Context context, float f) {
        BlurMixConfig.BlurMixMultiWithShader blurMixMultiWithShader = new BlurMixConfig.BlurMixMultiWithShader(barForegroundAt(f, context), panelBottomAt(f, context));
        blurMixMultiWithShader.setAlphaWithBlurAmount(f >= 1.0f);
        blurMixMultiWithShader.setMirrorScale(1.0f);
        return blurMixMultiWithShader;
    }

    public final MixColorWithShader barPanelForegroundMix(Context context) {
        boolean zIsNightMode = isNightMode(context);
        boolean zIsMaterialStrokeSettingEnabled = VolumeMaterialCapability.Companion.isMaterialStrokeSettingEnabled(context);
        if (zIsNightMode) {
            VolumeBlurMixColorParams volumeBlurMixColorParams = VolumeBlurMixColorParams.INSTANCE;
            return new MixColorWithShader(5, volumeBlurMixColorParams.resolveBarPanelForegroundTop(true, zIsMaterialStrokeSettingEnabled), 3, volumeBlurMixColorParams.resolveBarPanelForegroundBottom(true, zIsMaterialStrokeSettingEnabled));
        }
        VolumeBlurMixColorParams volumeBlurMixColorParams2 = VolumeBlurMixColorParams.INSTANCE;
        return new MixColorWithShader(5, volumeBlurMixColorParams2.resolveBarPanelForegroundTop(false, zIsMaterialStrokeSettingEnabled), 3, volumeBlurMixColorParams2.resolveBarPanelForegroundBottom(false, zIsMaterialStrokeSettingEnabled));
    }

    public final boolean isBarForegroundMix(BlurMixConfig.BlurMixMultiWithShader blurMixMultiWithShader, Context context) {
        MixColorWithShader foregroundShaderParam = blurMixMultiWithShader.getForegroundShaderParam();
        if (Intrinsics.areEqual(foregroundShaderParam, barForegroundMix(context)) || Intrinsics.areEqual(foregroundShaderParam, barPanelForegroundMix(context))) {
            return true;
        }
        if (foregroundShaderParam.getTopMode() == 5) {
            return foregroundShaderParam.getBottomMode() == 2 || foregroundShaderParam.getBottomMode() == 3;
        }
        return false;
    }

    public final boolean isNightMode(Context context) {
        return context.getResources().getConfiguration().isNightModeActive();
    }

    public final MixColorWithShader panelBottomAt(float f, Context context) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        if (fCoerceIn <= 0.0f) {
            return MixColorWithShader.Companion.getEMPTY();
        }
        MixColorWithShader mixColorWithShaderPanelBottomMix = panelBottomMix(context);
        if (fCoerceIn >= 1.0f) {
            return mixColorWithShaderPanelBottomMix;
        }
        int topMode = mixColorWithShaderPanelBottomMix.getTopMode();
        int topLayerColor = mixColorWithShaderPanelBottomMix.getTopLayerColor();
        int alphaComponent = topLayerColor == 0 ? 0 : ColorUtils.setAlphaComponent(topLayerColor, (int) (Color.alpha(topLayerColor) * fCoerceIn));
        int bottomMode = mixColorWithShaderPanelBottomMix.getBottomMode();
        int bottomLayerColor = mixColorWithShaderPanelBottomMix.getBottomLayerColor();
        return new MixColorWithShader(topMode, alphaComponent, bottomMode, bottomLayerColor != 0 ? ColorUtils.setAlphaComponent(bottomLayerColor, (int) (Color.alpha(bottomLayerColor) * fCoerceIn)) : 0);
    }

    public final MixColorWithShader panelBottomMix(Context context) {
        boolean zIsNightMode = isNightMode(context);
        VolumeBlurMixColorParams volumeBlurMixColorParams = VolumeBlurMixColorParams.INSTANCE;
        return new MixColorWithShader(5, volumeBlurMixColorParams.resolvePanelBackgroundTop(zIsNightMode), 2, volumeBlurMixColorParams.resolvePanelBackgroundBottom(zIsNightMode));
    }

    public final BlurMixConfig.BlurMixSingleWithShader panelMixConfig(boolean z, Context context) {
        BlurMixConfig.BlurMixSingleWithShader blurMixSingleWithShader = new BlurMixConfig.BlurMixSingleWithShader(panelBottomMix(context));
        blurMixSingleWithShader.setAlphaWithBlurAmount(!z);
        blurMixSingleWithShader.setMirrorScale(1.0f);
        return blurMixSingleWithShader;
    }

    public final MixColorWithShader progressForegroundMix(Context context, float f) {
        if (f < 1.0f) {
            VolumeBlurMixColorParams volumeBlurMixColorParams = VolumeBlurMixColorParams.INSTANCE;
            return new MixColorWithShader(5, volumeBlurMixColorParams.resolveSideProgressForegroundTop(), 3, volumeBlurMixColorParams.resolveSideProgressForegroundBottom());
        }
        boolean zIsNightMode = isNightMode(context);
        VolumeBlurMixColorParams volumeBlurMixColorParams2 = VolumeBlurMixColorParams.INSTANCE;
        return new MixColorWithShader(5, volumeBlurMixColorParams2.resolveProgressForegroundTop(zIsNightMode), 3, volumeBlurMixColorParams2.resolveProgressForegroundBottom(zIsNightMode));
    }

    public final BlurMixConfig.BlurMixMultiWithShader progressMixConfig(Context context, float f) {
        BlurMixConfig.BlurMixMultiWithShader blurMixMultiWithShader = new BlurMixConfig.BlurMixMultiWithShader(progressForegroundMix(context, f), f <= 0.0f ? barForegroundMix(context) : panelBottomAt(f, context));
        blurMixMultiWithShader.setAlphaWithBlurAmount(f >= 1.0f);
        blurMixMultiWithShader.setMirrorScale(1.0f);
        return blurMixMultiWithShader;
    }

    public final MixColorWithShader settingsButtonForegroundMix(Context context) {
        boolean zIsNightMode = isNightMode(context);
        boolean zIsMaterialStrokeSettingEnabled = VolumeMaterialCapability.Companion.isMaterialStrokeSettingEnabled(context);
        if (zIsNightMode) {
            VolumeBlurMixColorParams volumeBlurMixColorParams = VolumeBlurMixColorParams.INSTANCE;
            return new MixColorWithShader(5, volumeBlurMixColorParams.resolveSettingsButtonTop(true, zIsMaterialStrokeSettingEnabled), 3, volumeBlurMixColorParams.resolveSettingsButtonBottom(true, zIsMaterialStrokeSettingEnabled));
        }
        VolumeBlurMixColorParams volumeBlurMixColorParams2 = VolumeBlurMixColorParams.INSTANCE;
        return new MixColorWithShader(5, volumeBlurMixColorParams2.resolveSettingsButtonTop(false, zIsMaterialStrokeSettingEnabled), 3, volumeBlurMixColorParams2.resolveSettingsButtonBottom(false, zIsMaterialStrokeSettingEnabled));
    }

    public final BlurMixConfig.BlurMixMultiWithShader settingsButtonMixConfig(Context context) {
        BlurMixConfig.BlurMixMultiWithShader blurMixMultiWithShader = new BlurMixConfig.BlurMixMultiWithShader(settingsButtonForegroundMix(context), panelBottomMix(context));
        blurMixMultiWithShader.setAlphaWithBlurAmount(false);
        blurMixMultiWithShader.setMirrorScale(1.0f);
        return blurMixMultiWithShader;
    }
}
