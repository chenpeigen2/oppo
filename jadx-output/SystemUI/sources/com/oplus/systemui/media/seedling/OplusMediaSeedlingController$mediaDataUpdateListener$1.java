package com.oplus.systemui.media.seedling;

import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.systemui.media.seedling.client.AbsMediaClient;
import com.oplusos.systemui.common.utils.OplusMultiAppUtils;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusMediaSeedlingController$mediaDataUpdateListener$1 implements MediaDataManager.Listener {
    public /* synthetic */ OplusMediaSeedlingController this$0;

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        OplusMediaSeedlingController oplusMediaSeedlingController = this.this$0;
        if (OsBinderCacheUtils.getCurrentUserId() != mediaData.getUserId() && !OplusMultiAppUtils.isOplusMultiAppUser(Integer.valueOf(mediaData.getUserId()))) {
            OplusNotificationLogger.logMediaSeedling("OplusMediaSeedlingController", "currentUserId " + OsBinderCacheUtils.getCurrentUserId() + " userId " + mediaData.getUserId());
            return;
        }
        AbsMediaClient absMediaClientAccess$createMediaClient = (AbsMediaClient) oplusMediaSeedlingController.mediaClients.get(str);
        if (absMediaClientAccess$createMediaClient == null) {
            OplusNotificationLogger.logMediaSeedling("OplusMediaSeedlingController", "onMediaDataLoaded: createMediaClient packageName=" + mediaData.getPackageName() + " key=" + str);
            absMediaClientAccess$createMediaClient = OplusMediaSeedlingController.access$createMediaClient(oplusMediaSeedlingController, str, mediaData);
            absMediaClientAccess$createMediaClient.onCreate();
            oplusMediaSeedlingController.mediaClients.put(str, absMediaClientAccess$createMediaClient);
        } else {
            OplusMediaSeedlingController$mediaDataUpdateListener$1$$ExternalSyntheticOutline0.m("warning: onMediaDataLoaded: old mediaClient is not null! key=", str, "OplusMediaSeedlingController");
        }
        absMediaClientAccess$createMediaClient.onMediaDataLoaded(mediaData);
        if (Intrinsics.areEqual(str, str2) || str2 == null) {
            return;
        }
        OplusMediaSeedlingController.access$removeMediaClient(oplusMediaSeedlingController, str2);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public final void onMediaDataRemoved(String str, boolean z) {
        OplusMediaSeedlingController$mediaDataUpdateListener$1$$ExternalSyntheticOutline0.m("onMediaDataRemoved: ", str, "OplusMediaSeedlingController");
        OplusMediaSeedlingController.access$removeMediaClient(this.this$0, str);
    }
}
