package com.android.settingslib.volume;

import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaSessions$mRemoteSessionCallback$1 implements MediaSessionManager.RemoteSessionCallback {
    public /* synthetic */ MediaSessions this$0;

    public final void onDefaultRemoteSessionChanged(MediaSession.Token token) {
        this.this$0.mHandler.obtainMessage(3, token).sendToTarget();
    }

    public final void onVolumeChanged(MediaSession.Token token, int i) {
        this.this$0.mHandler.obtainMessage(2, i, 0, token).sendToTarget();
    }
}
