package com.oplus.zoom.pointerhandler;

import com.oplus.zoom.pointerhandler.ZoomBasePointerHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomBasePointerHandler$2$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZoomBasePointerHandler.AnonymousClass2 f$0;

    public /* synthetic */ ZoomBasePointerHandler$2$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ZoomBasePointerHandler.AnonymousClass2 anonymousClass2 = this.f$0;
        switch (i) {
            case 0:
                anonymousClass2.lambda$onAnimationEnd$0();
                break;
            default:
                anonymousClass2.lambda$onAnimationCancel$1();
                break;
        }
    }
}
