package com.oplus.systemui.keyguard.wallpaper.pictorial.haokan;

import android.content.Context;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HKPictorialMediatorHelper extends RmPictorialMediatorHelper {
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public /* bridge */ /* synthetic */ void adjustForVerticalApp(Context context, PictorialMediatorHelper.SwitchStateParams switchStateParams) {
        super.adjustForVerticalApp(context, switchStateParams);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public /* bridge */ /* synthetic */ boolean calculateAutoPlayState(PictorialMediatorHelper.SwitchStateParams switchStateParams) {
        return super.calculateAutoPlayState(switchStateParams);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public final void initStatusWhenShowLocked(Context context, PictorialMediatorHelper.SwitchStateParams switchStateParams) {
        if (context == null || switchStateParams == null) {
            return;
        }
        RmPictorialMediatorHelper.enableLeftSwipeSwitch(context);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public /* bridge */ /* synthetic */ boolean isAutoPlaySwitchOn(PictorialMediatorHelper.SwitchStateParams switchStateParams) {
        return super.isAutoPlaySwitchOn(switchStateParams);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public /* bridge */ /* synthetic */ boolean isMainSwitchOn(PictorialMediatorHelper.SwitchStateParams switchStateParams) {
        return super.isMainSwitchOn(switchStateParams);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public /* bridge */ /* synthetic */ void onChangeAutoSwitchState(Context context, PictorialMediatorHelper.SwitchStateParams switchStateParams) {
        super.onChangeAutoSwitchState(context, switchStateParams);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public /* bridge */ /* synthetic */ void onChangeEnableSwitchState(Context context, PictorialMediatorHelper.SwitchStateParams switchStateParams) {
        super.onChangeEnableSwitchState(context, switchStateParams);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.RmPictorialMediatorHelper, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper
    public /* bridge */ /* synthetic */ boolean onPictorialServicesDisconnect(Context context) {
        return super.onPictorialServicesDisconnect(context);
    }
}
