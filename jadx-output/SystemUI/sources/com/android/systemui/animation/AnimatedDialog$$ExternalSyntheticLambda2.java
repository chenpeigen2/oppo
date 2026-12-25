package com.android.systemui.animation;

import com.android.systemui.animation.DialogTransitionAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AnimatedDialog$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AnimatedDialog f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ AnimatedDialog$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                AnimatedDialog animatedDialog = this.f$0;
                DialogTransitionAnimator.Controller controller = (DialogTransitionAnimator.Controller) this.f$1;
                animatedDialog.isSourceDrawnInDialog = true;
                animatedDialog.maybeStartLaunchAnimation(controller);
                return Unit.INSTANCE;
            case 1:
                return AnimatedDialog.$r8$lambda$i_5QMz9c92yexueRnplIc2LIofc(this.f$0, (DialogTransitionAnimator.Controller) this.f$1);
            default:
                return AnimatedDialog.$r8$lambda$jSWaGmVJOw76mUhrszsckCb0dqY((AnimatedDialog$$ExternalSyntheticLambda1) this.f$1, this.f$0);
        }
    }
}
