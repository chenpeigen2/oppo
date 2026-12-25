package com.oplus.systemui.toast;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.toast.olivelink.OplusToastBlurParams;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.BlurMixConfig;
import com.oplusos.systemui.common.blurability.MixColor;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusToastBlurHelper {
    private final Lazy notificationEffectRepository;

    public OplusToastBlurHelper(Lazy lazy) {
        this.notificationEffectRepository = lazy;
    }

    public final Drawable applyBackground(View view, Drawable drawable, int i) {
        BlurConfig blurConfig = new BlurConfig(0, 0, null, null, null, null, false, null, null, 0, null, 33554431);
        OplusToastBlurParams oplusToastBlurParams = OplusToastBlurParams.INSTANCE;
        blurConfig.setBlurRadius(oplusToastBlurParams.getBLUR_TOAST_RADIUS().get().intValue());
        blurConfig.setRadiusWeight(Float.valueOf(0.0f));
        blurConfig.setEnableMotionAmountWithAlphaToUser(true);
        blurConfig.setCornerRadius(i == 2 ? view.getResources().getDimensionPixelSize(R.dimen.oplus_toast_double_line_radius) : view.getResources().getDimensionPixelSize(R.dimen.oplus_toast_mutl_line_radius));
        blurConfig.setMotionBlurMixConfig(OplusDarkModeUtil.isNightMode(view.getContext()) ? new BlurMixConfig.BlurMixSingle(new MixColor(oplusToastBlurParams.getBLUR_TOAST_MIX_COLOR_MODE().get().intValue(), oplusToastBlurParams.getBLUR_TOAST_MIX_COLOR_OVERLAY_NIGHT_COLOR().get().toArgb(), oplusToastBlurParams.getBLUR_TOAST_MIX_COLOR_LUMINOSITY_NIGHT_COLOR().get().toArgb())) : new BlurMixConfig.BlurMixSingle(new MixColor(oplusToastBlurParams.getBLUR_TOAST_MIX_COLOR_MODE().get().intValue(), oplusToastBlurParams.getBLUR_TOAST_MIX_COLOR_OVERLAY_LIGHT_COLOR().get().toArgb(), oplusToastBlurParams.getBLUR_TOAST_MIX_COLOR_LUMINOSITY_LIGHT_COLOR().get().toArgb())));
        ViewBlurProxy viewBlurProxy = new ViewBlurProxy(view, blurConfig, null, 28);
        viewBlurProxy.setBlurType(ViewBlurProxy.BlurType.BlurTypeMotion.INSTANCE);
        viewBlurProxy.setBlurAmount(1.0f);
        OplusToastBlurHelper$scheduleBlurVisibilityRefresh$1 oplusToastBlurHelper$scheduleBlurVisibilityRefresh$1 = new OplusToastBlurHelper$scheduleBlurVisibilityRefresh$1();
        oplusToastBlurHelper$scheduleBlurVisibilityRefresh$1.this$0 = this;
        oplusToastBlurHelper$scheduleBlurVisibilityRefresh$1.$view = view;
        VarHandle.storeStoreFence();
        view.post(oplusToastBlurHelper$scheduleBlurVisibilityRefresh$1);
        return new AutoBlurDrawable(viewBlurProxy, drawable);
    }

    public final boolean isMotionBlurEnabled(Context context) {
        return ScrimUtil.isMiddleOrHighAnimLevel(context, false) && !SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState && ((Boolean) ((NotificationEffectRepository) this.notificationEffectRepository.get()).isStrokeLineEnable().getValue()).booleanValue();
    }
}
