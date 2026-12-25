package com.android.systemui.dreams;

import com.android.systemui.dreams.DreamOverlayService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamOverlayService$3$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ DreamOverlayService$3$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((DreamOverlayService.AnonymousClass2) obj).this$0.mPowerInteractor.wakeUpIfDreaming("pickupGesture", 16);
                break;
            default:
                ((DreamOverlayService) obj).requestExit();
                break;
        }
    }
}
