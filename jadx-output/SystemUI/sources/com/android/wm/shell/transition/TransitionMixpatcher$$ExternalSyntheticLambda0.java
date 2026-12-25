package com.android.wm.shell.transition;

import android.window.WindowContainerToken;
import com.android.wm.shell.transition.TransitionMixpatcher;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TransitionMixpatcher$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ TransitionMixpatcher$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return TransitionMixpatcher.lambda$onFinish$6((ITransitionAnimation) obj2, (TransitionMixpatcher.AnimatingContainer) obj);
            default:
                return ((TransitionMixpatcher) obj2).lambda$dispatch$0((WindowContainerToken) obj);
        }
    }
}
