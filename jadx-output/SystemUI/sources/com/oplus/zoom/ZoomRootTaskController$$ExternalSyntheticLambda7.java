package com.oplus.zoom;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomRootTaskController$$ExternalSyntheticLambda7 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;

    public /* synthetic */ ZoomRootTaskController$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        boolean z = this.f$0;
        ZoomRootTaskManager zoomRootTaskManager = (ZoomRootTaskManager) obj;
        switch (i) {
            case 0:
                zoomRootTaskManager.onSplitDragAnimationEnd(z);
                break;
            default:
                zoomRootTaskManager.onSplitDragAnimationStart(z);
                break;
        }
    }
}
