package com.android.systemui.media;

import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface OplusMediaControllerEx$IMediaListener extends MediaDataManager.Listener {
    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    /* bridge */ /* synthetic */ default void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    /* bridge */ /* synthetic */ default void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        super.onMediaDataLoaded(str, str2, mediaData, z);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    /* bridge */ /* synthetic */ default void onMediaDataRemoved(String str, boolean z) {
        super.onMediaDataRemoved(str, z);
    }
}
