package com.android.systemui.media.controls.ui.controller;

import android.content.res.Resources;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.util.Utils;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaCarouselController$setUpListenersAndCallbacks$2 implements MediaDataManager.Listener {
    public /* synthetic */ MediaCarouselController this$0;

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) throws Resources.NotFoundException {
        MediaCarouselController mediaCarouselController = this.this$0;
        mediaCarouselController.debugLogger.logMediaLoaded(str, mediaData.getActive());
        MediaCarouselController$setUpListenersAndCallbacks$2$onMediaDataLoaded$onUiExecutionEnd$1 mediaCarouselController$setUpListenersAndCallbacks$2$onMediaDataLoaded$onUiExecutionEnd$1 = new MediaCarouselController$setUpListenersAndCallbacks$2$onMediaDataLoaded$onUiExecutionEnd$1();
        mediaCarouselController$setUpListenersAndCallbacks$2$onMediaDataLoaded$onUiExecutionEnd$1.$immediately = z;
        mediaCarouselController$setUpListenersAndCallbacks$2$onMediaDataLoaded$onUiExecutionEnd$1.this$0 = mediaCarouselController;
        VarHandle.storeStoreFence();
        mediaCarouselController.addOrUpdatePlayer(str, str2, mediaData, mediaCarouselController$setUpListenersAndCallbacks$2$onMediaDataLoaded$onUiExecutionEnd$1);
        if (!(mediaData.isPlaying() != null ? !r5.booleanValue() : mediaData.isClearable) || mediaData.getActive() || Utils.useMediaResumption(mediaCarouselController.context)) {
            mediaCarouselController.keysNeedRemoval.remove(str);
        } else if (mediaCarouselController.isReorderingAllowed$1()) {
            OplusNotificationLogger.logMediaPanelNotShow("MediaCarouselController", "Media is not Active");
            MediaPlayerData.INSTANCE.getClass();
            onMediaDataRemoved(str, MediaPlayerData.isSwipedAway);
        } else {
            MediaPlayerData.INSTANCE.getClass();
            mediaCarouselController.isUserInitiatedRemovalQueued = MediaPlayerData.isSwipedAway;
            mediaCarouselController.keysNeedRemoval.add(str);
        }
        MediaPlayerData.INSTANCE.setSwipedAway$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(false);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public final void onMediaDataRemoved(String str, boolean z) throws Resources.NotFoundException {
        MediaCarouselController mediaCarouselController = this.this$0;
        mediaCarouselController.debugLogger.logMediaRemoved(str, z);
        MediaCarouselController.removePlayer$default(mediaCarouselController, str, z, 2);
    }
}
