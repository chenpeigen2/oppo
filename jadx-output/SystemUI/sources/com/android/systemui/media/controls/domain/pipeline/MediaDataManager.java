package com.android.systemui.media.controls.domain.pipeline;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.util.MediaFlags;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.media.OplusMediaPlayerInfo;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MediaDataManager {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final boolean isMediaNotification(StatusBarNotification statusBarNotification) {
            return statusBarNotification.getNotification().isMediaNotification();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener extends MediaDataProcessor.Listener {
        @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
        default void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        }

        @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
        default void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        }

        @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
        default void onMediaDataRemoved(String str, boolean z) {
        }
    }

    static /* synthetic */ MediaButton createOplusActionsFromState$default(MediaDataManager mediaDataManager, String str, MediaController mediaController, UserHandle userHandle, MediaData mediaData, int i) {
        List<Integer> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        if ((i & 32) != 0) {
            mediaData = null;
        }
        return mediaDataManager.createOplusActionsFromState(str, mediaController, null, userHandle, listEmptyList, mediaData);
    }

    static boolean isMediaNotification(StatusBarNotification statusBarNotification) {
        return Companion.isMediaNotification(statusBarNotification);
    }

    default void addListener(Listener listener) {
    }

    void addResumptionControls(int i, MediaDescription mediaDescription, Runnable runnable, MediaSession.Token token, String str, PendingIntent pendingIntent, String str2);

    default boolean checkPlayBackStateActive(PlaybackState playbackState, String str, String str2, CharSequence charSequence, CharSequence charSequence2) {
        return false;
    }

    default MediaButton createOplusActionsFromState(String str, MediaController mediaController, MediaFlags mediaFlags, UserHandle userHandle, List<Integer> list, MediaData mediaData) {
        return null;
    }

    boolean dismissMediaData(String str, long j, boolean z);

    default MediaData getMediaData(String str) {
        return null;
    }

    default MediaSession.Token getSessionToken(StatusBarNotification statusBarNotification) {
        return null;
    }

    boolean hasActiveMedia();

    boolean hasAnyMedia();

    default boolean isOplusCustomMediaNotification(boolean z, NotificationEntry notificationEntry) {
        return false;
    }

    default Bitmap loadBitmapFromUri(MediaMetadata mediaMetadata) {
        return null;
    }

    default void notifyMediaDataLoaded(String str, String str2, MediaData mediaData) {
    }

    default void onMediaDataLoaded(String str, String str2, MediaData mediaData, String str3) {
    }

    default void onMediaPlayerAdded(OplusMediaPlayerInfo oplusMediaPlayerInfo) {
    }

    default void onMediaPlayerAddedForce(OplusMediaPlayerInfo oplusMediaPlayerInfo, String str) {
    }

    default void onMediaPlayerRemove(OplusMediaPlayerInfo oplusMediaPlayerInfo) {
    }

    void onNotificationAdded(String str, NotificationEntry notificationEntry);

    void onNotificationRemoved(String str);

    default void onStateUpdate(String str, PlaybackState playbackState) {
    }

    void onSwipeToDismiss();

    default void removeEntry(NotificationEntry notificationEntry) {
    }

    default void removeListener(Listener listener) {
    }

    /* renamed from: setInactive */
    void mo6089setInactive(String str, boolean z, boolean z2);

    void setMediaResumptionEnabled(boolean z);

    void setResumeAction(String str, Runnable runnable);
}
