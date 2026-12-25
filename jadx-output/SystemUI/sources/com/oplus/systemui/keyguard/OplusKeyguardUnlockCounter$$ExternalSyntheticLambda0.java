package com.oplus.systemui.keyguard;

import com.oplus.systemui.keyguard.OplusKeyguardUnlockCounter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusKeyguardUnlockCounter$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusKeyguardUnlockCounter$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((OplusKeyguardUnlockCounter) obj).startSchedule();
                break;
            case 1:
                ((OplusKeyguardUnlockCounter) obj).lambda$new$0();
                break;
            case 2:
                ((OplusKeyguardUnlockCounter) obj).lambda$notifyUnlockCounter$1();
                break;
            default:
                ((OplusKeyguardUnlockCounter.AnonymousClass1) obj).this$0.stopSchedule();
                break;
        }
    }
}
