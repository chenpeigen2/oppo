package com.oplus.systemui.statusbar.pipeline.battery.data.repository;

import com.oplus.systemui.statusbar.observer.PowerSavingModeObserver;
import com.oplusos.systemui.common.observer.IObserverListener;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BatteryRepositoryImpl$isSavingMode$1$powerSavingModeObserver$1 implements IObserverListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(PowerSavingModeObserver.Companion.getInstance().batterySavingMode));
    }
}
