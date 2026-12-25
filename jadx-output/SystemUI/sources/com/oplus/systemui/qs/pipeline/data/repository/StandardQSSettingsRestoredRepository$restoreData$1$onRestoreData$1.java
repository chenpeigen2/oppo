package com.oplus.systemui.qs.pipeline.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.oplus.systemui.qs.pipeline.data.event.QSBackupRestoreProxy;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StandardQSSettingsRestoredRepository$restoreData$1$onRestoreData$1 implements QSBackupRestoreProxy.CallBack {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.oplus.systemui.qs.pipeline.data.event.QSBackupRestoreProxy.CallBack
    public final void onRestoreTileData(RestoreData restoreData) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, restoreData, "StandardQSSettingsRestoredRepository", "updated state");
    }
}
