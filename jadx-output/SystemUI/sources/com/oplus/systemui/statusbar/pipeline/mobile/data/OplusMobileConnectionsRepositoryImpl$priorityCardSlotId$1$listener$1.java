package com.oplus.systemui.statusbar.pipeline.mobile.data;

import com.oplus.systemui.statusbar.observer.PriorityGuaranteedCardObserver;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1$listener$1 implements IObserverListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        int prioritySlotId = PriorityGuaranteedCardObserver.Companion.getInstance().getPrioritySlotId();
        Integer numValueOf = Integer.valueOf(prioritySlotId);
        if (prioritySlotId == -1) {
            numValueOf = null;
        }
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "OplusMobileConnectionsRepository", "priorityCard slot onChange: " + numValueOf, null, 8);
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(numValueOf);
    }
}
