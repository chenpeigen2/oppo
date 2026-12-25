package com.oplus.zoom.zoomstate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomStateManager$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZoomStateManager f$0;

    public /* synthetic */ ZoomStateManager$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ZoomStateManager zoomStateManager = this.f$0;
        switch (i) {
            case 0:
                zoomStateManager.lambda$new$0();
                break;
            case 1:
                zoomStateManager.lambda$setZoomLeashShowInEnd$4();
                break;
            default:
                zoomStateManager.lambda$onZoomEnter$2();
                break;
        }
    }
}
