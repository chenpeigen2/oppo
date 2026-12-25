package com.oplus.flexibletask.animation;

import android.window.TransitionInfo;
import com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusFlexibleTaskRotationController$$ExternalSyntheticLambda2 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusFlexibleTaskRotationController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return OplusFlexibleTaskRotationController.lambda$skipRotationChangeSetAlphaIfNeed$16((TransitionInfo.Change) obj2, (OplusFlexibleRotationSpringAnimation) obj);
            case 1:
                return OplusFlexibleTaskRotationController.lambda$handleBindDiedWithRelatedMixedTransition$1((OplusFlexibleRotationBaseMixedTransition) obj2, (OplusFlexibleRotationSpringAnimation) obj);
            default:
                return OplusFlexibleTaskRotationController.lambda$releaseUnUsedByFlexibleRotationAnims$7((TransitionInfo) obj2, (OplusFlexibleRotationSpringAnimation) obj);
        }
    }
}
