package com.android.systemui.media;

import android.media.AudioAttributes;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Binder;
import android.os.PowerManager;
import android.os.UserHandle;
import com.android.systemui.notification.NotificationEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class NotificationPlayerEx implements NotificationEx {
    public UserHandle getCallingUserHandle() {
        return Binder.getCallingUserHandle();
    }

    public boolean isSilentOrVibrate(AudioManager audioManager) {
        return false;
    }

    public boolean needUseSystemUser(UserHandle userHandle, Uri uri) {
        return false;
    }

    public void onAcquireWakeLock(PowerManager.WakeLock wakeLock) {
        wakeLock.acquire();
    }

    public boolean shouldNotificationSoundPlay(AudioManager audioManager, AudioAttributes audioAttributes) {
        return true;
    }

    public boolean shouldReleaseWakeLock(boolean z) {
        return true;
    }
}
