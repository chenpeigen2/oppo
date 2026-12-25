package com.android.wm.shell.startingsurface;

import com.android.wm.shell.startingsurface.StartingSurfaceDrawer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StartingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StartingSurfaceDrawer.SnapshotRecord f$0;

    public /* synthetic */ StartingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        StartingSurfaceDrawer.SnapshotRecord snapshotRecord = this.f$0;
        switch (i) {
            case 0:
                snapshotRecord.lambda$scheduleRemove$0();
                break;
            default:
                snapshotRecord.removeImmediately();
                break;
        }
    }
}
