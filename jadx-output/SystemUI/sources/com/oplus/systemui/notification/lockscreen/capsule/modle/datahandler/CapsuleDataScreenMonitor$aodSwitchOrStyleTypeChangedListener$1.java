package com.oplus.systemui.notification.lockscreen.capsule.modle.datahandler;

import com.oplus.systemui.aod.proxy.AodSettingsValueProxy;
import com.oplus.systemui.notification.lockscreen.capsule.modle.datahandler.CapsuleDataScreenMonitor;
import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CapsuleDataScreenMonitor$aodSwitchOrStyleTypeChangedListener$1 implements IObserverListener {
    public /* synthetic */ CapsuleDataScreenMonitor this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        CapsuleDataScreenMonitor capsuleDataScreenMonitor = this.this$0;
        CapsuleDataScreenMonitor.access$updateShowState(capsuleDataScreenMonitor, CapsuleDataScreenMonitor.CapsuleShowControlState.copy$default((CapsuleDataScreenMonitor.CapsuleShowControlState) capsuleDataScreenMonitor.getShowStateFlow().getValue(), false, false, AodSettingsValueProxy.getAodSwitchEnable(capsuleDataScreenMonitor.context) == 1, AodSettingsValueProxy.getAodType(capsuleDataScreenMonitor.context), 0, 19));
    }
}
