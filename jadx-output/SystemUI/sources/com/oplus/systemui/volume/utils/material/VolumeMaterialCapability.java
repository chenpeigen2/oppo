package com.oplus.systemui.volume.utils.material;

import android.content.Context;
import android.provider.Settings;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.panelanimation.platformblur.PlatformBlurManager;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;
import com.oplusos.systemui.common.util.ScrimUtil;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumeMaterialCapability {
    public static final Companion Companion = new Companion();
    public static final String MATERIAL_STROKE_ENABLE_KEY = "system_material_stroke_enable";
    public final boolean baseEffectOk;
    public final boolean blurDisabled;
    public final boolean isDefaultTheme;
    public final boolean lightPackageEnabled;
    public final boolean motionPlatform;
    private final PaintBackend paintBackend;
    public final boolean platformBlurEnabled;
    public final boolean spotLightEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean isLightPackageEnabled(Context context, boolean z) {
            return resolve(context, z).getLightPackageEnabled();
        }

        public final boolean isMaterialStrokeSettingEnabled(Context context) {
            return Settings.System.getInt(context.getContentResolver(), VolumeMaterialCapability.MATERIAL_STROKE_ENABLE_KEY, 0) == 1;
        }

        public final boolean isSpotLightEnabled(Context context, boolean z) {
            return resolve(context, z).getSpotLightEnabled();
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x005c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.oplus.systemui.volume.utils.material.VolumeMaterialCapability resolve(android.content.Context r14, boolean r15) {
            /*
                r13 = this;
                com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver$Companion r0 = com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver.Companion
                com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver r0 = r0.getInstance()
                boolean r0 = r0.isSuperPowerSaveState
                boolean r1 = com.oplusos.systemui.common.util.ScrimUtil.isMiddleGaussianLevel(r14)
                r2 = 1
                r3 = 0
                if (r1 != 0) goto L19
                boolean r1 = com.oplusos.systemui.common.util.ScrimUtil.isHighGaussianLevel(r14)
                if (r1 == 0) goto L17
                goto L19
            L17:
                r1 = r3
                goto L1a
            L19:
                r1 = r2
            L1a:
                boolean r7 = r13.resolveBlurDisabled(r14)
                if (r7 != 0) goto L24
                if (r1 == 0) goto L24
                r8 = r2
                goto L25
            L24:
                r8 = r3
            L25:
                if (r15 == 0) goto L2d
                if (r1 == 0) goto L2d
                if (r0 != 0) goto L2d
                r6 = r2
                goto L2e
            L2d:
                r6 = r3
            L2e:
                if (r6 == 0) goto L40
                if (r8 == 0) goto L40
                boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.getEnableLightFeature()
                if (r0 == 0) goto L40
                boolean r0 = r13.isMaterialStrokeSettingEnabled(r14)
                if (r0 == 0) goto L40
                r10 = r2
                goto L41
            L40:
                r10 = r3
            L41:
                if (r6 == 0) goto L5c
                boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.getEnableMaterialFeature()
                if (r0 == 0) goto L5c
                com.coui.appcompat.COUIMaterialStateManager r0 = com.coui.appcompat.COUIMaterialStateManager.INSTANCE
                r0.getClass()
                boolean r1 = com.coui.appcompat.COUIMaterialStateManager.materialVersionCheck()
                if (r1 == 0) goto L5c
                boolean r0 = r0.getMATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release()
                if (r0 == 0) goto L5c
                r11 = r2
                goto L5d
            L5c:
                r11 = r3
            L5d:
                if (r8 == 0) goto L63
                boolean r3 = r13.resolveMotionPlatform(r14)
            L63:
                r9 = r3
                if (r15 != 0) goto L6a
                com.oplus.systemui.volume.utils.material.VolumeMaterialCapability$PaintBackend r13 = com.oplus.systemui.volume.utils.material.VolumeMaterialCapability.PaintBackend.THEME_RES
            L68:
                r12 = r13
                goto L77
            L6a:
                if (r7 == 0) goto L6f
                com.oplus.systemui.volume.utils.material.VolumeMaterialCapability$PaintBackend r13 = com.oplus.systemui.volume.utils.material.VolumeMaterialCapability.PaintBackend.SOLID
                goto L68
            L6f:
                if (r8 == 0) goto L74
                com.oplus.systemui.volume.utils.material.VolumeMaterialCapability$PaintBackend r13 = com.oplus.systemui.volume.utils.material.VolumeMaterialCapability.PaintBackend.PLATFORM
                goto L68
            L74:
                com.oplus.systemui.volume.utils.material.VolumeMaterialCapability$PaintBackend r13 = com.oplus.systemui.volume.utils.material.VolumeMaterialCapability.PaintBackend.VIEW_ROOT
                goto L68
            L77:
                com.oplus.systemui.volume.utils.material.VolumeMaterialCapability r4 = new com.oplus.systemui.volume.utils.material.VolumeMaterialCapability
                r5 = r15
                r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.utils.material.VolumeMaterialCapability.Companion.resolve(android.content.Context, boolean):com.oplus.systemui.volume.utils.material.VolumeMaterialCapability");
        }

        public final boolean resolveBlurDisabled(Context context) {
            boolean zIsLowGaussianLevel = ScrimUtil.isLowGaussianLevel(context, false);
            boolean z = SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState;
            VolumeFeatureOption.INSTANCE.getClass();
            return (zIsLowGaussianLevel && !VolumeFeatureOption.isVolumeDynamicBlurEnable()) || z;
        }

        public final boolean resolveMotionPlatform(Context context) {
            if (!resolvePlatformBlurEnabled(context)) {
                return false;
            }
            try {
                return ((Boolean) ((PlatformBlurManager) DependencyEx.sDependency.getDependency(PlatformBlurManager.class)).getUseMotionBlur().getValue()).booleanValue();
            } catch (Throwable unused) {
                return ScrimUtil.isHighGaussianLevel(context) || "true".equals(ScrimUtil.ANIM_DYNAMIC_BLUR);
            }
        }

        public final boolean resolvePlatformBlurEnabled(Context context) {
            if (resolveBlurDisabled(context)) {
                return false;
            }
            return ScrimUtil.isHighGaussianLevel(context) || ScrimUtil.isMiddleGaussianLevel(context);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class PaintBackend {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PaintBackend[] $VALUES;
        public static final PaintBackend PLATFORM;
        public static final PaintBackend SOLID;
        public static final PaintBackend THEME_RES;
        public static final PaintBackend VIEW_ROOT;

        static {
            PaintBackend paintBackend = new PaintBackend("THEME_RES", 0);
            THEME_RES = paintBackend;
            PaintBackend paintBackend2 = new PaintBackend("SOLID", 1);
            SOLID = paintBackend2;
            PaintBackend paintBackend3 = new PaintBackend("PLATFORM", 2);
            PLATFORM = paintBackend3;
            PaintBackend paintBackend4 = new PaintBackend("VIEW_ROOT", 3);
            VIEW_ROOT = paintBackend4;
            PaintBackend[] paintBackendArr = {paintBackend, paintBackend2, paintBackend3, paintBackend4};
            $VALUES = paintBackendArr;
            $ENTRIES = EnumEntriesKt.enumEntries(paintBackendArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static PaintBackend valueOf(String str) {
            return (PaintBackend) Enum.valueOf(PaintBackend.class, str);
        }

        public static PaintBackend[] values() {
            return (PaintBackend[]) $VALUES.clone();
        }
    }

    public VolumeMaterialCapability(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, PaintBackend paintBackend) {
        this.isDefaultTheme = z;
        this.baseEffectOk = z2;
        this.blurDisabled = z3;
        this.platformBlurEnabled = z4;
        this.motionPlatform = z5;
        this.lightPackageEnabled = z6;
        this.spotLightEnabled = z7;
        this.paintBackend = paintBackend;
    }

    public static final boolean isLightPackageEnabled(Context context, boolean z) {
        return Companion.isLightPackageEnabled(context, z);
    }

    public static final boolean isMaterialStrokeSettingEnabled(Context context) {
        return Companion.isMaterialStrokeSettingEnabled(context);
    }

    public static final boolean isSpotLightEnabled(Context context, boolean z) {
        return Companion.isSpotLightEnabled(context, z);
    }

    public static final VolumeMaterialCapability resolve(Context context, boolean z) {
        return Companion.resolve(context, z);
    }

    public static final boolean resolveBlurDisabled(Context context) {
        return Companion.resolveBlurDisabled(context);
    }

    public static final boolean resolveMotionPlatform(Context context) {
        return Companion.resolveMotionPlatform(context);
    }

    public static final boolean resolvePlatformBlurEnabled(Context context) {
        return Companion.resolvePlatformBlurEnabled(context);
    }

    public final PaintBackend component8() {
        return this.paintBackend;
    }

    public final VolumeMaterialCapability copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, PaintBackend paintBackend) {
        return new VolumeMaterialCapability(z, z2, z3, z4, z5, z6, z7, paintBackend);
    }

    public final String dumpShort() {
        PaintBackend paintBackend = this.paintBackend;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("theme=", " base=", " paint=", this.isDefaultTheme, this.baseEffectOk);
        sbM.append(paintBackend);
        sbM.append(" platform=");
        sbM.append(this.platformBlurEnabled);
        sbM.append(" motion=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(" lightPkg=", " spot=", sbM, this.motionPlatform, this.lightPackageEnabled);
        sbM.append(this.spotLightEnabled);
        return sbM.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeMaterialCapability)) {
            return false;
        }
        VolumeMaterialCapability volumeMaterialCapability = (VolumeMaterialCapability) obj;
        return this.isDefaultTheme == volumeMaterialCapability.isDefaultTheme && this.baseEffectOk == volumeMaterialCapability.baseEffectOk && this.blurDisabled == volumeMaterialCapability.blurDisabled && this.platformBlurEnabled == volumeMaterialCapability.platformBlurEnabled && this.motionPlatform == volumeMaterialCapability.motionPlatform && this.lightPackageEnabled == volumeMaterialCapability.lightPackageEnabled && this.spotLightEnabled == volumeMaterialCapability.spotLightEnabled && this.paintBackend == volumeMaterialCapability.paintBackend;
    }

    public final boolean getBaseEffectOk() {
        return this.baseEffectOk;
    }

    public final boolean getBlurDisabled() {
        return this.blurDisabled;
    }

    public final boolean getLightPackageEnabled() {
        return this.lightPackageEnabled;
    }

    public final boolean getMotionPlatform() {
        return this.motionPlatform;
    }

    public final PaintBackend getPaintBackend() {
        return this.paintBackend;
    }

    public final boolean getPlatformBlurEnabled() {
        return this.platformBlurEnabled;
    }

    public final boolean getSpotLightEnabled() {
        return this.spotLightEnabled;
    }

    public final boolean getUsesPlatformPaint() {
        return this.paintBackend == PaintBackend.PLATFORM;
    }

    public final boolean getUsesSolidPaint() {
        PaintBackend paintBackend = this.paintBackend;
        return paintBackend == PaintBackend.SOLID || paintBackend == PaintBackend.THEME_RES;
    }

    public final boolean getUsesViewRootPaint() {
        return this.paintBackend == PaintBackend.VIEW_ROOT;
    }

    public final int hashCode() {
        return this.paintBackend.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isDefaultTheme) * 31, 31, this.baseEffectOk), 31, this.blurDisabled), 31, this.platformBlurEnabled), 31, this.motionPlatform), 31, this.lightPackageEnabled), 31, this.spotLightEnabled);
    }

    public String toString() {
        PaintBackend paintBackend = this.paintBackend;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("VolumeMaterialCapability(isDefaultTheme=", ", baseEffectOk=", ", blurDisabled=", this.isDefaultTheme, this.baseEffectOk);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", platformBlurEnabled=", ", motionPlatform=", sbM, this.blurDisabled, this.platformBlurEnabled);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", lightPackageEnabled=", ", spotLightEnabled=", sbM, this.motionPlatform, this.lightPackageEnabled);
        sbM.append(this.spotLightEnabled);
        sbM.append(", paintBackend=");
        sbM.append(paintBackend);
        sbM.append(")");
        return sbM.toString();
    }
}
