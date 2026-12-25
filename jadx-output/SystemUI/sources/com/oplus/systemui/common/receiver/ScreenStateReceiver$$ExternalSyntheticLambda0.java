package com.oplus.systemui.common.receiver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScreenStateReceiver$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenStateReceiver f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ScreenStateReceiver screenStateReceiver = this.f$0;
        switch (i) {
            case 0:
                screenStateReceiver.notifyScreenOff(true);
                break;
            default:
                screenStateReceiver.notifyScreenOff(false);
                break;
        }
    }
}
