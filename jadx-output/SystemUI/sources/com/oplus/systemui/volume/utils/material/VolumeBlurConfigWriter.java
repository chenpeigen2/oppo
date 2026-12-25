package com.oplus.systemui.volume.utils.material;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplusos.systemui.common.blurability.BlurConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumeBlurConfigWriter {
    public static final VolumeBlurConfigWriter INSTANCE = new VolumeBlurConfigWriter();

    public final VolumeCornerSpec cornerFromConfig(BlurConfig blurConfig) {
        return new VolumeCornerSpec(blurConfig.getCornerRadius(), blurConfig.getRadiusWeight());
    }

    public final void writeBarPlatform(BlurConfig blurConfig, Context context, VolumeCornerSpec volumeCornerSpec, float f, View view) {
        int width = view != null ? view.getWidth() : 0;
        int height = view != null ? view.getHeight() : 0;
        OplusVolumeSeekBar oplusVolumeSeekBar = view instanceof OplusVolumeSeekBar ? (OplusVolumeSeekBar) view : null;
        writeBarPlatform(blurConfig, context, volumeCornerSpec, f, width, height, oplusVolumeSeekBar != null ? oplusVolumeSeekBar.getPlatformBlurStrokeWidthScale() : 1.0f);
    }

    public final void writeCorner(BlurConfig blurConfig, VolumeCornerSpec volumeCornerSpec) {
        blurConfig.setLeftTopCornerRadius(volumeCornerSpec.getCornerRadius());
        blurConfig.setLeftBottomCornerRadius(volumeCornerSpec.getCornerRadius());
        blurConfig.setRightTopCornerRadius(volumeCornerSpec.getCornerRadius());
        blurConfig.setRightBottomCornerRadius(volumeCornerSpec.getCornerRadius());
        blurConfig.setCornerRadius(volumeCornerSpec.getCornerRadius());
        blurConfig.setRadiusWeight(volumeCornerSpec.getPlatformRadiusWeight());
    }

    public final void writePanelPlatform(BlurConfig blurConfig, Context context, VolumeCornerSpec volumeCornerSpec, boolean z) {
        blurConfig.setBlurColor(0);
        writeCorner(blurConfig, volumeCornerSpec);
        blurConfig.setRadiusWeight(null);
        VolumePlatformBlurParams.INSTANCE.applyPanelPlatformDefaults(blurConfig, context, z);
    }

    public final void writeProgressPlatform(BlurConfig blurConfig, Context context, VolumeCornerSpec volumeCornerSpec, float f, int i, int i2, float f2) {
        blurConfig.setBlurColor(0);
        writeCorner(blurConfig, volumeCornerSpec);
        VolumePlatformBlurParams.INSTANCE.applyProgressPlatformDefaults(blurConfig, context, f, i, i2, volumeCornerSpec.getCornerRadius(), volumeCornerSpec.getPlatformRadiusWeight(), f2);
    }

    public final void writeSettingsPlatform(BlurConfig blurConfig, Context context, VolumeCornerSpec volumeCornerSpec, View view) {
        writeSettingsPlatform(blurConfig, context, volumeCornerSpec, view != null ? view.getWidth() : 0, view != null ? view.getHeight() : 0);
    }

    public final void writeSideAccessoryPlatform(BlurConfig blurConfig, Context context, VolumeCornerSpec volumeCornerSpec, float f, View view) {
        writeSideAccessoryPlatform(blurConfig, context, volumeCornerSpec, f, view != null ? view.getWidth() : 0, view != null ? view.getHeight() : 0);
    }

    public final void writeSettingsPlatform(BlurConfig blurConfig, Context context, VolumeCornerSpec volumeCornerSpec, int i, int i2) {
        blurConfig.setBlurColor(0);
        writeCorner(blurConfig, volumeCornerSpec);
        VolumePlatformBlurParams.INSTANCE.applySettingsButtonPlatformDefaults(blurConfig, context, i, i2, volumeCornerSpec.getCornerRadius());
    }

    public final void writeSideAccessoryPlatform(BlurConfig blurConfig, Context context, VolumeCornerSpec volumeCornerSpec, float f, int i, int i2) {
        blurConfig.setBlurColor(0);
        writeCorner(blurConfig, volumeCornerSpec);
        VolumePlatformBlurParams.INSTANCE.applySideAccessoryPlatformDefaults(blurConfig, context, f, i, i2, volumeCornerSpec.getCornerRadius(), volumeCornerSpec.getPlatformRadiusWeight());
    }

    public final void writeBarPlatform(BlurConfig blurConfig, Context context, VolumeCornerSpec volumeCornerSpec, float f, int i, int i2, float f2) {
        blurConfig.setBlurColor(0);
        writeCorner(blurConfig, volumeCornerSpec);
        VolumePlatformBlurParams.INSTANCE.applyBarPlatformDefaults(blurConfig, context, f, i, i2, volumeCornerSpec.getCornerRadius(), volumeCornerSpec.getPlatformRadiusWeight(), f2);
    }
}
