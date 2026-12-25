package com.oplus.systemui.separate.guide;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsGuideEventController$stopListener$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQsGuideEventController this$0;

    public /* synthetic */ OplusQsGuideEventController$stopListener$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.keyguardUpdateMonitor.removeCallback(this.this$0.getKeyguardUpdateMonitorCallback());
                break;
            default:
                this.this$0.keyguardUpdateMonitor.registerCallback(this.this$0.getKeyguardUpdateMonitorCallback());
                break;
        }
    }
}
