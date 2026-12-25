package com.android.settingslib.media.session;

import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MediaSessionManagerExtKt$defaultRemoteSessionChanged$1$callback$1 implements MediaSessionManager.RemoteSessionCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    public final void onDefaultRemoteSessionChanged(MediaSession.Token token) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new MediaSessionManagerExtKt$defaultRemoteSessionChanged$1$callback$1$onDefaultRemoteSessionChanged$1(producerScope, token, null), 3);
    }

    public final void onVolumeChanged(MediaSession.Token token, int i) {
    }
}
