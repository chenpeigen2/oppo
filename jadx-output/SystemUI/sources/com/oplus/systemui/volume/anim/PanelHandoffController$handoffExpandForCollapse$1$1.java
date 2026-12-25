package com.oplus.systemui.volume.anim;

import com.oplus.systemui.volume.anim.VolumeItemAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PanelHandoffController$handoffExpandForCollapse$1$1 implements Runnable {
    public /* synthetic */ PanelHandoffController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ((VolumeItemAnimator.HandoffHost) this.this$0.host).this$0.dispatchFinishedWhenDone();
    }
}
