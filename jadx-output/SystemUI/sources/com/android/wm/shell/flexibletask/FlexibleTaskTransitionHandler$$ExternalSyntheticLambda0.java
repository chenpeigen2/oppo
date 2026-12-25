package com.android.wm.shell.flexibletask;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.android.wm.shell.transition.Transitions;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ FlexibleTaskTransitionHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((Transitions.TransitionFinishCallback) obj).onTransitionFinished(null);
                break;
            case 1:
                ((Animator) obj).cancel();
                break;
            case 2:
                FlexibleTaskTransitionHandler.lambda$performAnimation$2((ArrayList) obj);
                break;
            default:
                ((ValueAnimator) obj).end();
                break;
        }
    }
}
