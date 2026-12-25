package com.android.systemui.qs.external;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class TileLifecycleManager$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TileLifecycleManager f$0;

    public /* synthetic */ TileLifecycleManager$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        TileLifecycleManager tileLifecycleManager = this.f$0;
        switch (i) {
            case 0:
                tileLifecycleManager.lambda$onReceive$6();
                break;
            case 1:
                tileLifecycleManager.lambda$handleDeath$5();
                break;
            case 2:
                tileLifecycleManager.lambda$flushMessagesAndUnbind$1();
                break;
            case 3:
                tileLifecycleManager.lambda$handleDeath$4();
                break;
            default:
                tileLifecycleManager.lambda$handlePendingMessages$3();
                break;
        }
    }
}
