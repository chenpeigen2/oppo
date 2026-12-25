package androidx.compose.animation.core;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransitionKt$animateValue$targetValue$1$1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Transition $this_animateValue;

    public /* synthetic */ TransitionKt$animateValue$targetValue$1$1(Transition transition, int i) {
        this.$r8$classId = i;
        this.$this_animateValue = transition;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Transition transition = this.$this_animateValue;
        switch (i) {
            case 0:
                return transition.getTargetState();
            default:
                return transition.getSegment();
        }
    }
}
