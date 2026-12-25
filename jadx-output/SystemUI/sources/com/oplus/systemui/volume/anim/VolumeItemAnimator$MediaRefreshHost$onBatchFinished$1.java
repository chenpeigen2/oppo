package com.oplus.systemui.volume.anim;

import com.oplus.systemui.volume.VolumeListAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumeItemAnimator$MediaRefreshHost$onBatchFinished$1 implements Runnable {
    public /* synthetic */ VolumeItemAnimator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        VolumeListAdapter adapter = this.this$0.getAdapter();
        if (adapter.pendingMediaRefresh) {
            adapter.pendingMediaRefresh = false;
            adapter.switchToDataSourcePanel(true);
        }
    }
}
