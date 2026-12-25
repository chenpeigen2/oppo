package com.oplus.systemui.volume.utils.material;

import android.content.Context;
import android.graphics.Color;
import com.oplus.posteffect.params.CornerParams;
import com.oplus.posteffect.params.CornerType;
import com.oplus.posteffect.params.GradientStrokeLineParams;
import com.oplus.posteffect.params.InnerShadowParams;
import com.oplus.posteffect.params.OpticsParams;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.StrokeLineGroup;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class VolumeBlurLightParams {
    private static final GradientStrokeLineParams BAR_STROKE_DARK;
    private static final GradientStrokeLineParams BAR_STROKE_LIGHT;
    public static final VolumeBlurLightParams INSTANCE = new VolumeBlurLightParams();
    private static final Color PANEL_STROKE_COLOR_DARK_INACTIVE;
    private static final Color PANEL_STROKE_COLOR_LIGHT;
    private static final GradientStrokeLineParams PROGRESS_STROKE;
    private static final GradientStrokeLineParams SETTINGS_STROKE_DARK;
    private static final GradientStrokeLineParams SETTINGS_STROKE_LIGHT;
    private static final GradientStrokeLineParams SIDE_ACCESSORY_STROKE_LIGHT;
    private static final Color STROKE_COLOR_LIGHT;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class LightTemplate {
        private final InnerShadowParams innerShadowParams;
        private final OpticsParams opticsParams;
        private final GradientStrokeLineParams strokeParams;

        public LightTemplate(GradientStrokeLineParams gradientStrokeLineParams, OpticsParams opticsParams, InnerShadowParams innerShadowParams) {
            this.strokeParams = gradientStrokeLineParams;
            this.opticsParams = opticsParams;
            this.innerShadowParams = innerShadowParams;
        }

        public final GradientStrokeLineParams component1() {
            return this.strokeParams;
        }

        public final OpticsParams component2() {
            return this.opticsParams;
        }

        public final InnerShadowParams component3() {
            return this.innerShadowParams;
        }

        public final LightTemplate copy(GradientStrokeLineParams gradientStrokeLineParams, OpticsParams opticsParams, InnerShadowParams innerShadowParams) {
            return new LightTemplate(gradientStrokeLineParams, opticsParams, innerShadowParams);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LightTemplate)) {
                return false;
            }
            LightTemplate lightTemplate = (LightTemplate) obj;
            return Intrinsics.areEqual(this.strokeParams, lightTemplate.strokeParams) && Intrinsics.areEqual(this.opticsParams, lightTemplate.opticsParams) && Intrinsics.areEqual(this.innerShadowParams, lightTemplate.innerShadowParams);
        }

        public final InnerShadowParams getInnerShadowParams() {
            return this.innerShadowParams;
        }

        public final OpticsParams getOpticsParams() {
            return this.opticsParams;
        }

        public final GradientStrokeLineParams getStrokeParams() {
            return this.strokeParams;
        }

        public final int hashCode() {
            GradientStrokeLineParams gradientStrokeLineParams = this.strokeParams;
            int iHashCode = (gradientStrokeLineParams == null ? 0 : gradientStrokeLineParams.hashCode()) * 31;
            OpticsParams opticsParams = this.opticsParams;
            int iHashCode2 = (iHashCode + (opticsParams == null ? 0 : opticsParams.hashCode())) * 31;
            InnerShadowParams innerShadowParams = this.innerShadowParams;
            return iHashCode2 + (innerShadowParams != null ? innerShadowParams.hashCode() : 0);
        }

        public String toString() {
            return "LightTemplate(strokeParams=" + this.strokeParams + ", opticsParams=" + this.opticsParams + ", innerShadowParams=" + this.innerShadowParams + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class SideBarBackgroundStrokeGroup extends StrokeLineGroup {
        public static final SideBarBackgroundStrokeGroup INSTANCE = new SideBarBackgroundStrokeGroup(VolumeBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "02.侧边音量条背景描边", VolumeBlurLightParams.access$createSideBarBackgroundStrokeDefaults(VolumeBlurLightParams.INSTANCE), 0.8f, false);
    }

    static {
        Color colorValueOf = Color.valueOf(Color.parseColor("#C4FFFFFF"));
        STROKE_COLOR_LIGHT = colorValueOf;
        Color colorValueOf2 = Color.valueOf(Color.parseColor("#D8FFFFFF"));
        PANEL_STROKE_COLOR_LIGHT = colorValueOf2;
        Color colorValueOf3 = Color.valueOf(Color.parseColor("#A5FFFFFF"));
        PANEL_STROKE_COLOR_DARK_INACTIVE = colorValueOf3;
        BAR_STROKE_LIGHT = new GradientStrokeLineParams(colorValueOf2, 1.6f, 6.0f, 1.6f, 3.5f, 0.25f, 0.6f, 0.1f, 0.18f, 0.1f, 0.18f, 0.0f, 10.0f, 0.5f);
        SIDE_ACCESSORY_STROKE_LIGHT = new GradientStrokeLineParams(colorValueOf, 1.2f, 2.8f, 1.2f, 2.8f, 0.25f, 0.4f, 0.08f, 0.14f, 0.08f, 0.14f, 0.0f, 10.0f, 0.5f);
        BAR_STROKE_DARK = new GradientStrokeLineParams(colorValueOf3, 1.6f, 6.0f, 1.6f, 3.5f, 0.35f, 0.4f, 0.1f, 0.18f, 0.1f, 0.18f, 0.0f, 10.0f, 0.5f);
        PROGRESS_STROKE = new GradientStrokeLineParams(colorValueOf, 0.85f, 6.75f, 1.6f, 0.9f, 0.5f, 0.5f, 0.11f, 0.18f, 0.11f, 0.18f, 0.0f, 10.0f, 0.5f);
        SETTINGS_STROKE_LIGHT = new GradientStrokeLineParams(colorValueOf2, 2.0f, 7.0f, 2.0f, 4.0f, 0.25f, 0.6f, 0.25f, 0.35f, 0.15f, 0.35f, 0.0f, 10.0f, 0.5f);
        SETTINGS_STROKE_DARK = new GradientStrokeLineParams(colorValueOf3, 2.0f, 7.0f, 2.0f, 4.0f, 0.35f, 0.4f, 0.25f, 0.35f, 0.15f, 0.35f, 0.0f, 10.0f, 0.5f);
    }

    public static final GradientStrokeLineParams access$createSideBarBackgroundStrokeDefaults(VolumeBlurLightParams volumeBlurLightParams) {
        volumeBlurLightParams.getClass();
        return new GradientStrokeLineParams(STROKE_COLOR_LIGHT, 1.6f, 3.0f, 1.6f, 3.0f, 0.3f, 0.3f, 0.14f, 0.18f, 0.14f, 0.18f, 0.0f, 10.0f, 0.5f);
    }

    public static GradientStrokeLineParams deepCopy(GradientStrokeLineParams gradientStrokeLineParams, float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.01f, 1.0f);
        return new GradientStrokeLineParams(gradientStrokeLineParams.getStrokeLineColor(), gradientStrokeLineParams.getStrokeLineVerticalNearSolid() * fCoerceIn, gradientStrokeLineParams.getStrokeLineVerticalNearFade() * fCoerceIn, gradientStrokeLineParams.getStrokeLineVerticalFarSolid() * fCoerceIn, gradientStrokeLineParams.getStrokeLineVerticalFarFade() * fCoerceIn, gradientStrokeLineParams.getStrokeLineAlphaNear(), gradientStrokeLineParams.getStrokeLineAlphaFar(), gradientStrokeLineParams.getStrokeLineTransverseNearSolid(), gradientStrokeLineParams.getStrokeLineTransverseNearFade(), gradientStrokeLineParams.getStrokeLineTransverseFarSolid(), gradientStrokeLineParams.getStrokeLineTransverseFarFade(), gradientStrokeLineParams.getRatio(), gradientStrokeLineParams.getStrokeLinePow(), gradientStrokeLineParams.getStrokeLineMix());
    }

    public static final boolean isLightEnabled(Context context, boolean z) {
        return VolumeMaterialCapability.Companion.isLightPackageEnabled(context, z);
    }

    public static final void registerSideBarBackgroundStrokeListener(Object obj, Function0 function0) {
        SideBarBackgroundStrokeGroup.INSTANCE.registerChangeListener(obj, function0);
    }

    public static final GradientStrokeLineParams resolveSideBarBackgroundStroke() {
        return SideBarBackgroundStrokeGroup.INSTANCE.createStrokeLineParams();
    }

    public final void adaptVolumeStrokeCorner(BlurConfig blurConfig, float f, Float f2, int i, int i2, boolean z) {
        float fMin = (i <= 0 || i2 <= 0) ? 0.0f : Math.min(i, i2);
        if (fMin > 0.0f) {
            f = RangesKt___RangesKt.coerceIn(f, 0.0f, fMin / 2.0f);
        } else if (f < 0.0f) {
            f = 0.0f;
        }
        CornerParams gradientStrokeCornerParam = blurConfig.getGradientStrokeCornerParam();
        gradientStrokeCornerParam.setType(CornerType.FULL);
        gradientStrokeCornerParam.setRadius(f);
        gradientStrokeCornerParam.setWeight(1.0f);
        if (f > 0.0f) {
            blurConfig.setCornerRadius(f);
        }
    }

    public final void applyBarLight(BlurConfig blurConfig, Context context, float f, float f2, Float f3, int i, int i2, boolean z, float f4) {
        applyTemplate(blurConfig, barTemplate(context, f, VolumePlatformBlurParams.INSTANCE.isNightMode(context), z), f2, f3, i, i2, false, f4);
    }

    public final void applyBarStrokeWidthScale(BlurConfig blurConfig, Context context, float f, float f2, boolean z) {
        GradientStrokeLineParams strokeParams;
        LightTemplate lightTemplateBarTemplate = barTemplate(context, f, VolumePlatformBlurParams.INSTANCE.isNightMode(context), z);
        blurConfig.setGradientStrokeLineParam((lightTemplateBarTemplate == null || (strokeParams = lightTemplateBarTemplate.getStrokeParams()) == null) ? null : deepCopy(strokeParams, f2));
    }

    public final void applyProgressLight(BlurConfig blurConfig, Context context, float f, float f2, Float f3, int i, int i2, boolean z, float f4) {
        applyTemplate(blurConfig, progressTemplate(context, f, VolumePlatformBlurParams.INSTANCE.isNightMode(context), z), f2, f3, i, i2, false, f4);
    }

    public final void applyProgressStrokeWidthScale(BlurConfig blurConfig, Context context, float f, float f2, boolean z) {
        GradientStrokeLineParams strokeParams;
        LightTemplate lightTemplateProgressTemplate = progressTemplate(context, f, VolumePlatformBlurParams.INSTANCE.isNightMode(context), z);
        blurConfig.setGradientStrokeLineParam((lightTemplateProgressTemplate == null || (strokeParams = lightTemplateProgressTemplate.getStrokeParams()) == null) ? null : deepCopy(strokeParams, f2));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applySettingsButtonLight(com.oplusos.systemui.common.blurability.BlurConfig r13, android.content.Context r14, float r15, int r16, int r17, boolean r18) {
        /*
            r12 = this;
            com.oplus.systemui.volume.utils.material.VolumePlatformBlurParams r0 = com.oplus.systemui.volume.utils.material.VolumePlatformBlurParams.INSTANCE
            boolean r0 = r0.isNightMode(r14)
            if (r16 <= 0) goto L17
            if (r17 <= 0) goto L17
            int r1 = r16 - r17
            int r1 = java.lang.Math.abs(r1)
            r2 = 1
            if (r1 > r2) goto L17
        L13:
            r1 = r18
            r10 = r2
            goto L19
        L17:
            r2 = 0
            goto L13
        L19:
            com.oplus.systemui.volume.utils.material.VolumeBlurLightParams$LightTemplate r5 = r12.settingsButtonTemplate(r14, r0, r1)
            r7 = 0
            r11 = 1065353216(0x3f800000, float:1.0)
            r3 = r12
            r4 = r13
            r6 = r15
            r8 = r16
            r9 = r17
            r3.applyTemplate(r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.utils.material.VolumeBlurLightParams.applySettingsButtonLight(com.oplusos.systemui.common.blurability.BlurConfig, android.content.Context, float, int, int, boolean):void");
    }

    public final void applySideAccessoryLight(BlurConfig blurConfig, Context context, float f, float f2, Float f3, int i, int i2, boolean z) {
        applyTemplate(blurConfig, sideAccessoryTemplate(context, f, VolumePlatformBlurParams.INSTANCE.isNightMode(context), z), f2, f3, i, i2, false, 1.0f);
    }

    public final void applyTemplate(BlurConfig blurConfig, LightTemplate lightTemplate, float f, Float f2, int i, int i2, boolean z, float f3) {
        if (lightTemplate == null) {
            clearLightPackage(blurConfig);
            adaptVolumeStrokeCorner(blurConfig, f, f2, i, i2, z);
            return;
        }
        adaptVolumeStrokeCorner(blurConfig, f, f2, i, i2, z);
        GradientStrokeLineParams strokeParams = lightTemplate.getStrokeParams();
        blurConfig.setGradientStrokeLineParam(strokeParams != null ? deepCopy(strokeParams, f3) : null);
        blurConfig.setOpticsParams(lightTemplate.getOpticsParams());
        blurConfig.setInnerShadowParams(lightTemplate.getInnerShadowParams());
    }

    public final LightTemplate barTemplate(Context context, float f, boolean z, boolean z2) {
        if (isLightEnabled(context, z2)) {
            return new LightTemplate(f < 1.0f ? resolveSideBarBackgroundStroke() : z ? BAR_STROKE_DARK : BAR_STROKE_LIGHT, VolumeOpticsParams.INSTANCE.barOptics(f, z), VolumeInnerShadowParams.INSTANCE.barInnerShadow(f, z));
        }
        return null;
    }

    public final void clearLightPackage(BlurConfig blurConfig) {
        blurConfig.setGradientStrokeLineParam(null);
        blurConfig.setOpticsParams(null);
        blurConfig.setInnerShadowParams(null);
    }

    public final LightTemplate progressTemplate(Context context, float f, boolean z, boolean z2) {
        if (isLightEnabled(context, z2)) {
            return new LightTemplate(PROGRESS_STROKE, VolumeOpticsParams.INSTANCE.progressOptics(f, z), VolumeInnerShadowParams.INSTANCE.progressInnerShadow(f, z));
        }
        return null;
    }

    public final LightTemplate settingsButtonTemplate(Context context, boolean z, boolean z2) {
        if (isLightEnabled(context, z2)) {
            return new LightTemplate(z ? SETTINGS_STROKE_DARK : SETTINGS_STROKE_LIGHT, VolumeOpticsParams.INSTANCE.settingsButtonOptics(z), VolumeInnerShadowParams.INSTANCE.settingsButtonInnerShadow(z));
        }
        return null;
    }

    public final LightTemplate sideAccessoryTemplate(Context context, float f, boolean z, boolean z2) {
        if (isLightEnabled(context, z2)) {
            return new LightTemplate(SIDE_ACCESSORY_STROKE_LIGHT, VolumeOpticsParams.INSTANCE.sideAccessoryOptics(), VolumeInnerShadowParams.INSTANCE.sideAccessoryInnerShadow());
        }
        return null;
    }
}
