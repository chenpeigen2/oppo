package com.android.settingslib.media.session;

import android.media.session.MediaSessionManager;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MediaSessionManagerExtKt {
    public static final Flow getActiveMediaChanges(MediaSessionManager mediaSessionManager) {
        return FlowKt.buffer$default(-1, 2, FlowKt.callbackFlow(new MediaSessionManagerExtKt$activeMediaChanges$1(mediaSessionManager, null)));
    }

    public static final Flow getDefaultRemoteSessionChanged(MediaSessionManager mediaSessionManager) {
        return FlowKt.buffer$default(-1, 2, FlowKt.callbackFlow(new MediaSessionManagerExtKt$defaultRemoteSessionChanged$1(mediaSessionManager, null)));
    }
}
