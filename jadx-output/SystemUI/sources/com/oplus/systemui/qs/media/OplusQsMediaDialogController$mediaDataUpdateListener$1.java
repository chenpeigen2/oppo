package com.oplus.systemui.qs.media;

import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsMediaDialogController$mediaDataUpdateListener$1 implements MediaDataManager.Listener {
    public /* synthetic */ OplusQsMediaDialogController this$0;

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        OplusQsMediaDetailPanelDialog oplusQsMediaDetailPanelDialog = this.this$0.mDialog;
        if (oplusQsMediaDetailPanelDialog != null) {
            oplusQsMediaDetailPanelDialog.onMediaDataLoaded(mediaData);
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public final void onMediaDataRemoved(String str, boolean z) {
        OplusQsMediaDetailPanelDialog oplusQsMediaDetailPanelDialog = this.this$0.mDialog;
        if (oplusQsMediaDetailPanelDialog != null) {
            oplusQsMediaDetailPanelDialog.onMediaDataRemoved(str, z);
        }
        OplusNotificationLogger.logMediaPanel(OplusQsMediaDialogController.TAG, "onMediaDataRemoved, key is : " + str);
    }
}
