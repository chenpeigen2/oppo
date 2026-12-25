package com.android.systemui.unfold.data.repository;

import com.android.systemui.unfold.data.repository.FoldStateRepository;
import com.android.systemui.unfold.updates.FoldStateProvider;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FoldStateRepositoryImpl$foldUpdate$1$callback$1 implements FoldStateProvider.FoldUpdatesListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.systemui.unfold.updates.FoldStateProvider.FoldUpdatesListener
    public final void onFoldUpdate(int i) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(FoldStateRepository.FoldUpdate.Companion.fromFoldUpdateId(i));
    }
}
