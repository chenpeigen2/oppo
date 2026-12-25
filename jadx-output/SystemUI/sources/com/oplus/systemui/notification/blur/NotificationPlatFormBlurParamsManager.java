package com.oplus.systemui.notification.blur;

import android.content.Context;
import android.util.Log;
import com.oplus.posteffect.params.GradientStrokeLineParams;
import com.oplus.posteffect.params.InnerShadowParams;
import com.oplus.systemui.notification.blur.NotificationBlurMixColorParams;
import com.oplus.systemui.notification.blur.NotificationGradientStrokeLineAdapter;
import com.oplus.systemui.notification.blur.NotificationInnerShadowAdapter;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplusos.systemui.common.blurability.BlurMixConfig;
import com.oplusos.systemui.common.blurability.MixColorWithShader;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.NotifiAndQsPlatformBlurExKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationPlatFormBlurParamsManager {
    public static final NotificationPlatFormBlurParamsManager INSTANCE = new NotificationPlatFormBlurParamsManager();
    private static final String TAG = "NotificationPlatFormBlu";
    public static volatile float cachedBaseHeightPx;
    public static volatile float cachedBaseWidthPx;

    public static NotificationInnerShadowAdapter.NotificationInnerShadowGroup getCurrentNotificationInnerShadowGroup(NotificationBlurMode notificationBlurMode) {
        return notificationBlurMode.getShade() ? !notificationBlurMode.getLight() ? NotificationInnerShadowAdapter.NotificationInnerShadowDarkGroup.INSTANCE : NotificationInnerShadowAdapter.NotificationInnerShadowLightGroup.INSTANCE : isRegionA(notificationBlurMode) ? NotificationInnerShadowAdapter.KeyguardNotificationAInnerShadowGroup.INSTANCE : NotificationInnerShadowAdapter.KeyguardNotificationInnerShadowGroup.INSTANCE;
    }

    public static NotificationGradientStrokeLineAdapter.NotificationStrokeLineGroup getCurrentNotificationStrokeLineGroup(NotificationBlurMode notificationBlurMode) {
        return notificationBlurMode.getShade() ? !notificationBlurMode.getLight() ? NotificationGradientStrokeLineAdapter.NotificationStrokeLineDarkGroup.INSTANCE : NotificationGradientStrokeLineAdapter.NotificationStrokeLineLightGroup.INSTANCE : isRegionA(notificationBlurMode) ? NotificationGradientStrokeLineAdapter.KeyguardNotificationAStrokeLineGroup.INSTANCE : NotificationGradientStrokeLineAdapter.KeyguardNotificationBStrokeLineGroup.INSTANCE;
    }

    public static boolean isRegionA(NotificationBlurMode notificationBlurMode) {
        return NotificationBlurMode.WALLPAPER_A == notificationBlurMode;
    }

    public static Pair rectLineFadeForSize(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = (f4 + f3) * 2.0f;
        float f8 = (f6 + f5) * 2.0f;
        float f9 = f + f2;
        float f10 = f9 * f7;
        if (f10 > f3) {
            float f11 = f2 * f7;
            return TuplesKt.to(Float.valueOf((((f10 - f3) + f5) - f11) / f8), Float.valueOf(f11 / f8));
        }
        float f12 = f3 - f10;
        if (f9 <= 0.0f) {
            return TuplesKt.to(Float.valueOf(f), Float.valueOf(f2));
        }
        float f13 = (f5 - f12) / f8;
        return TuplesKt.to(Float.valueOf((f * f13) / f9), Float.valueOf((f13 * f2) / f9));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean applyAodProgressToCapsule(com.oplus.posteffect.params.GradientStrokeLineParams r8, com.oplus.posteffect.params.InnerShadowParams r9, float r10, float r11, java.lang.Float r12) {
        /*
            r7 = this;
            r7 = 1
            r0 = 0
            if (r9 == 0) goto L5a
            float r1 = r9.getOffsetShadowMaxAlpha()
            float r2 = r9.getOffsetShadowMinAlpha()
            float r3 = r9.getNoOffsetShadowAlpha()
            float r4 = r9.getOffsetShadowScaleX()
            com.oplus.systemui.notification.blur.NotificationInnerShadowAdapter$CapsuleInnerShadowGroup r5 = com.oplus.systemui.notification.blur.NotificationInnerShadowAdapter.CapsuleInnerShadowGroup.INSTANCE
            float r6 = r5.resolveOffsetShadowMaxAlpha()
            float r6 = r6 * r11
            r9.setOffsetShadowMaxAlpha(r6)
            float r6 = r5.resolveOffsetShadowMinAlpha()
            float r6 = r6 * r11
            r9.setOffsetShadowMinAlpha(r6)
            float r5 = r5.resolveNoOffsetShadowAlpha()
            float r5 = r5 * r11
            r9.setNoOffsetShadowAlpha(r5)
            if (r12 == 0) goto L37
            float r11 = r12.floatValue()
            r9.setOffsetShadowScaleX(r11)
        L37:
            float r11 = r9.getOffsetShadowMaxAlpha()
            int r11 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r11 != 0) goto L58
            float r11 = r9.getOffsetShadowMinAlpha()
            int r11 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r11 != 0) goto L58
            float r11 = r9.getNoOffsetShadowAlpha()
            int r11 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r11 != 0) goto L58
            float r9 = r9.getOffsetShadowScaleX()
            int r9 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r9 != 0) goto L58
            goto L5a
        L58:
            r9 = r7
            goto L5b
        L5a:
            r9 = r0
        L5b:
            if (r8 == 0) goto L8b
            float r11 = r8.getStrokeLineAlphaNear()
            float r12 = r8.getStrokeLineAlphaFar()
            com.oplus.systemui.notification.blur.NotificationGradientStrokeLineAdapter$CapsuleStrokeLineGroup r1 = com.oplus.systemui.notification.blur.NotificationGradientStrokeLineAdapter.CapsuleStrokeLineGroup.INSTANCE
            float r2 = r1.resolveStrokeLineAlphaNear()
            float r2 = r2 * r10
            r8.setStrokeLineAlphaNear(r2)
            float r1 = r1.resolveStrokeLineAlphaFar()
            float r1 = r1 * r10
            r8.setStrokeLineAlphaFar(r1)
            if (r9 != 0) goto L8a
            float r9 = r8.getStrokeLineAlphaNear()
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 != 0) goto L8a
            float r8 = r8.getStrokeLineAlphaFar()
            int r8 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r8 != 0) goto L8a
            return r0
        L8a:
            return r7
        L8b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.blur.NotificationPlatFormBlurParamsManager.applyAodProgressToCapsule(com.oplus.posteffect.params.GradientStrokeLineParams, com.oplus.posteffect.params.InnerShadowParams, float, float, java.lang.Float):boolean");
    }

    public final void applyAodProgressToNotificationBlurParams(GradientStrokeLineParams gradientStrokeLineParams, InnerShadowParams innerShadowParams, float f, NotificationBlurMode notificationBlurMode) {
        if (gradientStrokeLineParams != null) {
            INSTANCE.getClass();
            NotificationGradientStrokeLineAdapter.NotificationStrokeLineGroup currentNotificationStrokeLineGroup = getCurrentNotificationStrokeLineGroup(notificationBlurMode);
            float f2 = 1.0f - f;
            gradientStrokeLineParams.setStrokeLineAlphaNear(currentNotificationStrokeLineGroup.resolveStrokeLineAlphaNear() * f2);
            gradientStrokeLineParams.setStrokeLineAlphaFar(currentNotificationStrokeLineGroup.resolveStrokeLineAlphaFar() * f2);
        }
        if (innerShadowParams != null) {
            INSTANCE.getClass();
            NotificationInnerShadowAdapter.NotificationInnerShadowGroup currentNotificationInnerShadowGroup = getCurrentNotificationInnerShadowGroup(notificationBlurMode);
            float f3 = 1.0f - f;
            innerShadowParams.setOffsetShadowMaxAlpha(currentNotificationInnerShadowGroup.resolveOffsetShadowMaxAlpha() * f3);
            innerShadowParams.setOffsetShadowMinAlpha(currentNotificationInnerShadowGroup.resolveOffsetShadowMinAlpha() * f3);
            innerShadowParams.setNoOffsetShadowAlpha(currentNotificationInnerShadowGroup.resolveNoOffsetShadowAlpha() * f3);
        }
    }

    public final BlurMixConfig.BlurMixSingleWithShader closeAllPlatformMixConfig(NotificationBlurMode notificationBlurMode) {
        NotificationBlurMixColorParams.NormalCardMixedColors normalCardMixedColors = isRegionA(notificationBlurMode) ? NotificationBlurMixColorParams.DecoratorsCardMixedColorsA.INSTANCE : NotificationBlurMixColorParams.DecoratorsCardMixedColorsB.INSTANCE;
        return new BlurMixConfig.BlurMixSingleWithShader(new MixColorWithShader(5, normalCardMixedColors.getTopLayerColor(), 3, normalCardMixedColors.getBottomLayerColor()));
    }

    public final BlurMixConfig.BlurMixMultiWithShader expandGroupHeaderBtnPlatformMixConfig(NotificationBlurMode notificationBlurMode, String str, boolean z) {
        boolean light = notificationBlurMode.getLight();
        boolean z2 = !light;
        boolean shade = notificationBlurMode.getShade();
        NotificationBlurMixColorParams.NormalCardMixedColors normalCardMixedColors = isRegionA(notificationBlurMode) ? NotificationBlurMixColorParams.ExpandHeaderBtnMixedColorsA.INSTANCE : NotificationBlurMode.WALLPAPER_B == notificationBlurMode ? NotificationBlurMixColorParams.ExpandHeaderBtnMixedColorsB.INSTANCE : !light ? NotificationBlurMixColorParams.ExpandHeaderBtnMixedColorsDark.INSTANCE : NotificationBlurMixColorParams.ExpandHeaderBtnMixedColorsLight.INSTANCE;
        BlurMixConfig.BlurMixMultiWithShader blurMixMultiWithShaderPanelElementPlatformMixWithShaderConfig = NotifiAndQsPlatformBlurExKt.panelElementPlatformMixWithShaderConfig(new MixColorWithShader(5, normalCardMixedColors.getTopLayerColor(), 3, normalCardMixedColors.getBottomLayerColor()), z2, shade);
        INSTANCE.updateMirrorScale(ViewBlurManager.CardType.EXPAND_GROUP_BUTTON, notificationBlurMode, blurMixMultiWithShaderPanelElementPlatformMixWithShaderConfig, z);
        return blurMixMultiWithShaderPanelElementPlatformMixWithShaderConfig;
    }

    public final GradientStrokeLineParams getGradientStrokeLineParams(ViewBlurManager.CardType cardType, NotificationBlurMode notificationBlurMode) {
        NotificationEffectRepository.Companion.getClass();
        if (!NotificationEffectRepository.isSupportBlurStroke) {
            return null;
        }
        int iOrdinal = cardType.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 2) {
                return NotificationGradientStrokeLineAdapter.CapsuleStrokeLineGroup.INSTANCE.createStrokeLineParams();
            }
            if (iOrdinal == 3 || iOrdinal == 6) {
                return NotificationGradientStrokeLineAdapter.DecoratorsStrokeLineGroup.INSTANCE.createStrokeLineParams();
            }
            if (iOrdinal != 7) {
                return null;
            }
        }
        return getCurrentNotificationStrokeLineGroup(notificationBlurMode).createStrokeLineParams();
    }

    public final InnerShadowParams getInnerShadowParams(ViewBlurManager.CardType cardType, NotificationBlurMode notificationBlurMode) {
        NotificationEffectRepository.Companion.getClass();
        if (!NotificationEffectRepository.isSupportBlurStroke) {
            return null;
        }
        int iOrdinal = cardType.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 2) {
                return NotificationInnerShadowAdapter.CapsuleInnerShadowGroup.INSTANCE.createInnerShadowParams();
            }
            if (iOrdinal == 3 || iOrdinal == 6) {
                return NotificationInnerShadowAdapter.DecoratorsInnerShadowGroup.INSTANCE.createInnerShadowParams();
            }
            if (iOrdinal != 7) {
                return null;
            }
        }
        return getCurrentNotificationInnerShadowGroup(notificationBlurMode).createInnerShadowParams();
    }

    public final GradientStrokeLineParams getKeyguardStackingGradientStrokeLineParams(int i, NotificationBlurMode notificationBlurMode) {
        NotificationEffectRepository.Companion.getClass();
        if (NotificationEffectRepository.isSupportBlurStroke) {
            return (i != 1 ? i != 2 ? notificationBlurMode == NotificationBlurMode.WALLPAPER_A ? NotificationGradientStrokeLineAdapter.KeyguardNotificationAStrokeLineGroup.INSTANCE : NotificationGradientStrokeLineAdapter.KeyguardNotificationBStrokeLineGroup.INSTANCE : notificationBlurMode == NotificationBlurMode.WALLPAPER_A ? NotificationGradientStrokeLineAdapter.KeyguardSecondStackAStrokeLineGroup.INSTANCE : NotificationGradientStrokeLineAdapter.KeyguardSecondStackStrokeLineGroup.INSTANCE : notificationBlurMode == NotificationBlurMode.WALLPAPER_A ? NotificationGradientStrokeLineAdapter.KeyguardFirstStackAStrokeLineGroup.INSTANCE : NotificationGradientStrokeLineAdapter.KeyguardFirstStackStrokeLineGroup.INSTANCE).createStrokeLineParams();
        }
        return null;
    }

    public final InnerShadowParams getKeyguardStackingInnerShadowParams(int i, NotificationBlurMode notificationBlurMode) {
        NotificationEffectRepository.Companion.getClass();
        if (NotificationEffectRepository.isSupportBlurStroke) {
            return NotificationInnerShadowAdapter.INSTANCE.createKeyguardStackingInnerShadowParams(i, notificationBlurMode);
        }
        return null;
    }

    public final void initCache(Context context) {
        float f = context.getResources().getDisplayMetrics().density;
        cachedBaseWidthPx = 328.0f * f;
        cachedBaseHeightPx = 60.0f * f;
    }

    public final void initOlive(Context context) {
        if (NotificationBlurMixColorParams.getNOTIFICATION_OPEN_OLIVE()) {
            NotificationBlurMixColorParams.INSTANCE.initOliveLink(context);
            NotificationGradientStrokeLineAdapter.INSTANCE.initOliveLink(context);
            NotificationInnerShadowAdapter.INSTANCE.initOliveLink(context);
        }
    }

    public final BlurMixConfig keyguardStackingPlatformMixConfig(int i, NotificationBlurMode notificationBlurMode) {
        NotificationBlurMixColorParams.NormalCardMixedColors normalCardMixedColors;
        if (isRegionA(notificationBlurMode)) {
            if (i == 1) {
                NotificationEffectRepository.Companion.getClass();
                normalCardMixedColors = NotificationEffectRepository.isSupportBlurStroke ? NotificationBlurMixColorParams$KeyguardStackingMixedColorsA$First.INSTANCE : NotificationBlurMixColorParams$KeyguardStackingMixedColorsB$FirstNoStroke.INSTANCE;
            } else {
                NotificationEffectRepository.Companion.getClass();
                normalCardMixedColors = NotificationEffectRepository.isSupportBlurStroke ? NotificationBlurMixColorParams$KeyguardStackingMixedColorsA$Second.INSTANCE : NotificationBlurMixColorParams$KeyguardStackingMixedColorsB$SecondNoStroke.INSTANCE;
            }
        } else if (i == 1) {
            NotificationEffectRepository.Companion.getClass();
            normalCardMixedColors = NotificationEffectRepository.isSupportBlurStroke ? NotificationBlurMixColorParams$KeyguardStackingMixedColorsB$First.INSTANCE : NotificationBlurMixColorParams$KeyguardStackingMixedColorsB$FirstNoStroke.INSTANCE;
        } else {
            NotificationEffectRepository.Companion.getClass();
            normalCardMixedColors = NotificationEffectRepository.isSupportBlurStroke ? NotificationBlurMixColorParams$KeyguardStackingMixedColorsB$Second.INSTANCE : NotificationBlurMixColorParams$KeyguardStackingMixedColorsB$SecondNoStroke.INSTANCE;
        }
        return new BlurMixConfig.BlurMixMultiWithShader(new MixColorWithShader(5, normalCardMixedColors.getTopLayerColor(), 3, normalCardMixedColors.getBottomLayerColor()), MixColorWithShader.Companion.getEMPTY());
    }

    public final void mapGradientStrokeLineParamsForSize(GradientStrokeLineParams gradientStrokeLineParams, NotificationBlurMode notificationBlurMode, float f, float f2, float f3, float f4) {
        float fMax = Math.max(1.0f, f3);
        float fMax2 = Math.max(1.0f, f4);
        float fMax3 = Math.max(1.0f, f);
        float fMax4 = Math.max(1.0f, f2);
        NotificationGradientStrokeLineAdapter.NotificationStrokeLineGroup currentNotificationStrokeLineGroup = getCurrentNotificationStrokeLineGroup(notificationBlurMode);
        float fResolveStrokeLineTransverseNearSolid = currentNotificationStrokeLineGroup.resolveStrokeLineTransverseNearSolid();
        float fResolveStrokeLineTransverseNearFade = currentNotificationStrokeLineGroup.resolveStrokeLineTransverseNearFade();
        float fResolveStrokeLineTransverseFarSolid = currentNotificationStrokeLineGroup.resolveStrokeLineTransverseFarSolid();
        float fResolveStrokeLineTransverseFarFade = currentNotificationStrokeLineGroup.resolveStrokeLineTransverseFarFade();
        Pair pairRectLineFadeForSize = rectLineFadeForSize(fResolveStrokeLineTransverseNearSolid, fResolveStrokeLineTransverseNearFade, fMax3, fMax4, fMax, fMax2);
        float fFloatValue = ((Number) pairRectLineFadeForSize.component1()).floatValue();
        float fFloatValue2 = ((Number) pairRectLineFadeForSize.component2()).floatValue();
        Pair pairRectLineFadeForSize2 = rectLineFadeForSize(fResolveStrokeLineTransverseFarSolid, fResolveStrokeLineTransverseFarFade, fMax3, fMax4, fMax, fMax2);
        float fFloatValue3 = ((Number) pairRectLineFadeForSize2.component1()).floatValue();
        float fFloatValue4 = ((Number) pairRectLineFadeForSize2.component2()).floatValue();
        gradientStrokeLineParams.setStrokeLineTransverseNearSolid(fFloatValue);
        gradientStrokeLineParams.setStrokeLineTransverseNearFade(Math.max(fFloatValue2, 0.001f));
        gradientStrokeLineParams.setStrokeLineTransverseFarSolid(fFloatValue3);
        gradientStrokeLineParams.setStrokeLineTransverseFarFade(Math.max(fFloatValue4, 0.001f));
    }

    public final void mapInnerShadowParamsForSize(InnerShadowParams innerShadowParams, NotificationBlurMode notificationBlurMode, float f, float f2, float f3, float f4) {
        float fMax = Math.max(1.0f, f3);
        float fMax2 = Math.max(1.0f, f4);
        float fMax3 = Math.max(1.0f, f);
        float fMax4 = Math.max(1.0f, f2);
        NotificationInnerShadowAdapter.NotificationInnerShadowGroup currentNotificationInnerShadowGroup = getCurrentNotificationInnerShadowGroup(notificationBlurMode);
        float fResolveOffsetShadowScaleX = currentNotificationInnerShadowGroup.resolveOffsetShadowScaleX();
        float fResolveOffsetShadowScaleY = currentNotificationInnerShadowGroup.resolveOffsetShadowScaleY();
        innerShadowParams.setOffsetShadowScaleX((((fResolveOffsetShadowScaleX - 1.0f) * fMax3) / fMax) + 1.0f);
        innerShadowParams.setOffsetShadowScaleY((((fResolveOffsetShadowScaleY - 1.0f) * fMax4) / fMax2) + 1.0f);
    }

    public final BlurMixConfig.BlurMixMultiWithShader normalCardPlatformMixConfig(NotificationBlurMode notificationBlurMode, boolean z, String str) {
        NotificationBlurMixColorParams.NormalCardMixedColors normalCardMixedColors;
        boolean z2 = !notificationBlurMode.getLight();
        boolean shade = notificationBlurMode.getShade();
        if (isRegionA(notificationBlurMode)) {
            NotificationEffectRepository.Companion.getClass();
            normalCardMixedColors = NotificationEffectRepository.isSupportBlurStroke ? NotificationBlurMixColorParams.NormalCardMixedColorsA.INSTANCE : NotificationBlurMixColorParams.NormalCardMixedColorsBNoStroke.INSTANCE;
        } else if (NotificationBlurMode.WALLPAPER_B == notificationBlurMode) {
            NotificationEffectRepository.Companion.getClass();
            normalCardMixedColors = NotificationEffectRepository.isSupportBlurStroke ? NotificationBlurMixColorParams.NormalCardMixedColorsB.INSTANCE : NotificationBlurMixColorParams.NormalCardMixedColorsBNoStroke.INSTANCE;
        } else if (notificationBlurMode.getLight()) {
            NotificationEffectRepository.Companion.getClass();
            normalCardMixedColors = NotificationEffectRepository.isSupportBlurStroke ? NotificationBlurMixColorParams.NormalCardMixedColorsLight.INSTANCE : NotificationBlurMixColorParams.NormalCardMixedColorsLightNoStroke.INSTANCE;
        } else {
            NotificationEffectRepository.Companion.getClass();
            normalCardMixedColors = NotificationEffectRepository.isSupportBlurStroke ? NotificationBlurMixColorParams.NormalCardMixedColorsDark.INSTANCE : NotificationBlurMixColorParams.NormalCardMixedColorsDarkNoStroke.INSTANCE;
        }
        BlurMixConfig.BlurMixMultiWithShader blurMixMultiWithShaderPanelElementPlatformMixWithShaderConfig = NotifiAndQsPlatformBlurExKt.panelElementPlatformMixWithShaderConfig(new MixColorWithShader(5, normalCardMixedColors.getTopLayerColor(), 3, normalCardMixedColors.getBottomLayerColor()), z2, shade);
        INSTANCE.updateMirrorScale(ViewBlurManager.CardType.NOTIFICATION, notificationBlurMode, blurMixMultiWithShaderPanelElementPlatformMixWithShaderConfig, z);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "NotificationPlatFormBlu-->".concat("[updateCardMixConfig] normalCardPlatformMixConfig blurMode=" + notificationBlurMode + ", reason=" + str + " " + blurMixMultiWithShaderPanelElementPlatformMixWithShaderConfig));
        }
        return blurMixMultiWithShaderPanelElementPlatformMixWithShaderConfig;
    }

    public final float notificationBaseHeightPx(Context context) {
        if (cachedBaseHeightPx == 0.0f) {
            initCache(context);
        }
        return cachedBaseHeightPx;
    }

    public final float notificationBaseWidthPx(Context context) {
        if (cachedBaseWidthPx == 0.0f) {
            initCache(context);
        }
        return cachedBaseWidthPx;
    }

    public final void registerOliveListen(Object obj, Function0 function0) {
        if (NotificationBlurMixColorParams.getNOTIFICATION_OPEN_OLIVE()) {
            NotificationBlurMixColorParams.INSTANCE.registerChangeListener(obj, function0);
            NotificationGradientStrokeLineAdapter.INSTANCE.registerChangeListener(obj, function0);
            NotificationInnerShadowAdapter.INSTANCE.registerChangeListener(obj, function0);
        }
    }

    public final void updateGradientStrokeLineParamsForNotificationSize(Context context, GradientStrokeLineParams gradientStrokeLineParams, float f, float f2, NotificationBlurMode notificationBlurMode) {
        if (gradientStrokeLineParams == null) {
            return;
        }
        NotificationEffectRepository.Companion.getClass();
        if (NotificationEffectRepository.isSupportBlurStroke) {
            mapGradientStrokeLineParamsForSize(gradientStrokeLineParams, notificationBlurMode, notificationBaseWidthPx(context), notificationBaseHeightPx(context), f, f2);
        }
    }

    public final void updateInnerShadowParamsForNotificationSize(Context context, InnerShadowParams innerShadowParams, float f, float f2, NotificationBlurMode notificationBlurMode) {
        if (innerShadowParams == null) {
            return;
        }
        NotificationEffectRepository.Companion.getClass();
        if (NotificationEffectRepository.isSupportBlurStroke) {
            mapInnerShadowParamsForSize(innerShadowParams, notificationBlurMode, notificationBaseWidthPx(context), notificationBaseHeightPx(context), f, f2);
        }
    }

    public final void updateMirrorScale(ViewBlurManager.CardType cardType, NotificationBlurMode notificationBlurMode, BlurMixConfig blurMixConfig, boolean z) {
        blurMixConfig.setMirrorScale((z && (((cardType == ViewBlurManager.CardType.MENU || cardType == ViewBlurManager.CardType.NOTIFICATION || cardType == ViewBlurManager.CardType.EXPAND_GROUP_BUTTON || cardType == ViewBlurManager.CardType.CUSTOM) && notificationBlurMode.getShade()) || cardType == ViewBlurManager.CardType.SETTINGS || cardType == ViewBlurManager.CardType.CLEAR_ALL)) ? NotifiAndQsPlatformBlurExKt.panelMirrorScaleEnd() : 1.0f);
    }
}
