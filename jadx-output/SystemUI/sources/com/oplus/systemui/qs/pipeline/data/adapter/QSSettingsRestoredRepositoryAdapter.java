package com.oplus.systemui.qs.pipeline.data.adapter;

import com.android.systemui.qs.pipeline.data.repository.QSSettingsRestoredBroadcastRepository;
import com.android.systemui.qs.pipeline.data.repository.QSSettingsRestoredRepository;
import com.oplus.systemui.qs.pipeline.data.repository.StandardQSSettingsRestoredRepository;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QSSettingsRestoredRepositoryAdapter implements QSSettingsRestoredRepository {
    private final Flow restoreData;

    public QSSettingsRestoredRepositoryAdapter(CoroutineScope coroutineScope, CoroutineContext coroutineContext, QSSettingsRestoredBroadcastRepository qSSettingsRestoredBroadcastRepository, StandardQSSettingsRestoredRepository standardQSSettingsRestoredRepository) {
        this.restoreData = FlowKt.shareIn(FlowKt.buffer$default(10, 2, FlowKt.flowOn(FlowKt.merge(qSSettingsRestoredBroadcastRepository.getRestoreData(), standardQSSettingsRestoredRepository.getRestoreData()), coroutineContext)), coroutineScope, SharingStarted.Companion.getEagerly(), 0);
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.QSSettingsRestoredRepository
    public Flow getRestoreData() {
        return this.restoreData;
    }
}
