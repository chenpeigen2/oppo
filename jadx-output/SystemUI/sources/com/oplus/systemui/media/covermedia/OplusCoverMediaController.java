package com.oplus.systemui.media.covermedia;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.media.OplusMediaControllerEx$IMediaListener;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.util.ViewController;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCoverMediaController extends ViewController implements OplusMediaControllerEx$IMediaListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusCoverMediaControll";
    private MediaData mCurData;
    private String mCurKeyHandling;
    private String mCurOldKeyHandling;
    private final MediaDataManager mediaDataManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusCoverMediaController(OplusCoverMediaView oplusCoverMediaView, MediaDataManager mediaDataManager) {
        super(oplusCoverMediaView);
        this.mediaDataManager = mediaDataManager;
    }

    public final MediaDataManager getMediaDataManager() {
        return this.mediaDataManager;
    }

    @Override // com.android.systemui.media.OplusMediaControllerEx$IMediaListener, com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.OplusMediaControllerEx$IMediaListener, com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        MediaData mediaData2;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Cover onMediaDataLoaded() called with: curKeyHandling = [", str, "]. key = [", str, "], oldKey = [");
        sbM.append(str2);
        sbM.append("], data = [");
        sbM.append(mediaData);
        sbM.append("], immediately = [");
        sbM.append(z);
        sbM.append("] ");
        OplusNotificationLogger.logCoverMediaPanel(TAG, sbM.toString());
        this.mCurKeyHandling = str;
        this.mCurOldKeyHandling = str2;
        this.mCurData = mediaData;
        OplusNotificationLogger.logCoverMediaPanel(TAG, "bindDataForView() called, key = " + str);
        String str3 = this.mCurKeyHandling;
        if (str3 != null && (mediaData2 = this.mCurData) != null) {
            ((OplusCoverMediaView) this.mView).bindPlayer(mediaData2, str3);
            return;
        }
        OplusNotificationLogger.logCoverMediaPanel(TAG, "Error!! bindDataForView() bind Failed!!! curData = " + this.mCurData + ", curKey = " + str3);
    }

    @Override // com.android.systemui.media.OplusMediaControllerEx$IMediaListener, com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataRemoved(String str, boolean z) {
        OplusNotificationLogger.logCoverMediaPanel(TAG, "COVER onMediaDataRemoved() called with: key = [" + str + "]");
        OplusNotificationLogger.logCoverMediaPanel(TAG, "unbindMediaData");
        if (Intrinsics.areEqual(str, this.mCurKeyHandling)) {
            this.mCurKeyHandling = null;
            this.mCurOldKeyHandling = null;
            this.mCurData = null;
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        OplusNotificationLogger.logCoverMediaPanel(TAG, "onViewAttached");
        MediaDataManager mediaDataManager = this.mediaDataManager;
        if (mediaDataManager != null) {
            mediaDataManager.addListener(this);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        OplusNotificationLogger.logCoverMediaPanel(TAG, "onViewDetached");
        MediaDataManager mediaDataManager = this.mediaDataManager;
        if (mediaDataManager != null) {
            mediaDataManager.removeListener(this);
        }
    }
}
