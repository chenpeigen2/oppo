package com.android.systemui.lifecycle;

import android.view.Choreographer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SnapshotViewBindingRoot$frameCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ SnapshotViewBindingRoot this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        try {
            SnapshotViewBindingRoot.access$bindInvalidatedBindings(this.this$0);
        } finally {
            this.this$0.isFrameScheduled = false;
        }
    }
}
