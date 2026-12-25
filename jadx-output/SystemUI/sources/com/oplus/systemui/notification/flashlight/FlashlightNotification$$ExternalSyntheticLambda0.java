package com.oplus.systemui.notification.flashlight;

import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FlashlightNotification$$ExternalSyntheticLambda0 implements IObserverListener {
    public /* synthetic */ FlashlightNotification f$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        FlashlightNotification flashlightNotification = this.f$0;
        ((FlashlightControllerImpl) flashlightNotification.mFlashlightControl).updateSuperPowerSaveMode(SuperPowerSaveSettingsObserver.getInstance().isSuperPowerSaveState);
    }
}
