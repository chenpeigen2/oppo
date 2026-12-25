package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.HotspotController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HotspotStatusInteractor$isEnabled$1$callback$1 implements HotspotController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.statusbar.policy.HotspotController.Callback
    public final void onHotspotChanged(int i, boolean z) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(z));
    }
}
