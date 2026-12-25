package com.oplus.systemui.qs.media;

import android.content.res.Resources;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.oplus.systemui.media.OplusMediaDataFilterExImpl;
import com.oplus.systemui.qs.OplusQSContainerImplController;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsMediaControllerExImpl implements MediaDataManager.Listener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsMediaControllerExImpl";
    private MediaData currentMediaData;
    private IMediaModeChangeListener mediaModeChangeListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface IMediaModeChangeListener {
    }

    public OplusQsMediaControllerExImpl(MediaDataManager mediaDataManager) {
        OplusNotificationLogger.logMediaPanel(TAG, "init mediaDataManager: " + mediaDataManager);
        mediaDataManager.addListener(this);
    }

    private final void setCurrentMediaData(MediaData mediaData) throws Resources.NotFoundException {
        MediaData mediaData2 = this.currentMediaData;
        if ((mediaData2 == null && mediaData != null) || (mediaData2 != null && mediaData == null)) {
            boolean z = mediaData != null;
            OplusNotificationLogger.logMediaPanel(TAG, "mediaMode changed: " + z);
            IMediaModeChangeListener iMediaModeChangeListener = this.mediaModeChangeListener;
            if (iMediaModeChangeListener != null) {
                ((OplusQSContainerImplController.C21991) iMediaModeChangeListener).onChanged(z);
            }
        }
        this.currentMediaData = mediaData;
    }

    public final IMediaModeChangeListener getMediaModeChangeListener() {
        return this.mediaModeChangeListener;
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) throws Resources.NotFoundException {
        QSFeatureOption.INSTANCE.getClass();
        if (QSFeatureOption.isMediaShowSupport) {
            return;
        }
        OplusMediaDataFilterExImpl.MediaPlayerData.MediaSortKey firstActiveMediaSortKey = OplusMediaDataFilterExImpl.MediaPlayerData.INSTANCE.getFirstActiveMediaSortKey();
        setCurrentMediaData(firstActiveMediaSortKey != null ? firstActiveMediaSortKey.getData() : null);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataRemoved(String str, boolean z) throws Resources.NotFoundException {
        QSFeatureOption.INSTANCE.getClass();
        if (QSFeatureOption.isMediaShowSupport) {
            return;
        }
        OplusMediaDataFilterExImpl.MediaPlayerData.MediaSortKey firstActiveMediaSortKey = OplusMediaDataFilterExImpl.MediaPlayerData.INSTANCE.getFirstActiveMediaSortKey();
        setCurrentMediaData(firstActiveMediaSortKey != null ? firstActiveMediaSortKey.getData() : null);
    }

    public final void setMediaModeChangeListener(IMediaModeChangeListener iMediaModeChangeListener) {
        if (iMediaModeChangeListener != null) {
            ((OplusQSContainerImplController.C21991) iMediaModeChangeListener).onChanged(this.currentMediaData != null);
        }
        this.mediaModeChangeListener = iMediaModeChangeListener;
    }
}
