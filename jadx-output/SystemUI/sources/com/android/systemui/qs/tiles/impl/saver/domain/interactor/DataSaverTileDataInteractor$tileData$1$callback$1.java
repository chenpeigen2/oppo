package com.android.systemui.qs.tiles.impl.saver.domain.interactor;

import com.android.systemui.qs.tiles.impl.saver.domain.model.DataSaverTileModel;
import com.android.systemui.statusbar.policy.DataSaverController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DataSaverTileDataInteractor$tileData$1$callback$1 implements DataSaverController.Listener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.statusbar.policy.DataSaverController.Listener
    public final void onDataSaverChanged(boolean z) {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        DataSaverTileModel dataSaverTileModel = new DataSaverTileModel();
        dataSaverTileModel.isEnabled = z;
        VarHandle.storeStoreFence();
        producerScope.mo11133trySendJP2dKIU(dataSaverTileModel);
    }
}
