package com.android.systemui.animation;

import com.android.systemui.animation.TransitionAnimator;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AnimatedDialog$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ AnimatedDialog$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return AnimatedDialog.$r8$lambda$5mle9JNgdu9gh5M7pdiVOJytf1s((AnimatedDialog) obj);
            case 1:
                return AnimatedDialog.$r8$lambda$tmPukjOuEzBa0ZCJQ2BHDM3tUZc((AnimatedDialog) obj);
            default:
                return ((TransitionAnimator.Controller) obj).createAnimatorState();
        }
    }
}
