package com.oplus.systemui.statusbar.notification.power;

import com.oplusos.systemui.common.observer.HighTempSafetyObserver;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusPowerNotificationWarnings$$ExternalSyntheticLambda1 implements IObserverListener {
    public /* synthetic */ OplusPowerNotificationWarnings f$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        OplusPowerNotificationWarnings oplusPowerNotificationWarnings = this.f$0;
        if (HighTempSafetyObserver.getInstance().mHighTempSafetyState) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_COMMON, "Oplus_PowerUI.Notification", "HighTempSafetyState, dismiss low battery warning");
            }
            oplusPowerNotificationWarnings.dismissLowBatteryWarning();
        }
    }
}
