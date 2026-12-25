package com.android.systemui.media.dialog;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.session.MediaSession;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.settings.UserTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaOutputDialogReceiver extends BroadcastReceiver {
    private final MediaOutputDialogManager mediaOutputDialogManager;
    private final UserTracker userTracker;

    public MediaOutputDialogReceiver(MediaOutputDialogManager mediaOutputDialogManager, UserTracker userTracker) {
        this.mediaOutputDialogManager = mediaOutputDialogManager;
        this.userTracker = userTracker;
    }

    public final MediaSession.Token getMediaSessionTokenExtra(Intent intent) {
        return (MediaSession.Token) intent.getParcelableExtra("key_media_session_token", MediaSession.Token.class);
    }

    public final String getPackageNameExtra(Intent intent) {
        return intent.getStringExtra("package_name");
    }

    public final UserHandle getUserHandleExtra(Intent intent) {
        return (UserHandle) intent.getParcelableExtra("user_handle", UserHandle.class);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -2095758866) {
                if (action.equals("com.android.systemui.action.LAUNCH_SYSTEM_MEDIA_OUTPUT_DIALOG")) {
                    UserHandle userHandleExtra = getUserHandleExtra(intent);
                    if (userHandleExtra == null) {
                        Log.e("MediaOutputDlgReceiver", "Can't launch dialog. UserHandle is empty.");
                        return;
                    } else {
                        this.mediaOutputDialogManager.createAndShowForSystemRouting(null, null, null, userHandleExtra);
                        return;
                    }
                }
                return;
            }
            if (iHashCode == 1575256440 && action.equals("com.android.systemui.action.LAUNCH_MEDIA_OUTPUT_DIALOG")) {
                String packageNameExtra = getPackageNameExtra(intent);
                UserHandle userHandleExtra2 = getUserHandleExtra(intent);
                MediaSession.Token mediaSessionTokenExtra = getMediaSessionTokenExtra(intent);
                if (packageNameExtra == null || packageNameExtra.length() == 0) {
                    Log.e("MediaOutputDlgReceiver", "Can't launch dialog. Package name is empty.");
                    return;
                }
                if (userHandleExtra2 == null) {
                    userHandleExtra2 = this.userTracker.getUserHandle();
                    Log.w("MediaOutputDlgReceiver", "userHandle is null, using fallback from userTracker: " + userHandleExtra2);
                }
                this.mediaOutputDialogManager.createAndShow(packageNameExtra, false, null, userHandleExtra2, mediaSessionTokenExtra, (32 & 32) == 0, (32 & 64) == 0);
            }
        }
    }
}
