package com.android.systemui.statusbar;

import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import com.android.systemui.keyguard.KeyguardSliceProvider;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusNotificationMediaManagerExt {
    public void dump(PrintWriter printWriter) {
    }

    public void findAndUpdateMediaNotifications(NotificationEntry notificationEntry, ArrayList<KeyguardSliceProvider> arrayList) {
    }

    public void findAndUpdateMediaNotifications(NotificationEntry notificationEntry, boolean z, ArrayList<KeyguardSliceProvider> arrayList) {
    }

    public List<MediaController> getActiveSessionsForUser(MediaSessionManager mediaSessionManager) {
        return new ArrayList();
    }

    public int getMediaControllerPlaybackState(MediaController mediaController) {
        return 0;
    }

    public boolean isMediaNotification(NotificationEntry notificationEntry) {
        return false;
    }

    public boolean isOplusCustomMediaNotification(NotificationEntry notificationEntry) {
        return false;
    }

    public boolean isOplusLogic() {
        return false;
    }

    public void removeEntry(NotificationEntry notificationEntry) {
    }

    public void setPlaybackState(PlaybackState playbackState) {
    }

    public void findAndUpdateMediaNotifications(ArrayList<KeyguardSliceProvider> arrayList) {
    }

    public int getMediaControllerPlaybackState(MediaController mediaController, MediaSession.Token token, NotificationEntry notificationEntry) {
        return 0;
    }

    public void findAndUpdateMediaNotifications(ArrayList<KeyguardSliceProvider> arrayList, PlaybackState playbackState) {
    }
}
