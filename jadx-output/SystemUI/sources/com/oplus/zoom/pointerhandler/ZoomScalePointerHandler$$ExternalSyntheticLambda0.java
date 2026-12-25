package com.oplus.zoom.pointerhandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomScalePointerHandler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZoomScalePointerHandler f$0;

    public /* synthetic */ ZoomScalePointerHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ZoomScalePointerHandler zoomScalePointerHandler = this.f$0;
        switch (i) {
            case 0:
                zoomScalePointerHandler.lambda$onUp$0();
                break;
            case 1:
                zoomScalePointerHandler.lambda$onUp$2();
                break;
            default:
                zoomScalePointerHandler.lambda$onUp$3();
                break;
        }
    }
}
