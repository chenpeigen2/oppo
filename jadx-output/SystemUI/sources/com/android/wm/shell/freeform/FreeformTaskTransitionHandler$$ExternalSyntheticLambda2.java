package com.android.wm.shell.freeform;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.android.wm.shell.freeform.FreeformTaskTransitionHandler;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FreeformTaskTransitionHandler$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ArrayList f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Runnable f$2;

    public /* synthetic */ FreeformTaskTransitionHandler$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                FreeformTaskTransitionHandler.lambda$startMinimizeTransition$4(this.f$0, (Animator) this.f$1, this.f$2);
                break;
            default:
                FreeformTaskTransitionHandler.AnonymousClass1.lambda$onAnimationEnd$0(this.f$0, (ValueAnimator) this.f$1, this.f$2);
                break;
        }
    }
}
