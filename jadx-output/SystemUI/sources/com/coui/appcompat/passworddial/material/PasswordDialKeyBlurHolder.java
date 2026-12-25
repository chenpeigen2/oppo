package com.coui.appcompat.passworddial.material;

import android.content.Context;
import android.graphics.Color;
import android.view.SurfaceControl;
import android.view.View;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.passworddial.gesture.PasswordDialGestureLog;
import com.coui.appcompat.passworddial.olivelink.PasswordDialEffectSwitchParamsHolder;
import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyBlurParams;
import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyBlurParamsHolder;
import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyInnerShadowParams;
import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyInnerShadowParamsHolder;
import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyOpticsParams;
import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyOpticsParamsHolder;
import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyStrokeParams;
import com.coui.appcompat.passworddial.olivelink.PasswordDialKeyStrokeParamsHolder;
import com.oplus.posteffect.BlurDrawable;
import com.oplus.posteffect.BlurParam;
import com.oplus.posteffect.agsl.ShaderBlendParam;
import com.oplus.posteffect.params.CornerParams;
import com.oplus.posteffect.params.CornerType;
import com.oplus.posteffect.params.GradientStrokeLineParams;
import com.oplus.posteffect.params.InnerShadowParams;
import com.oplus.posteffect.params.OpticsParams;
import com.oplus.wrapper.view.ViewRootImpl;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialKeyBlurHolder {
    public static final Companion Companion = new Companion();
    private BlurDrawable blurDrawable;
    private final View host;
    public float materialAlpha = 1.0f;
    public float opticsAlpha;
    private Integer shaderBlendColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PasswordDialKeyBlurHolder(View view) {
        this.host = view;
    }

    public final void applyAllParams(BlurDrawable blurDrawable, boolean z) {
        Context context = this.host.getContext();
        PasswordDialKeyBlurParams passwordDialKeyBlurParams = PasswordDialKeyBlurParamsHolder.INSTANCE.get();
        BlurParam blurParam = new BlurParam(0, 63);
        blurParam.setBlurRadius(MathKt.roundToInt(dpToPx(passwordDialKeyBlurParams.getBlurRadiusDp())));
        blurParam.setBlurType(2);
        blurDrawable.setBlurParams(blurParam);
        blurDrawable.setShaderBlendParams(createMultiBlendParams(passwordDialKeyBlurParams));
        blurDrawable.setCornerParams(new CornerParams(CornerType.G2, this.host.getWidth() / 2.0f, passwordDialKeyBlurParams.getCornerWeight()));
        context.getClass();
        boolean zIsEnabled = this.host.isEnabled();
        Float fValueOf = Float.valueOf(0.0f);
        PasswordDialKeyStrokeParams passwordDialKeyStrokeParams = PasswordDialKeyStrokeParamsHolder.INSTANCE.get();
        COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context);
        Pair pair = !z ? TuplesKt.to(fValueOf, fValueOf) : !zIsEnabled ? TuplesKt.to(Float.valueOf(0.12f), Float.valueOf(0.12f)) : TuplesKt.to(Float.valueOf(passwordDialKeyStrokeParams.getAlphaNearEnabled()), Float.valueOf(passwordDialKeyStrokeParams.getAlphaFarEnabled()));
        blurDrawable.setGradientStrokeLineParams(new GradientStrokeLineParams(Color.valueOf(passwordDialKeyStrokeParams.getStrokeColor().toArgb()), passwordDialKeyStrokeParams.getVerticalNearSolid(), passwordDialKeyStrokeParams.getVerticalNearFade(), passwordDialKeyStrokeParams.getVerticalFarSolid(), passwordDialKeyStrokeParams.getVerticalFarFade(), ((Number) pair.component1()).floatValue(), ((Number) pair.component2()).floatValue(), passwordDialKeyStrokeParams.getTransverseNearSolid(), passwordDialKeyStrokeParams.getTransverseNearFade(), passwordDialKeyStrokeParams.getTransverseFarSolid(), passwordDialKeyStrokeParams.getTransverseFarFade(), passwordDialKeyStrokeParams.getRatio(), passwordDialKeyStrokeParams.getPow(), passwordDialKeyStrokeParams.getMix()));
        PasswordDialKeyInnerShadowParams passwordDialKeyInnerShadowParams = PasswordDialKeyInnerShadowParamsHolder.INSTANCE.get();
        blurDrawable.setInnerShadowParams(new InnerShadowParams(Color.valueOf(passwordDialKeyInnerShadowParams.getShadowColor().toArgb()), passwordDialKeyInnerShadowParams.getOffsetShadowMaxAlpha(), passwordDialKeyInnerShadowParams.getOffsetShadowMinAlpha(), passwordDialKeyInnerShadowParams.getNoOffsetShadowAlpha(), dpToPx(passwordDialKeyInnerShadowParams.getOffsetShadowRangeDp()), dpToPx(passwordDialKeyInnerShadowParams.getOffsetShadowXDp()), dpToPx(passwordDialKeyInnerShadowParams.getOffsetShadowYDp()), passwordDialKeyInnerShadowParams.getOffsetShadowScaleX(), passwordDialKeyInnerShadowParams.getOffsetShadowScaleY(), passwordDialKeyInnerShadowParams.getOffsetShadowPow(), passwordDialKeyInnerShadowParams.getOffsetShadowMix(), dpToPx(passwordDialKeyInnerShadowParams.getNoOffsetShadowRangeDp()), passwordDialKeyInnerShadowParams.getNoOffsetShadowPow(), passwordDialKeyInnerShadowParams.getNoOffsetShadowMix()));
        blurDrawable.setOpticsParams(createOpticsParams(this.opticsAlpha));
        blurDrawable.setAlpha(RangesKt___RangesKt.coerceIn((int) ((this.materialAlpha * 255.0f) + 0.5f), 0, 255));
    }

    public final ArrayList createMultiBlendParams(PasswordDialKeyBlurParams passwordDialKeyBlurParams) {
        Integer num = this.shaderBlendColor;
        return num != null ? CollectionsKt__CollectionsKt.arrayListOf(new ShaderBlendParam(1, num.intValue())) : CollectionsKt__CollectionsKt.arrayListOf(new ShaderBlendParam(2, passwordDialKeyBlurParams.getBlendLayer1Color().toArgb()), new ShaderBlendParam(5, passwordDialKeyBlurParams.getBlendLayer2Color().toArgb()));
    }

    public final OpticsParams createOpticsParams(float f) {
        PasswordDialKeyOpticsParams passwordDialKeyOpticsParams = PasswordDialKeyOpticsParamsHolder.INSTANCE.get();
        if (!PasswordDialEffectSwitchParamsHolder.INSTANCE.get().getOpticsEnabled()) {
            f = 0.0f;
        }
        return new OpticsParams(Color.valueOf(passwordDialKeyOpticsParams.getOpticsColor().toArgb()), passwordDialKeyOpticsParams.getOpticsAlphaTarget() * f, dpToPx(passwordDialKeyOpticsParams.getOpticsOffsetXDp()), dpToPx(passwordDialKeyOpticsParams.getOpticsOffsetYDp()), passwordDialKeyOpticsParams.getOpticsScaleX(), passwordDialKeyOpticsParams.getOpticsScaleY(), dpToPx(passwordDialKeyOpticsParams.getOpticsWidthDp()));
    }

    public final float dpToPx(float f) {
        return f * this.host.getResources().getDisplayMetrics().density;
    }

    public final boolean ensureBlurDrawable(boolean z) {
        if (this.host.getWidth() > 0 && this.host.getHeight() > 0) {
            BlurDrawable blurDrawable = this.blurDrawable;
            if (blurDrawable != null) {
                applyAllParams(blurDrawable, z);
                if (this.host.getBackground() != blurDrawable) {
                    this.host.setBackgroundResource(0);
                    this.host.setBackground(blurDrawable);
                }
                this.host.invalidate();
                return true;
            }
            SurfaceControl surfaceControlResolveSurfaceControl = resolveSurfaceControl();
            if (surfaceControlResolveSurfaceControl != null) {
                try {
                    BlurDrawable blurDrawable2 = new BlurDrawable(this.host.getContext(), surfaceControlResolveSurfaceControl);
                    applyAllParams(blurDrawable2, z);
                    this.host.setBackgroundResource(0);
                    this.host.setBackground(blurDrawable2);
                    this.blurDrawable = blurDrawable2;
                    this.host.invalidate();
                    return true;
                } catch (Throwable th) {
                    PasswordDialGestureLog.INSTANCE.wBlurBind("ensureBlurDrawable failed host=" + this.host.getClass().getSimpleName() + " size=" + this.host.getWidth() + 'x' + this.host.getHeight(), th);
                    release();
                }
            }
        }
        return false;
    }

    public final float getMaterialAlpha() {
        return this.materialAlpha;
    }

    public final boolean isReady() {
        return this.blurDrawable != null;
    }

    public final void release() {
        this.materialAlpha = 1.0f;
        this.opticsAlpha = 0.0f;
        BlurDrawable blurDrawable = this.blurDrawable;
        if (blurDrawable != null && this.host.getBackground() == blurDrawable) {
            this.host.setBackground(null);
        }
        this.blurDrawable = null;
    }

    public final SurfaceControl resolveSurfaceControl() {
        ViewRootImpl viewRootImpl;
        try {
            View rootView = this.host.getRootView();
            if (rootView == null || !rootView.isAttachedToWindow() || (viewRootImpl = new com.oplus.wrapper.view.View(rootView).getViewRootImpl()) == null) {
                return null;
            }
            return viewRootImpl.getSurfaceControl();
        } catch (Throwable th) {
            PasswordDialGestureLog.INSTANCE.wBlurBind("resolveSurfaceControl failed: " + th.getMessage(), th);
            return null;
        }
    }

    public final void setMaterialAlpha(float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        this.materialAlpha = fCoerceIn;
        BlurDrawable blurDrawable = this.blurDrawable;
        if (blurDrawable != null) {
            blurDrawable.setAlpha(RangesKt___RangesKt.coerceIn((int) ((fCoerceIn * 255.0f) + 0.5f), 0, 255));
        }
        this.host.invalidate();
    }

    public final void setOpticsAlpha(float f) {
        float fCoerceIn = PasswordDialEffectSwitchParamsHolder.INSTANCE.get().getOpticsEnabled() ? RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f) : 0.0f;
        this.opticsAlpha = fCoerceIn;
        BlurDrawable blurDrawable = this.blurDrawable;
        if (blurDrawable == null) {
            return;
        }
        blurDrawable.setOpticsParams(createOpticsParams(fCoerceIn));
        this.host.invalidate();
    }

    public final void setShaderBlendColor(int i) {
        Integer num = this.shaderBlendColor;
        if (num != null && num.intValue() == i) {
            return;
        }
        this.shaderBlendColor = Integer.valueOf(i);
        BlurDrawable blurDrawable = this.blurDrawable;
        if (blurDrawable == null) {
            return;
        }
        blurDrawable.setShaderBlendParams(createMultiBlendParams(PasswordDialKeyBlurParamsHolder.INSTANCE.get()));
        this.host.invalidate();
    }

    public final void updateMaterialState(boolean z) {
        BlurDrawable blurDrawable = this.blurDrawable;
        if (blurDrawable == null) {
            return;
        }
        applyAllParams(blurDrawable, z);
        this.host.invalidate();
    }
}
