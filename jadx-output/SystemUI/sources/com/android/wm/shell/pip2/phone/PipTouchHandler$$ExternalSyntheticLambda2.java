package com.android.wm.shell.pip2.phone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PipTouchHandler$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipTouchHandler f$0;

    public /* synthetic */ PipTouchHandler$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PipTouchHandler pipTouchHandler = this.f$0;
        switch (i) {
            case 0:
                pipTouchHandler.updateMovementBounds();
                break;
            case 1:
                pipTouchHandler.onInit();
                break;
            case 2:
                pipTouchHandler.lambda$new$0();
                break;
            case 3:
                pipTouchHandler.animateToUnStashedState();
                break;
            default:
                pipTouchHandler.lambda$new$2();
                break;
        }
    }
}
