package com.oplus.transition;

import android.view.animation.Animation;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ShellContinuousTransitionUtils$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Animation f$0;

    public /* synthetic */ ShellContinuousTransitionUtils$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Animation animation = this.f$0;
        Class cls = (Class) obj;
        switch (i) {
            case 0:
                return ShellContinuousTransitionUtils.lambda$checkHasXTranslateOnly$1(animation, cls);
            default:
                return ShellContinuousTransitionUtils.lambda$checkHasXTranslateOnly$2(animation, cls);
        }
    }
}
