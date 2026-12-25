package com.android.wm.shell.onehanded;

import com.android.wm.shell.onehanded.OneHandedController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OneHandedController$OneHandedImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OneHandedController.OneHandedImpl f$0;

    public /* synthetic */ OneHandedController$OneHandedImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        OneHandedController.OneHandedImpl oneHandedImpl = this.f$0;
        switch (i) {
            case 0:
                oneHandedImpl.lambda$startOneHanded$0();
                break;
            default:
                oneHandedImpl.lambda$stopOneHanded$1();
                break;
        }
    }
}
