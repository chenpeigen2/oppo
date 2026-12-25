package com.android.settingslib.media.session;

import android.media.session.MediaSessionManager;
import java.util.List;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessionManagerExtKt$activeMediaChanges$1$$ExternalSyntheticLambda0 implements MediaSessionManager.OnActiveSessionsChangedListener {
    public /* synthetic */ ProducerScope f$0;

    @Override // android.media.session.MediaSessionManager.OnActiveSessionsChangedListener
    public final void onActiveSessionsChanged(List list) {
        ProducerScope producerScope = this.f$0;
        BuildersKt.launch$default(producerScope, null, null, new MediaSessionManagerExtKt$activeMediaChanges$1$listener$1$1(producerScope, list, null), 3);
    }
}
