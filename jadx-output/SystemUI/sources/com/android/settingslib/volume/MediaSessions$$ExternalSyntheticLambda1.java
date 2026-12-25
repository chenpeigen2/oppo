package com.android.settingslib.volume;

import android.media.MediaRouter2;
import com.android.settingslib.volume.MediaSessions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessions$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ MediaSessions f$0;
    public /* synthetic */ MediaRouter2 f$1;

    @Override // java.lang.Runnable
    public final void run() {
        MediaSessions mediaSessions = this.f$0;
        MediaRouter2 mediaRouter2 = this.f$1;
        MediaSessions.Companion companion = MediaSessions.Companion;
        mediaSessions.onSystemSessionOverridesChanged(mediaRouter2.getSystemSessionOverridesAppIds());
    }
}
