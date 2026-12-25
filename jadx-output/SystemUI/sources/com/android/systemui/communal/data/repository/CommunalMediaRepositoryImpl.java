package com.android.systemui.communal.data.repository;

import com.android.systemui.communal.data.model.CommunalMediaModel;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalMediaRepositoryImpl implements CommunalMediaRepository, MediaDataManager.Listener {
    private final MutableStateFlow _mediaModel;
    private final MediaDataManager mediaDataManager;
    private final Flow mediaModel;

    public CommunalMediaRepositoryImpl(MediaDataManager mediaDataManager, TableLogBuffer tableLogBuffer) {
        this.mediaDataManager = mediaDataManager;
        CommunalMediaModel.Companion companion = CommunalMediaModel.Companion;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(companion.getINACTIVE());
        this._mediaModel = MutableStateFlow;
        this.mediaModel = DiffableExtensionsKt.logDiffsForTable(MutableStateFlow, tableLogBuffer, "", companion.getINACTIVE());
    }

    @Override // com.android.systemui.communal.data.repository.CommunalMediaRepository
    public Flow getMediaModel() {
        return this.mediaModel;
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        updateMediaModel(mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataRemoved(String str, boolean z) {
        updateMediaModel(null);
    }

    public final void startListening() {
        this.mediaDataManager.addListener(this);
    }

    public final void stopListening() {
        this.mediaDataManager.removeListener(this);
    }

    public final void updateMediaModel(MediaData mediaData) {
        boolean zHasAnyMedia = this.mediaDataManager.hasAnyMedia();
        MutableStateFlow mutableStateFlow = this._mediaModel;
        if (zHasAnyMedia) {
            mutableStateFlow.setValue(new CommunalMediaModel(mediaData != null ? mediaData.getCreatedTimestampMillis() : 0L, true));
        } else {
            mutableStateFlow.setValue(CommunalMediaModel.Companion.getINACTIVE());
        }
    }
}
