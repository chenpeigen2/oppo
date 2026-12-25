package com.oplus.flexibletask;

import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusFlexibleRotationSpringAnimation f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$startFlexibleRotationMultiSpringAnimation$2((Runnable) this.f$1);
                break;
            case 1:
                this.f$0.lambda$startFlexibleRotationMultiSpringAnimation$1((Runnable) this.f$1);
                break;
            default:
                this.f$0.lambda$startSnapshotAlphaAnimation$3((SurfaceControl.Transaction) this.f$1);
                break;
        }
    }
}
