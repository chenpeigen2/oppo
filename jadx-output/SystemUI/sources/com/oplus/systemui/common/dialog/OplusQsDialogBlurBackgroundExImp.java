package com.oplus.systemui.common.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.common.dialog.OplusQsDialogBlurBackgroundEx;
import com.oplus.posteffect.params.GradientStrokeLineParams;
import com.oplus.systemui.qs.base.widget.LightStyleStrokeDrawable;
import com.oplus.systemui.qs.base.widget.strokeshader.StrokeShaderProxy;
import com.oplus.systemui.qs.detail.utils.QsDetailBackgroundUtils;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.blurability.motion.BlurUtils;
import com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager;
import com.oplusos.systemui.common.util.GradientStrokeLineAdapter;
import com.oplusos.systemui.common.util.OplusQsSmoothRoundUtil;
import com.oplusos.systemui.common.util.OplusRoundParams;
import com.oplusos.systemui.common.util.QSBlurConfigProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDialogBlurBackgroundExImp extends OplusQsDialogBlurBackgroundEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsDialogBlurBackgroundExImp";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static ViewBlurProxy buildBlurProxy(View view, BlurConfig blurConfig) {
        ViewBlurProxy.BlurType blurType;
        ViewBlurProxy viewBlurProxy = new ViewBlurProxy(view, blurConfig, null, 28);
        BlurUtils.Companion.getClass();
        if (BlurUtils.Companion.supportsBlursOnWindows()) {
            blurType = ViewBlurProxy.BlurType.BlurTypeMotion.INSTANCE;
        } else {
            viewBlurProxy.setStaticBlurManager(new StaticBlurManager(view.getContext().getApplicationContext(), new StaticBlurManager.StaticBlurParams(0.05f, 540)));
            blurType = ViewBlurProxy.BlurType.BlurTypeStatic.INSTANCE;
        }
        viewBlurProxy.setBlurType(blurType);
        return viewBlurProxy;
    }

    public static void updateCorner(BlurConfig blurConfig, Context context, Float f) {
        float fFloatValue = f != null ? f.floatValue() : context.getResources().getDimensionPixelSize(R.dimen.qs_detail_bg_corner_radius);
        OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(context, fFloatValue);
        if (roundParams == null) {
            blurConfig.setCornerRadius(fFloatValue);
        } else {
            blurConfig.setCornerRadius(roundParams.getRadius());
            blurConfig.setRadiusWeight(Float.valueOf(roundParams.getWeight()));
        }
    }

    @Override // com.android.systemui.common.dialog.OplusQsDialogBlurBackgroundEx
    public boolean isSupportBlurMix(Context context) {
        return QsDetailBackgroundUtils.isSupportBlurMix(context);
    }

    @Override // com.android.systemui.common.dialog.OplusQsDialogBlurBackgroundEx
    public Drawable provideBlurBackground(View view, Drawable drawable, Integer num, Float f) {
        GradientStrokeLineParams strokeLineParams;
        Context context = view.getContext();
        context.getClass();
        if (!isSupportBlurMix(context)) {
            return drawable;
        }
        boolean zIsNightModeActive = context.getResources().getConfiguration().isNightModeActive();
        BlurConfig blurConfig = new BlurConfig(0, 0, null, null, null, null, false, null, null, 0, null, 33554431);
        blurConfig.setBlurRadius(num != null ? num.intValue() : 450);
        updateCorner(blurConfig, context, f);
        blurConfig.setEnableMotionSmoothCorner(true);
        blurConfig.setMotionBlurMixConfig(QSBlurConfigProvider.getDialogMotionBlurConfig(zIsNightModeActive));
        LightStyleStrokeDrawable lightStyleStrokeDrawable = new LightStyleStrokeDrawable(buildBlurProxy(view, blurConfig), drawable, GradientStrokeLineAdapter.getMediaOutPutStrokeParamsTemplate(zIsNightModeActive, true));
        StrokeShaderProxy strokeShaderProxy = lightStyleStrokeDrawable.getStrokeShaderProxy();
        if (strokeShaderProxy != null && (strokeLineParams = strokeShaderProxy.getStrokeLineParams()) != null) {
            strokeLineParams.setStrokeLineAlphaFar(0.2f);
            strokeLineParams.setStrokeLineAlphaNear(0.2f);
        }
        return lightStyleStrokeDrawable;
    }

    @Override // com.android.systemui.common.dialog.OplusQsDialogBlurBackgroundEx
    public Drawable providePrivacyBackground(View view, Drawable drawable) {
        Context context = view.getContext();
        context.getClass();
        if (!isSupportBlurMix(context)) {
            return drawable;
        }
        boolean zIsNightModeActive = context.getResources().getConfiguration().isNightModeActive();
        BlurConfig blurConfig = new BlurConfig(0, 0, null, null, null, null, false, null, null, 0, null, 33554431);
        blurConfig.setBlurRadius(450);
        updateCorner(blurConfig, context, null);
        blurConfig.setEnableMotionSmoothCorner(true);
        blurConfig.setMotionBlurMixConfig(QSBlurConfigProvider.getPrivacyMotionBlurConfig(zIsNightModeActive));
        return new AutoBlurDrawable(buildBlurProxy(view, blurConfig), drawable);
    }
}
