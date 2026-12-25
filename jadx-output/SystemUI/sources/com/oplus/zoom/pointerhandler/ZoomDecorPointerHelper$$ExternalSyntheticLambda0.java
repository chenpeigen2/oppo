package com.oplus.zoom.pointerhandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomDecorPointerHelper$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZoomDecorPointerHelper f$0;

    public /* synthetic */ ZoomDecorPointerHelper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ZoomDecorPointerHelper zoomDecorPointerHelper = this.f$0;
        switch (i) {
            case 0:
                zoomDecorPointerHelper.lambda$onDoubleTap$2();
                break;
            case 1:
                zoomDecorPointerHelper.lambda$onSingleTapUp$0();
                break;
            default:
                zoomDecorPointerHelper.lambda$onSingleTapUp$1();
                break;
        }
    }
}
