package com.oplus.flexibletask.animation;

import com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OplusFlexibleTaskRotationController$$ExternalSyntheticLambda6 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusFlexibleTaskRotationController$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation = (OplusFlexibleRotationSpringAnimation) obj;
        switch (this.$r8$classId) {
            case 0:
                return OplusFlexibleTaskRotationController.lambda$hasNoFinishingFlexibleRotationAnim$5(oplusFlexibleRotationSpringAnimation);
            default:
                return oplusFlexibleRotationSpringAnimation.isFirstStageChangeAnimRunning();
        }
    }
}
