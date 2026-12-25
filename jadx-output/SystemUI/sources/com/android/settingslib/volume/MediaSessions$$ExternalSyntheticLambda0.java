package com.android.settingslib.volume;

import android.media.session.MediaSessionManager;
import com.android.settingslib.volume.MediaSessions;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class MediaSessions$$ExternalSyntheticLambda0 implements MediaSessionManager.OnActiveSessionsChangedListener {
    public /* synthetic */ MediaSessions f$0;

    @Override // android.media.session.MediaSessionManager.OnActiveSessionsChangedListener
    public final void onActiveSessionsChanged(List list) {
        MediaSessions mediaSessions = this.f$0;
        MediaSessions.Companion companion = MediaSessions.Companion;
        list.getClass();
        mediaSessions.onActiveSessionsUpdatedH(list);
    }
}
