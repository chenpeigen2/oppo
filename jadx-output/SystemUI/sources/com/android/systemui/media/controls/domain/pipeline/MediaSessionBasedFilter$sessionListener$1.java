package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.MediaSessionManager;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaSessionBasedFilter$sessionListener$1 implements MediaSessionManager.OnActiveSessionsChangedListener {
    public /* synthetic */ MediaSessionBasedFilter this$0;

    @Override // android.media.session.MediaSessionManager.OnActiveSessionsChangedListener
    public final void onActiveSessionsChanged(List list) {
        MediaSessionBasedFilter.access$handleControllersChanged(this.this$0, list);
    }
}
