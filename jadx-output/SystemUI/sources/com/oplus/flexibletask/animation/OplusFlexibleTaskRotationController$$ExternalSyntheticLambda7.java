package com.oplus.flexibletask.animation;

import com.oplus.flexibletask.animation.OplusFlexibleTaskRotationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OplusFlexibleTaskRotationController$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusFlexibleTaskRotationController$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((OplusFlexibleTaskRotationController) obj).lambda$buildAnimation$9();
                break;
            default:
                ((OplusFlexibleTaskRotationController.AnimSpeedSettingsChangeObserver) obj).lambda$onChange$0();
                break;
        }
    }
}
