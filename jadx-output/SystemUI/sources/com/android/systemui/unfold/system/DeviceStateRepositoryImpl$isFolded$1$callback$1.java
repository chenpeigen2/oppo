package com.android.systemui.unfold.system;

import com.android.systemui.unfold.updates.FoldProvider;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DeviceStateRepositoryImpl$isFolded$1$callback$1 implements FoldProvider.FoldCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.systemui.unfold.updates.FoldProvider.FoldCallback
    public final void onFoldUpdated(boolean z) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(z));
    }
}
