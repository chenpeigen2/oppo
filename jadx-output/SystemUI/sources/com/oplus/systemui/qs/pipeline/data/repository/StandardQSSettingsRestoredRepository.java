package com.oplus.systemui.qs.pipeline.data.repository;

import com.android.systemui.qs.pipeline.data.repository.QSSettingsRestoredRepository;
import com.android.systemui.qs.pipeline.shared.QSPipelineLoggerEx;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.qs.pipeline.data.event.QSBackupRestoreProxy;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StandardQSSettingsRestoredRepository implements QSSettingsRestoredRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "StandardQSSettingsRestoredRepository";
    private final Flow restoreData;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public StandardQSSettingsRestoredRepository(CoroutineScope coroutineScope, CoroutineContext coroutineContext, QSBackupRestoreProxy qSBackupRestoreProxy, QSPipelineLoggerEx qSPipelineLoggerEx) {
        this.restoreData = FlowKt.onEach(FlowKt.shareIn(FlowKt.buffer$default(10, 2, FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new StandardQSSettingsRestoredRepository$restoreData$1(qSBackupRestoreProxy, null)), coroutineContext)), coroutineScope, SharingStarted.Companion.getEagerly(), 0), new StandardQSSettingsRestoredRepository$restoreData$2(2, qSPipelineLoggerEx, QSPipelineLoggerEx.class, "logSettingsRestored", "logSettingsRestored(Lcom/android/systemui/qs/pipeline/data/model/RestoreData;)V", 4));
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.QSSettingsRestoredRepository
    public Flow getRestoreData() {
        return this.restoreData;
    }
}
