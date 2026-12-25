package com.oplus.systemui.keyguard.anim;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Log;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Scalar;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.olivelink.SpringType;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKgdAnimParams {
    public static final OplusKgdAnimParams INSTANCE = new OplusKgdAnimParams();
    private static final TimeInterpolator INTERPOLATOR_SCALE_FADE = new COUIEaseInterpolator();
    public static final String KEYGUARD_EXIT_ANIMATION_DURATION_TAG = "keyguard_exit_animation_duration";
    private static final String KEY_SP_KEYGUARD_EXIT_DURATION = "key_sp_keyguard_exit_duration";
    private static final String OLIVE_LINK_SERVER_NAME = "kgd_anim";
    private static final String SP_KEYGUARD_EXIT_DURATION = "sp_keyguard_exit_duration";
    private static final String TAG = "OplusKgdAnimParams";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class BouncerAnimation {
        private static final String GROUP_NAME = "密码盘相关动画场景";
        public static final BouncerAnimation INSTANCE = new BouncerAnimation();
        private static final Lazy BOUNCER_SCRIM_BIOMETRIC_MESSAGE$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(1));
        private static final Lazy BOUNCER_SCRIM_BIOMETRIC_SHOW_PASSWARD$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(2));

        public final Spring getBOUNCER_SCRIM_BIOMETRIC_MESSAGE() {
            return (Spring) BOUNCER_SCRIM_BIOMETRIC_MESSAGE$delegate.getValue();
        }

        public final Spring getBOUNCER_SCRIM_BIOMETRIC_SHOW_PASSWARD() {
            return (Spring) BOUNCER_SCRIM_BIOMETRIC_SHOW_PASSWARD$delegate.getValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class PanelPanoramic {
        private static final String GROUP_NAME = "全景AOD场景动画";
        public static final PanelPanoramic INSTANCE = new PanelPanoramic();
        private static final Lazy PANORAMIC_SCALE_OSPRING_DATA_SCREEN_ON$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(0));
        private static final Lazy PANORAMIC_SCALE_OSPRING_DATA_SCREEN_OFF$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(4));
        private static final Lazy PANORAMIC_WALLPAPER_SCALE_OSPRING_DATA_SCREEN_ON$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(5));
        private static final Lazy PANORAMIC_WALLPAPER_SCALE_OSPRING_DATA_SCREEN_OFF$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(6));
        private static final Lazy PANORAMIC_ALPHA_OSPRING_DATA$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(7));
        private static final Lazy PANORAMIC_MASK_ALPHA_OSPRING_DATA_UNLOCK_TO_ADO$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(8));
        private static final Lazy PANORAMIC_ALPHA_OSPRING_DATA_OFF_TO_AOD$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(9));
        private static final Lazy PANORAMIC_ALPHA_OSPRING_DATA_AOD_TO_OFF$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(10));
        private static final Lazy OFF_TO_PANORAMIC_AOD_DURATION$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(11));
        private static final Lazy PANORAMIC_AOD_TO_OFF_DURATION$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(12));
        private static final Lazy LOCKSCREEN_TO_PANORAMIC_AOD_DURATION$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(13));
        private static final Lazy PANORAMIC_AOD_TO_LOCKSCREEN_DURATION$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(14));
        private static final Lazy LOCKSCREEN_TO_PANORAMIC_AOD_WALLPAPER_DURATION$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(15));
        private static final Lazy PANORAMIC_AOD_TO_LOCKSCREEN_WALLPAPER_DURATION$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(16));
        private static final Lazy UNLOCK_TO_PANORAMIC_AOD_DURATION$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(17));
        private static final Lazy UNLOCK_TO_PANORAMIC_AOD_APPEARING_DURATION$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(18));
        private static final Lazy UNLOCK_TO_PANORAMIC_AOD_MASK_DURATION$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(19));
        private static final Lazy BACKGROUND_MASK_ALPHA_IN_PANORAMIC$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(20));
        private static final Lazy NONE_LOCAL_HBM_ALPHA_MASK_IN_DURATION$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(21));
        private static final Lazy NONE_LOCAL_HBM_ALPHA_MASK_OUT_DELAY$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(3));

        public final Scalar getBACKGROUND_MASK_ALPHA_IN_PANORAMIC() {
            return (Scalar) BACKGROUND_MASK_ALPHA_IN_PANORAMIC$delegate.getValue();
        }

        public final Scalar getLOCKSCREEN_TO_PANORAMIC_AOD_DURATION() {
            return (Scalar) LOCKSCREEN_TO_PANORAMIC_AOD_DURATION$delegate.getValue();
        }

        public final Scalar getLOCKSCREEN_TO_PANORAMIC_AOD_WALLPAPER_DURATION() {
            return (Scalar) LOCKSCREEN_TO_PANORAMIC_AOD_WALLPAPER_DURATION$delegate.getValue();
        }

        public final Scalar getNONE_LOCAL_HBM_ALPHA_MASK_IN_DURATION() {
            return (Scalar) NONE_LOCAL_HBM_ALPHA_MASK_IN_DURATION$delegate.getValue();
        }

        public final Scalar getNONE_LOCAL_HBM_ALPHA_MASK_OUT_DELAY() {
            return (Scalar) NONE_LOCAL_HBM_ALPHA_MASK_OUT_DELAY$delegate.getValue();
        }

        public final Scalar getOFF_TO_PANORAMIC_AOD_DURATION() {
            return (Scalar) OFF_TO_PANORAMIC_AOD_DURATION$delegate.getValue();
        }

        public final Spring getPANORAMIC_ALPHA_OSPRING_DATA() {
            return (Spring) PANORAMIC_ALPHA_OSPRING_DATA$delegate.getValue();
        }

        public final Spring getPANORAMIC_ALPHA_OSPRING_DATA_AOD_TO_OFF() {
            return (Spring) PANORAMIC_ALPHA_OSPRING_DATA_AOD_TO_OFF$delegate.getValue();
        }

        public final Spring getPANORAMIC_ALPHA_OSPRING_DATA_OFF_TO_AOD() {
            return (Spring) PANORAMIC_ALPHA_OSPRING_DATA_OFF_TO_AOD$delegate.getValue();
        }

        public final Scalar getPANORAMIC_AOD_TO_LOCKSCREEN_DURATION() {
            return (Scalar) PANORAMIC_AOD_TO_LOCKSCREEN_DURATION$delegate.getValue();
        }

        public final Scalar getPANORAMIC_AOD_TO_LOCKSCREEN_WALLPAPER_DURATION() {
            return (Scalar) PANORAMIC_AOD_TO_LOCKSCREEN_WALLPAPER_DURATION$delegate.getValue();
        }

        public final Scalar getPANORAMIC_AOD_TO_OFF_DURATION() {
            return (Scalar) PANORAMIC_AOD_TO_OFF_DURATION$delegate.getValue();
        }

        public final Spring getPANORAMIC_MASK_ALPHA_OSPRING_DATA_UNLOCK_TO_ADO() {
            return (Spring) PANORAMIC_MASK_ALPHA_OSPRING_DATA_UNLOCK_TO_ADO$delegate.getValue();
        }

        public final Spring getPANORAMIC_SCALE_OSPRING_DATA_SCREEN_OFF() {
            return (Spring) PANORAMIC_SCALE_OSPRING_DATA_SCREEN_OFF$delegate.getValue();
        }

        public final Spring getPANORAMIC_SCALE_OSPRING_DATA_SCREEN_ON() {
            return (Spring) PANORAMIC_SCALE_OSPRING_DATA_SCREEN_ON$delegate.getValue();
        }

        public final Spring getPANORAMIC_WALLPAPER_SCALE_OSPRING_DATA_SCREEN_OFF() {
            return (Spring) PANORAMIC_WALLPAPER_SCALE_OSPRING_DATA_SCREEN_OFF$delegate.getValue();
        }

        public final Spring getPANORAMIC_WALLPAPER_SCALE_OSPRING_DATA_SCREEN_ON() {
            return (Spring) PANORAMIC_WALLPAPER_SCALE_OSPRING_DATA_SCREEN_ON$delegate.getValue();
        }

        public final Scalar getUNLOCK_TO_PANORAMIC_AOD_APPEARING_DURATION() {
            return (Scalar) UNLOCK_TO_PANORAMIC_AOD_APPEARING_DURATION$delegate.getValue();
        }

        public final Scalar getUNLOCK_TO_PANORAMIC_AOD_DURATION() {
            return (Scalar) UNLOCK_TO_PANORAMIC_AOD_DURATION$delegate.getValue();
        }

        public final Scalar getUNLOCK_TO_PANORAMIC_AOD_MASK_DURATION() {
            return (Scalar) UNLOCK_TO_PANORAMIC_AOD_MASK_DURATION$delegate.getValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class SwipeUnlockBounce {
        private static final String GROUP_NAME = "上滑解锁回弹动画";
        public static final SwipeUnlockBounce INSTANCE = new SwipeUnlockBounce();
        private static final Lazy BOUNCE_SPRING_DATA$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(22));
        private static final Lazy STIFFNESS_MIN$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(23));
        private static final Lazy DAMPING_RATIO_MIN$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(24));
        private static final Lazy VELOCITY_MIN_PX_PER_S$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(25));
        private static final Lazy VELOCITY_MAX_PX_PER_S$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(26));
        private static final Lazy SCALE_START_VELOCITY_MAX$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdAnimParams$PanelPanoramic$$ExternalSyntheticLambda0(27));

        public final Spring getBOUNCE_SPRING_DATA() {
            return (Spring) BOUNCE_SPRING_DATA$delegate.getValue();
        }

        public final Scalar getDAMPING_RATIO_MIN() {
            return (Scalar) DAMPING_RATIO_MIN$delegate.getValue();
        }

        public final Scalar getSCALE_START_VELOCITY_MAX() {
            return (Scalar) SCALE_START_VELOCITY_MAX$delegate.getValue();
        }

        public final Scalar getSTIFFNESS_MIN() {
            return (Scalar) STIFFNESS_MIN$delegate.getValue();
        }

        public final Scalar getVELOCITY_MAX_PX_PER_S() {
            return (Scalar) VELOCITY_MAX_PX_PER_S$delegate.getValue();
        }

        public final Scalar getVELOCITY_MIN_PX_PER_S() {
            return (Scalar) VELOCITY_MIN_PX_PER_S$delegate.getValue();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int getKeyguardExitAlphaAnimationDuration(android.content.Context r3) {
        /*
            com.oplus.keyguard.utils.KeyguardUtils$Companion r0 = com.oplus.keyguard.utils.KeyguardUtils.Companion
            boolean r1 = r0.getCLASSIC_ANIM_LEVEL_IS_VALID()
            boolean r1 = com.oplusos.systemui.common.util.ScrimUtil.isMiddleOrHighAnimLevel(r3, r1)
            if (r1 != 0) goto L25
            boolean r0 = r0.getCLASSIC_ANIM_LEVEL_IS_VALID()
            boolean r0 = com.oplusos.systemui.common.util.ScrimUtil.isBPAnimLevel(r0)
            if (r0 == 0) goto L22
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isSupportAdaptiveSmoothAnim()
            if (r0 == 0) goto L22
            goto L25
        L22:
            r0 = 300(0x12c, float:4.2E-43)
            goto L27
        L25:
            r0 = 200(0xc8, float:2.8E-43)
        L27:
            java.lang.String r1 = "sp_keyguard_exit_duration"
            r2 = 0
            android.content.SharedPreferences r3 = r3.getSharedPreferences(r1, r2)
            java.lang.String r1 = "key_sp_keyguard_exit_duration"
            int r3 = r3.getInt(r1, r0)
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto L4c
            java.lang.String r0 = "Keyguard"
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r0)
            if (r0 == 0) goto L4c
            java.lang.String r0 = "getKeyguardExitAlphaAnimationDuration resultValue:"
            java.lang.String r1 = "OplusKgdAnimParams-->"
            java.lang.String r2 = "SystemUi--Keyguard"
            com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0.m(r3, r0, r1, r2)
        L4c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.OplusKgdAnimParams.getKeyguardExitAlphaAnimationDuration(android.content.Context):int");
    }

    public static float swipeUnlockVelocityFraction(float f) {
        SwipeUnlockBounce swipeUnlockBounce = SwipeUnlockBounce.INSTANCE;
        float fFloatValue = swipeUnlockBounce.getVELOCITY_MIN_PX_PER_S().get().floatValue();
        float fFloatValue2 = swipeUnlockBounce.getVELOCITY_MAX_PX_PER_S().get().floatValue();
        float fAbs = Math.abs(f);
        float fCoerceIn = RangesKt___RangesKt.coerceIn((fAbs - fFloatValue) / (fFloatValue2 - fFloatValue), 0.0f, 1.0f);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", KeyguardVFXController$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("swipeUnlockVelocityFraction raw:", fCoerceIn, " velMin:", fFloatValue, " velMax:"), fFloatValue2, " absVel:", fAbs, "OplusKgdAnimParams-->"));
        }
        return fCoerceIn;
    }

    public static final void updateKeyguardExitAlphaAnimationDuration(Context context, int i) {
        context.getSharedPreferences(SP_KEYGUARD_EXIT_DURATION, 0).edit().putInt(KEY_SP_KEYGUARD_EXIT_DURATION, i).apply();
    }

    public final TimeInterpolator getINTERPOLATOR_SCALE_FADE() {
        return INTERPOLATOR_SCALE_FADE;
    }

    public final int getLockscreenUnlockBlurMax() {
        return 80;
    }

    public final int getNotificationWorkShopFadeInAlphaDuration() {
        return 400;
    }

    public final TimeInterpolator getNotificationWorkShopFadeInInterpolator() {
        return new COUISpringInterpolator(157.91d, 0.9d, 0.0d, 1.0f, 6666.0f);
    }

    public final int getNotificationWorkShopFadeInStartDelay(Context context) {
        ScrimUtil.isLowGaussianLevel(context, false);
        return 133;
    }

    public final int getNotificationWorkShopFadeInTranslationDuration() {
        return 500;
    }

    public final int getNotificationWorkShopFadeInTranslationY() {
        return 60;
    }

    public final TimeInterpolator getOSpringAnimInterpolator() {
        return new COUISpringInterpolator(100.0d, 1.0d, 0.0d, 0.0f, 0.0f);
    }

    public final TimeInterpolator getOneshotAnimInterpolator() {
        return new COUISpringInterpolator(500.0d, 1.0d, 0.0d, 0.0f, 0.0f);
    }

    public final float getSwipeUnlockBounceVelocityMin() {
        return SwipeUnlockBounce.INSTANCE.getVELOCITY_MIN_PX_PER_S().get().floatValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001f, code lost:
    
        if (com.oplusos.systemui.common.feature.KeyguardFeatureOption.isSupportAdaptiveSmoothAnim() != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.TimeInterpolator getUnlockAnimInterpolator(android.content.Context r4) {
        /*
            r3 = this;
            com.oplus.keyguard.utils.KeyguardUtils$Companion r3 = com.oplus.keyguard.utils.KeyguardUtils.Companion
            boolean r0 = r3.getCLASSIC_ANIM_LEVEL_IS_VALID()
            boolean r4 = com.oplusos.systemui.common.util.ScrimUtil.isMiddleOrHighAnimLevel(r4, r0)
            if (r4 != 0) goto L31
            boolean r3 = r3.getCLASSIC_ANIM_LEVEL_IS_VALID()
            boolean r3 = com.oplusos.systemui.common.util.ScrimUtil.isBPAnimLevel(r3)
            if (r3 == 0) goto L22
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r3 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r3.getClass()
            boolean r3 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isSupportAdaptiveSmoothAnim()
            if (r3 == 0) goto L22
            goto L31
        L22:
            android.view.animation.PathInterpolator r3 = new android.view.animation.PathInterpolator
            r4 = 1036831949(0x3dcccccd, float:0.1)
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 1050253722(0x3e99999a, float:0.3)
            r2 = 0
            r3.<init>(r1, r2, r4, r0)
            return r3
        L31:
            com.coui.appcompat.animation.COUIEaseInterpolator r3 = new com.coui.appcompat.animation.COUIEaseInterpolator
            r3.<init>()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.OplusKgdAnimParams.getUnlockAnimInterpolator(android.content.Context):android.animation.TimeInterpolator");
    }

    public final TimeInterpolator getUnlockSpringAnimInterpolator() {
        return new COUISpringInterpolator(61.69d, 1.0d, 0.0d, 0.8f, 0.0f);
    }

    public final int getWallpaperScreenOffAnimDuration(Context context) {
        SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
        if (companion.isPanoramicAodEnable(context)) {
            return PanelPanoramic.INSTANCE.getLOCKSCREEN_TO_PANORAMIC_AOD_WALLPAPER_DURATION().get().intValue();
        }
        if (companion.isWorkShopAodEnable(context)) {
            return ScrimUtil.isMiddleOrHighAnimLevel(context, KeyguardUtils.Companion.getCLASSIC_ANIM_LEVEL_IS_VALID()) ? 500 : 400;
        }
        return 200;
    }

    public final int getWallpaperScreenOnAnimDuration(Context context) {
        return SmoothTransitionController.Companion.isPanoramicAodEnable(context) ? PanelPanoramic.INSTANCE.getPANORAMIC_AOD_TO_LOCKSCREEN_WALLPAPER_DURATION().get().intValue() : ScrimUtil.isMiddleOrHighAnimLevel(context, KeyguardUtils.Companion.getCLASSIC_ANIM_LEVEL_IS_VALID()) ? 800 : 400;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getWallpaperUnlockAnimDuration(android.content.Context r3) {
        /*
            r2 = this;
            com.oplus.keyguard.utils.KeyguardUtils$Companion r2 = com.oplus.keyguard.utils.KeyguardUtils.Companion
            boolean r0 = r2.getCLASSIC_ANIM_LEVEL_IS_VALID()
            boolean r3 = com.oplusos.systemui.common.util.ScrimUtil.isMiddleOrHighAnimLevel(r3, r0)
            java.lang.String r0 = "SystemUi--Keyguard"
            java.lang.String r1 = "Keyguard"
            if (r3 == 0) goto L51
            com.oplusos.systemui.common.util.BrandUtils r2 = com.oplusos.systemui.common.util.BrandUtils.INSTANCE
            r2.getClass()
            boolean r2 = com.oplusos.systemui.common.util.BrandUtils.isOneplus
            if (r2 == 0) goto L4e
            com.oplusos.systemui.common.feature.FeatureOption r2 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r2.getClass()
            boolean r2 = com.oplusos.systemui.common.feature.FeatureOption.isExpRegion()
            if (r2 == 0) goto L4e
            boolean r2 = com.oplusos.systemui.common.feature.FeatureOption.isLightOs()
            if (r2 != 0) goto L4e
            boolean r2 = com.oplusos.systemui.common.feature.FeatureOption.isFoldDevice()
            if (r2 != 0) goto L4e
            com.oplus.systemui.statusbar.observer.LauncherAnimSpeedObserver$Companion r2 = com.oplus.systemui.statusbar.observer.LauncherAnimSpeedObserver.Companion
            com.oplus.systemui.statusbar.observer.LauncherAnimSpeedObserver r2 = r2.getInstance()
            boolean r2 = r2.isLauncherAnimEnhanceMode
            if (r2 == 0) goto L4e
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r2 == 0) goto L4b
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r1)
            if (r2 == 0) goto L4b
            java.lang.String r2 = "OplusKgdAnimParams-->getWallpaperUnlockAnimDuration custom:800"
            android.util.Log.d(r0, r2)
        L4b:
            r2 = 800(0x320, float:1.121E-42)
            return r2
        L4e:
            r2 = 1100(0x44c, float:1.541E-42)
            return r2
        L51:
            boolean r2 = r2.getCLASSIC_ANIM_LEVEL_IS_VALID()
            boolean r2 = com.oplusos.systemui.common.util.ScrimUtil.isBPAnimLevel(r2)
            if (r2 == 0) goto L69
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r2 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r2.getClass()
            boolean r2 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isSupportAdaptiveSmoothAnim()
            if (r2 == 0) goto L69
            r2 = 650(0x28a, float:9.11E-43)
            goto L6b
        L69:
            r2 = 500(0x1f4, float:7.0E-43)
        L6b:
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r3 == 0) goto L7e
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r1)
            if (r3 == 0) goto L7e
            java.lang.String r3 = "getWallpaperUnlockAnimDuration bpWallpaperUnlockDuration:"
            java.lang.String r1 = "OplusKgdAnimParams-->"
            com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0.m(r2, r3, r1, r0)
        L7e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.OplusKgdAnimParams.getWallpaperUnlockAnimDuration(android.content.Context):int");
    }

    public final TimeInterpolator getWidgetsOpenInterpolator() {
        return new COUISpringInterpolator(0.99d, 0.0d);
    }

    public final void initOliveLink(Context context) {
        OliveLinkConnector.INSTANCE.start(context, OLIVE_LINK_SERVER_NAME);
    }

    public final COUISpringInterpolator toCOUIStiffnessSpring(Spring spring) {
        return new COUISpringInterpolator(spring.stiffness(), spring.dampingRatio(), 0.0d, 0.0f, 0.0f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class SpringData {
        public final float bounce;
        public final float dampingRatio;
        public final float response;
        private final SpringType springType;
        public final float stiffness;
        public final float velocity;

        public SpringData(float f, float f2, float f3, float f4, float f5, SpringType springType) {
            this.bounce = f;
            this.response = f2;
            this.velocity = f3;
            this.stiffness = f4;
            this.dampingRatio = f5;
            this.springType = springType;
        }

        public final SpringType component6() {
            return this.springType;
        }

        public final SpringData copy(float f, float f2, float f3, float f4, float f5, SpringType springType) {
            return new SpringData(f, f2, f3, f4, f5, springType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpringData)) {
                return false;
            }
            SpringData springData = (SpringData) obj;
            return Float.compare(this.bounce, springData.bounce) == 0 && Float.compare(this.response, springData.response) == 0 && Float.compare(this.velocity, springData.velocity) == 0 && Float.compare(this.stiffness, springData.stiffness) == 0 && Float.compare(this.dampingRatio, springData.dampingRatio) == 0 && this.springType == springData.springType;
        }

        public final float getBounce() {
            return this.bounce;
        }

        public final float getDampingRatio() {
            return this.dampingRatio;
        }

        public final float getResponse() {
            return this.response;
        }

        public final SpringType getSpringType() {
            return this.springType;
        }

        public final float getStiffness() {
            return this.stiffness;
        }

        public final float getVelocity() {
            return this.velocity;
        }

        public final int hashCode() {
            return this.springType.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.dampingRatio, ChangeSize$$ExternalSyntheticOutline0.m(this.stiffness, ChangeSize$$ExternalSyntheticOutline0.m(this.velocity, ChangeSize$$ExternalSyntheticOutline0.m(this.response, Float.hashCode(this.bounce) * 31, 31), 31), 31), 31);
        }

        public String toString() {
            SpringType springType = this.springType;
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("SpringData(bounce=", this.bounce, ", response=", this.response, ", velocity=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.velocity, ", stiffness=", this.stiffness, ", dampingRatio=");
            sbM.append(this.dampingRatio);
            sbM.append(", springType=");
            sbM.append(springType);
            sbM.append(")");
            return sbM.toString();
        }

        public /* synthetic */ SpringData(float f, float f2) {
            this(0.0f, 0.0f, 0.0f, f, f2, SpringType.SPRING_ANIMATION);
        }
    }

    public final COUISpringInterpolator toCOUIStiffnessSpring(SpringData springData) {
        return new COUISpringInterpolator(springData.getStiffness(), springData.getDampingRatio(), 0.0d, 0.0f, 0.0f);
    }
}
