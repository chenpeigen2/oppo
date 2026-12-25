package com.oplus.systemui.qs.media;

import com.android.systemui.media.MediaDataExtKt;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQsMediaPanelViewController$mediaDataUpdateListener$1 implements MediaDataManager.Listener {
    public /* synthetic */ OplusQsMediaPanelViewController this$0;

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        OplusQsMediaPanelViewController oplusQsMediaPanelViewController = this.this$0;
        if (OsBinderCacheUtils.getCurrentUserId() != mediaData.getUserId() && !OplusMultiAppManager.getInstance().isMultiAppUserId(mediaData.getUserId())) {
            OplusNotificationLogger.logMediaPanel("OplusQsMediaPanelViewController", "onMediaDataLoaded getCurrentUserId is " + OsBinderCacheUtils.getCurrentUserId() + "data.userId is " + mediaData.getUserId());
            return;
        }
        OplusNotificationLogger.logMediaPanel("OplusQsMediaPanelViewController", "onMediaDataLoaded: " + MediaDataExtKt.printInfo(mediaData, true) + ", controller: " + this);
        MediaData mediaDataSelectMediaDataForBind = ((OplusQsBaseMediaPanelView) oplusQsMediaPanelViewController.mView).selectMediaDataForBind();
        if (!Intrinsics.areEqual(mediaDataSelectMediaDataForBind != null ? mediaDataSelectMediaDataForBind.getPackageName() : null, mediaData.getPackageName())) {
            OplusNotificationLogger.logMediaPanel("OplusQsMediaPanelViewController", "onMediaDataLoaded selectData: " + MediaDataExtKt.printInfo(mediaDataSelectMediaDataForBind, true));
        }
        ((OplusQsBaseMediaPanelView) oplusQsMediaPanelViewController.mView).bindMediaData(mediaDataSelectMediaDataForBind, "onMediaDataLoaded");
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public final void onMediaDataRemoved(String str, boolean z) {
        OplusNotificationLogger.logMediaPanel("OplusQsMediaPanelViewController", "onMediaDataRemoved: " + str);
        ((OplusQsBaseMediaPanelView) this.this$0.mView).unBindMediaData();
    }
}
