package com.oplus.transition;

import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ShellContinuousTransitionController$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ShellContinuousTransitionController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return ShellContinuousTransitionController.lambda$isChangeInTransition$1((TransitionInfo.Change) obj2, (TransitionInfo.Change) obj);
            default:
                return ShellContinuousTransitionController.lambda$showOpenTaskInFinishIfNeeded$0((WindowContainerToken) obj2, (TransitionInfo.Change) obj);
        }
    }
}
