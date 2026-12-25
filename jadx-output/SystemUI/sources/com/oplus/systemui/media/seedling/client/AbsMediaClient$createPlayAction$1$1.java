package com.oplus.systemui.media.seedling.client;

import android.media.session.MediaController;
import com.oplus.systemui.media.seedling.OplusMediaSeedlingController$mediaDataUpdateListener$1$$ExternalSyntheticOutline0;
import com.oplus.systemui.media.seedling.utils.StatisticsManager;
import com.oplus.systemui.seedlingservice.mediaControl.MediaActionRunnable;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AbsMediaClient$createPlayAction$1$1 extends MediaActionRunnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AbsMediaClient this$0;

    public /* synthetic */ AbsMediaClient$createPlayAction$1$1(AbsMediaClient absMediaClient, int i) {
        this.$r8$classId = i;
        this.this$0 = absMediaClient;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController.TransportControls transportControls;
        MediaController.TransportControls transportControls2;
        MediaController.TransportControls transportControls3;
        MediaController.TransportControls transportControls4;
        switch (this.$r8$classId) {
            case 0:
                OplusNotificationLogger.logMediaSeedling("AbsMediaClient", "click play");
                this.this$0.tempSuppressSeekBarUpdate();
                MediaController mediaController = this.this$0.getMediaController();
                if (mediaController != null && (transportControls = mediaController.getTransportControls()) != null) {
                    transportControls.play();
                }
                StatisticsManager.Companion.getInstance().doUpload(4, getCardEntrance(), StatisticsManager.UPLOAD_VALUE_DEFAULT, StatisticsManager.EVENT_ID_MEDIA_ACTION);
                break;
            case 1:
                OplusMediaSeedlingController$mediaDataUpdateListener$1$$ExternalSyntheticOutline0.m("showMediaOutputDialog: playId=", this.this$0.getMediaData().getPlayerId(), "AbsMediaClient");
                AbsMediaClient absMediaClient = this.this$0;
                absMediaClient.showMediaOutputDialog(absMediaClient.getMediaData().getPackageName());
                StatisticsManager.Companion.getInstance().doUpload(5, getCardEntrance(), StatisticsManager.UPLOAD_VALUE_DEFAULT, StatisticsManager.EVENT_ID_MEDIA_ACTION);
                break;
            case 2:
                OplusNotificationLogger.logMediaSeedling("AbsMediaClient", "click pause mediaController:" + this.this$0.getMediaController());
                this.this$0.tempSuppressSeekBarUpdate();
                MediaController mediaController2 = this.this$0.getMediaController();
                if (mediaController2 != null && (transportControls2 = mediaController2.getTransportControls()) != null) {
                    transportControls2.pause();
                }
                StatisticsManager.Companion.getInstance().doUpload(3, getCardEntrance(), StatisticsManager.UPLOAD_VALUE_DEFAULT, StatisticsManager.EVENT_ID_MEDIA_ACTION);
                break;
            case 3:
                OplusNotificationLogger.logMediaSeedling("AbsMediaClient", "click skipToNext");
                this.this$0.getMediaDataCombineLatest().tempSuppressMediaListSort();
                this.this$0.tempSuppressSeekBarUpdate();
                MediaController mediaController3 = this.this$0.getMediaController();
                if (mediaController3 != null && (transportControls3 = mediaController3.getTransportControls()) != null) {
                    transportControls3.skipToNext();
                }
                this.this$0.getMediaData().setAlbumRotationDirection("rotate-r");
                StatisticsManager.Companion.getInstance().doUpload(2, getCardEntrance(), StatisticsManager.UPLOAD_VALUE_DEFAULT, StatisticsManager.EVENT_ID_MEDIA_ACTION);
                break;
            default:
                OplusNotificationLogger.logMediaSeedling("AbsMediaClient", "click skipToPrevious");
                this.this$0.getMediaDataCombineLatest().tempSuppressMediaListSort();
                this.this$0.tempSuppressSeekBarUpdate();
                MediaController mediaController4 = this.this$0.getMediaController();
                if (mediaController4 != null && (transportControls4 = mediaController4.getTransportControls()) != null) {
                    transportControls4.skipToPrevious();
                }
                this.this$0.getMediaData().setAlbumRotationDirection("rotate-l");
                StatisticsManager.Companion.getInstance().doUpload(1, getCardEntrance(), StatisticsManager.UPLOAD_VALUE_DEFAULT, StatisticsManager.EVENT_ID_MEDIA_ACTION);
                break;
        }
    }
}
