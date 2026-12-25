package com.android.wm.shell.back;

import com.android.wm.shell.back.BackAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BackAnimationController.BackAnimationImpl f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ BackAnimationController$BackAnimationImpl$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$setTriggerBack$1(this.f$1);
                break;
            default:
                this.f$0.lambda$setOpenSmartSideBarState$5(this.f$1);
                break;
        }
    }
}
