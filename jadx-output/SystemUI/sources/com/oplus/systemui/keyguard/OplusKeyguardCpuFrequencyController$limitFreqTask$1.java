package com.oplus.systemui.keyguard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardCpuFrequencyController$limitFreqTask$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKeyguardCpuFrequencyController this$0;

    public /* synthetic */ OplusKeyguardCpuFrequencyController$limitFreqTask$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusKeyguardCpuFrequencyController.access$applyFrequencyLimit(this.this$0, true);
                break;
            case 1:
                OplusKeyguardCpuFrequencyController.notifyScreenEvent$default(this.this$0, false, "onScreenTurnedOff", 8);
                break;
            case 2:
                OplusKeyguardCpuFrequencyController.notifyScreenEvent$default(this.this$0, true, "onScreenTurnedOn", 12);
                break;
            case 3:
                OplusKeyguardCpuFrequencyController.notifyScreenEvent$default(this.this$0, true, "onScreenTurningOn", 12);
                break;
            case 4:
                OplusKeyguardCpuFrequencyController.access$applyFrequencyLimit(this.this$0, false);
                break;
            case 5:
                OplusKeyguardCpuFrequencyController.notifyScreenEvent$default(this.this$0, true, "onFinishedWakingUp", 12);
                break;
            case 6:
                OplusKeyguardCpuFrequencyController.notifyScreenEvent$default(this.this$0, false, "onStartedGoingToSleep", 8);
                break;
            default:
                OplusKeyguardCpuFrequencyController.notifyScreenEvent$default(this.this$0, true, "onStartedWakingUp", 8);
                break;
        }
    }
}
