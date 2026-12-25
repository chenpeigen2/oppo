package com.android.systemui.mediarouter.data.repository;

import com.android.systemui.statusbar.policy.CastController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaRouterRepositoryImpl$castDevices$1$callback$1 implements CastController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ MediaRouterRepositoryImpl this$0;

    @Override // com.android.systemui.statusbar.policy.CastController.Callback
    public final void onCastDevicesChanged() {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(this.this$0.castController.getCastDevices());
    }
}
