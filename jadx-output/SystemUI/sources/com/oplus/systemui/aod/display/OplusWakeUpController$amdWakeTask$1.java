package com.oplus.systemui.aod.display;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusWakeUpController$amdWakeTask$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusWakeUpController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.notifyWakeUpCallback(2);
                break;
            default:
                this.this$0.notifyHideCallback();
                break;
        }
    }
}
