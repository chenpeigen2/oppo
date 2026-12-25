package com.oplus.systemui.media;

import android.media.AudioAttributes;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Binder;
import android.os.PowerManager;
import android.os.UserHandle;
import android.provider.MediaStore;
import com.android.systemui.media.NotificationPlayerEx;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.systemui.notification.extend.OplusNotificationEx;
import com.oplusos.systemui.common.utils.OplusMultiAppUtils;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationPlayerExImpl extends NotificationPlayerEx implements OplusNotificationEx {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.android.systemui.media.NotificationPlayerEx
    public UserHandle getCallingUserHandle() {
        if (1000 == Binder.getCallingUid()) {
            return new UserHandle(OsBinderCacheUtils.getCurrentUserId());
        }
        UserHandle callingUserHandle = Binder.getCallingUserHandle();
        callingUserHandle.getClass();
        return callingUserHandle;
    }

    @Override // com.android.systemui.media.NotificationPlayerEx
    public boolean isSilentOrVibrate(AudioManager audioManager) {
        int ringerModeInternal = audioManager.getRingerModeInternal();
        return ringerModeInternal == 0 || ringerModeInternal == 1;
    }

    @Override // com.android.systemui.media.NotificationPlayerEx
    public boolean needUseSystemUser(UserHandle userHandle, Uri uri) {
        return OplusMultiAppUtils.isOplusMultiAppUser(Integer.valueOf(userHandle.getIdentifier())) && StringsKt__StringsJVMKt.startsWith(uri.toString(), MediaStore.Audio.Media.INTERNAL_CONTENT_URI.toString(), false);
    }

    @Override // com.android.systemui.media.NotificationPlayerEx
    public void onAcquireWakeLock(PowerManager.WakeLock wakeLock) {
        wakeLock.acquire(10000L);
    }

    @Override // com.android.systemui.media.NotificationPlayerEx
    public boolean shouldNotificationSoundPlay(AudioManager audioManager, AudioAttributes audioAttributes) {
        int ringerModeInternal = audioManager.getRingerModeInternal();
        return audioManager.shouldNotificationSoundPlay(audioAttributes) && !(ringerModeInternal == 0 || ringerModeInternal == 1);
    }

    @Override // com.android.systemui.media.NotificationPlayerEx
    public final boolean shouldReleaseWakeLock(boolean z) {
        return z;
    }
}
