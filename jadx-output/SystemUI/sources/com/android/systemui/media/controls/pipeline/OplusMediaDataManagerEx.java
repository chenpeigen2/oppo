package com.android.systemui.media.controls.pipeline;

import android.app.Notification;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.models.OplusMediaDataModel;
import com.android.systemui.media.controls.models.player.OplusMediaLyricData;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaNotificationAction;
import com.android.systemui.media.controls.util.MediaFlags;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.media.OplusMediaEvent;
import com.oplus.media.OplusMediaPlayerInfo;
import java.io.PrintWriter;
import java.util.List;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusMediaDataManagerEx implements OplusMediaDataModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OplusMediaDataCallBack {
        default void onPlayerInfoChange(List<OplusMediaPlayerInfo> list) {
        }
    }

    @Override // com.android.systemui.media.controls.models.OplusMediaDataModel
    public /* bridge */ /* synthetic */ void addOplusMediaDataCallback(OplusMediaDataCallBack oplusMediaDataCallBack) {
        super.addOplusMediaDataCallback(oplusMediaDataCallBack);
    }

    public void createActionsFromNotification(NotificationEntry notificationEntry) {
    }

    public MediaButton createActionsFromState(String str, MediaController mediaController, MediaFlags mediaFlags, UserHandle userHandle, List<Integer> list, MediaData mediaData) {
        return null;
    }

    public MediaNotificationAction createMediaActionForNotification(StatusBarNotification statusBarNotification, Notification.Action action, Drawable drawable) {
        return null;
    }

    public void dump(PrintWriter printWriter) {
    }

    public String findExistingEntry(String str) {
        return "";
    }

    public Object getArtWorkIconByMediaMetaData(MediaMetadata mediaMetadata, String str, UserHandle userHandle, Continuation continuation) {
        return null;
    }

    @Override // com.android.systemui.media.controls.models.OplusMediaDataModel
    public /* bridge */ /* synthetic */ List getCurrentPlayerInfoList() {
        return super.getCurrentPlayerInfoList();
    }

    @Override // com.android.systemui.media.controls.models.OplusMediaDataModel
    public /* bridge */ /* synthetic */ List getHistoryMediaPlayerInfoList() {
        return super.getHistoryMediaPlayerInfoList();
    }

    public String getLabelByPkg(String str) {
        return "";
    }

    public int getMediaPlayerIndex(String str) {
        return -1;
    }

    public String getPlayerId(String str) {
        return null;
    }

    public int getPreState(MediaData mediaData) {
        return 0;
    }

    public MediaAction getResumeMediaAction(Runnable runnable, int i) {
        return null;
    }

    public MediaSession.Token getSessionToken(StatusBarNotification statusBarNotification, boolean z) {
        return (MediaSession.Token) statusBarNotification.getNotification().extras.getParcelable("android.mediaSession", MediaSession.Token.class);
    }

    public int getUserIdForPlayerId(String str) {
        return 0;
    }

    public void init(MediaDataManager mediaDataManager) {
    }

    public boolean isMediaCustomNotification(StatusBarNotification statusBarNotification) {
        return false;
    }

    public boolean isOplusCustomMediaNotification(boolean z, NotificationEntry notificationEntry) {
        return false;
    }

    public boolean isOplusMediaDataSource() {
        return false;
    }

    public boolean isPlaybackActive(Integer num) {
        return (num == null || num.intValue() == 7) ? false : true;
    }

    public OplusMediaLyricData loadLyricInBg(String str, MediaMetadata mediaMetadata, String str2, String str3, String str4, OplusMediaLyricData oplusMediaLyricData) {
        return null;
    }

    public boolean needCreateActionsFromNotification(String str, UserHandle userHandle, MediaFlags mediaFlags, boolean z) {
        return z;
    }

    public boolean needLoadMediaData(boolean z, boolean z2, StatusBarNotification statusBarNotification) {
        return z && z2;
    }

    public void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
    }

    public void onNotificationAdded(String str, StatusBarNotification statusBarNotification) {
    }

    public void onNotificationRemoved(String str, String str2) {
    }

    @Override // com.android.systemui.media.controls.models.OplusMediaDataModel
    public /* bridge */ /* synthetic */ void removeOplusMediaDataCallback(OplusMediaDataCallBack oplusMediaDataCallBack) {
        super.removeOplusMediaDataCallback(oplusMediaDataCallBack);
    }

    @Override // com.android.systemui.media.controls.models.OplusMediaDataModel
    public /* bridge */ /* synthetic */ void requestFavoriteState(String str) {
        super.requestFavoriteState(str);
    }

    @Override // com.android.systemui.media.controls.models.OplusMediaDataModel
    public /* bridge */ /* synthetic */ void requestMediaMetadata(String str) {
        super.requestMediaMetadata(str);
    }

    @Override // com.android.systemui.media.controls.models.OplusMediaDataModel
    public /* bridge */ /* synthetic */ void requestPlaybackState(String str) {
        super.requestPlaybackState(str);
    }

    @Override // com.android.systemui.media.controls.models.OplusMediaDataModel
    public /* bridge */ /* synthetic */ void sendEvent(OplusMediaEvent oplusMediaEvent) {
        super.sendEvent(oplusMediaEvent);
    }

    @Override // com.android.systemui.media.controls.models.OplusMediaDataModel
    public /* bridge */ /* synthetic */ void setMediaControlBlackList(List list) {
        super.setMediaControlBlackList(list);
    }
}
