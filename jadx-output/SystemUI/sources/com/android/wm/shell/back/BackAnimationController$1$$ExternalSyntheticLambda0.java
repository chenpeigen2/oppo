package com.android.wm.shell.back;

import android.os.Bundle;
import com.android.wm.shell.back.BackAnimation;
import com.android.wm.shell.back.BackAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BackAnimationController$1$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BackAnimationController$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((BackAnimationController.AnonymousClass1) this.f$0).lambda$onResult$0((Bundle) this.f$1);
                break;
            case 1:
                ((BackAnimationController.BackAnimationImpl) this.f$0).lambda$setPilferPointerCallback$3((Runnable) this.f$1);
                break;
            default:
                ((BackAnimationController.BackAnimationImpl) this.f$0).lambda$setTopUiRequestCallback$4((BackAnimation.TopUiRequest) this.f$1);
                break;
        }
    }
}
