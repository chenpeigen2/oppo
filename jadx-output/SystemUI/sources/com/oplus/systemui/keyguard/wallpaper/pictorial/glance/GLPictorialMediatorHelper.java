package com.oplus.systemui.keyguard.wallpaper.pictorial.glance;

import android.content.Context;
import android.provider.Settings;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GLPictorialMediatorHelper extends RmPictorialMediatorHelper {
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public final void adjustForVerticalApp(Context context, PictorialMediatorHelper.SwitchStateParams switchStateParams) {
        int intForUser;
        if (context == null || switchStateParams == null || switchStateParams.getEnableSwitchKeyState() != -1) {
            return;
        }
        String string = context.getString(R.string.oplus_customize_pictorial_enable_apply);
        try {
            intForUser = Settings.System.getIntForUser(context.getContentResolver(), string, KeyguardUpdateMonitor.getCurrentUser());
        } catch (Settings.SettingNotFoundException unused) {
            KgdLogUtil.w("RmPictorialMediatorHelper", "getPictorialSwitchState switch = " + string + "  SettingNotFoundException return = -1");
            intForUser = -1;
        }
        if (intForUser != -1) {
            if (intForUser == 1) {
                RmPictorialMediatorHelper.enablePictorialEnableSwitch(context);
                return;
            } else {
                RmPictorialMediatorHelper.closePictorialEnableSwitch(context);
                return;
            }
        }
        if (switchStateParams.getMainSwitchOn()) {
            RmPictorialMediatorHelper.enablePictorialEnableSwitch(context);
        } else {
            RmPictorialMediatorHelper.closePictorialEnableSwitch(context);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public final boolean calculateAutoPlayState(PictorialMediatorHelper.SwitchStateParams switchStateParams) {
        return switchStateParams != null && switchStateParams.getAutoPlaySwitchKeyState() == 1 && switchStateParams.getEnableSwitchKeyState() == 1;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public final void initStatusWhenShowLocked(Context context, PictorialMediatorHelper.SwitchStateParams switchStateParams) {
        if (context == null || switchStateParams == null) {
            return;
        }
        if (!switchStateParams.getMainSwitchOn()) {
            RmPictorialMediatorHelper.closePictorialEnableSwitch(context);
            return;
        }
        RmPictorialMediatorHelper.enablePictorialEnableSwitch(context);
        if (isLeftSwipeSwitchOn(switchStateParams)) {
            return;
        }
        RmPictorialMediatorHelper.enableLeftSwipeSwitch(context);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public final boolean isAutoPlaySwitchOn(PictorialMediatorHelper.SwitchStateParams switchStateParams) {
        if (switchStateParams != null && switchStateParams.getEnableSwitchOn()) {
            return switchStateParams.getAutoSwitchOn();
        }
        return false;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public final boolean isMainSwitchOn(PictorialMediatorHelper.SwitchStateParams switchStateParams) {
        return switchStateParams != null && !SuperPowerSaveSettingsObserver.getInstance().isSuperPowerSaveState && switchStateParams.isPictorialEnable && switchStateParams.getEnableSwitchOn();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public /* bridge */ /* synthetic */ void onChangeAutoSwitchState(Context context, PictorialMediatorHelper.SwitchStateParams switchStateParams) {
        super.onChangeAutoSwitchState(context, switchStateParams);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public final void onChangeEnableSwitchState(Context context, PictorialMediatorHelper.SwitchStateParams switchStateParams) {
        if (context == null || switchStateParams == null) {
            return;
        }
        if (!switchStateParams.getEnableSwitchOn()) {
            Settings.System.putIntForUser(context.getContentResolver(), "oplus_customize_pictorial_apply", 0, KeyguardUpdateMonitor.getCurrentUser());
            return;
        }
        Settings.System.putIntForUser(context.getContentResolver(), "oplus_customize_pictorial_apply", 1, KeyguardUpdateMonitor.getCurrentUser());
        if (isLeftSwipeSwitchOn(switchStateParams)) {
            return;
        }
        RmPictorialMediatorHelper.enableLeftSwipeSwitch(context);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public final boolean onPictorialServicesDisconnect(Context context) {
        if (context == null) {
            return false;
        }
        FlavorOneFeatureOption.INSTANCE.getClass();
        return FlavorOneFeatureOption.isFlavorOneDeviceExp();
    }
}
