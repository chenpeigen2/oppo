package com.android.systemui.media;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import com.android.systemui.media.controls.util.MediaMetadataUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationMediaManager$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ NotificationMediaManager$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarNotification statusBarNotification;
        MediaController mediaController;
        MediaSession.Token token;
        switch (this.$r8$classId) {
            case 0:
                NotificationMediaManager notificationMediaManager = (NotificationMediaManager) this.f$0;
                ArrayList arrayList = (ArrayList) this.f$1;
                int mediaControllerPlaybackState = notificationMediaManager.mOplusNotificationMediaManagerExt.getMediaControllerPlaybackState(notificationMediaManager.mMediaController);
                Handler handler = notificationMediaManager.mHandler;
                NotificationMediaManager$$ExternalSyntheticLambda4 notificationMediaManager$$ExternalSyntheticLambda4 = new NotificationMediaManager$$ExternalSyntheticLambda4();
                notificationMediaManager$$ExternalSyntheticLambda4.f$0 = notificationMediaManager;
                notificationMediaManager$$ExternalSyntheticLambda4.f$1 = arrayList;
                notificationMediaManager$$ExternalSyntheticLambda4.f$2 = mediaControllerPlaybackState;
                VarHandle.storeStoreFence();
                handler.post(notificationMediaManager$$ExternalSyntheticLambda4);
                break;
            case 1:
                NotificationMediaManager notificationMediaManager2 = (NotificationMediaManager) this.f$0;
                List list = (List) this.f$1;
                notificationMediaManager2.getClass();
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        statusBarNotification = (StatusBarNotification) it.next();
                        if (statusBarNotification.getNotification().isMediaNotification() && (token = (MediaSession.Token) statusBarNotification.getNotification().extras.getParcelable("android.mediaSession", MediaSession.Token.class)) != null) {
                            mediaController = new MediaController(notificationMediaManager2.mContext, token);
                            if (3 == notificationMediaManager2.mOplusNotificationMediaManagerExt.getMediaControllerPlaybackState(mediaController)) {
                            }
                        }
                    } else {
                        statusBarNotification = null;
                        mediaController = null;
                    }
                }
                if (mediaController != null) {
                    MediaController mediaController2 = notificationMediaManager2.mMediaController;
                    if (!(mediaController2 == mediaController ? true : mediaController2 == null ? false : mediaController2.controlsSameSession(mediaController))) {
                        notificationMediaManager2.clearCurrentMediaNotificationSession();
                        notificationMediaManager2.mMediaController = mediaController;
                        notificationMediaManager2.mOplusNotificationMediaManagerExt.setPlaybackState(mediaController.getPlaybackState());
                        notificationMediaManager2.mMediaController.registerCallback(notificationMediaManager2.mMediaListener, notificationMediaManager2.mHandler);
                        notificationMediaManager2.mMediaMetadata = MediaMetadataUtils.copyWithoutArtworkBitmaps(notificationMediaManager2.mMediaController.getMetadata());
                    }
                }
                if (statusBarNotification != null && !statusBarNotification.getKey().equals(notificationMediaManager2.mMediaNotificationKey)) {
                    notificationMediaManager2.mMediaNotificationKey = statusBarNotification.getKey();
                    break;
                }
                break;
            default:
                NotificationMediaManager.this.setMediaMetadata((MediaMetadata) this.f$1);
                break;
        }
    }
}
