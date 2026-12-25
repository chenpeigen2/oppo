package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.PlaybackState;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MediaTimeoutListener$PlaybackStateListener$processState$3 implements Runnable {
    public /* synthetic */ PlaybackState $state;
    public /* synthetic */ MediaTimeoutListener this$0;
    public /* synthetic */ MediaTimeoutListener.PlaybackStateListener this$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.getStateCallback().invoke(this.this$1.getKey(), this.$state);
    }
}
