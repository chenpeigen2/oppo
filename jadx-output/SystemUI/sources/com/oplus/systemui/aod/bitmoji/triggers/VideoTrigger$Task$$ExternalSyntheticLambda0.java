package com.oplus.systemui.aod.bitmoji.triggers;

import com.oplus.systemui.aod.bitmoji.triggers.VideoTrigger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VideoTrigger$Task$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ VideoTrigger.Task f$0;

    @Override // java.lang.Runnable
    public final void run() {
        VideoTrigger.Task task = this.f$0;
        VideoTrigger videoTrigger = task.this$0;
        videoTrigger.onTriggerChanged(videoTrigger.getTriggerId(), task.this$0.mUsing.get());
    }
}
