package com.android.systemui.animation;

import com.android.systemui.animation.TransitionAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AnimatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TransitionAnimator.Controller f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ TransitionAnimator.Controller f$2;
    public /* synthetic */ Function0 f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TransitionAnimator.Controller controller = this.f$0;
        boolean z = this.f$1;
        TransitionAnimator.Controller controller2 = this.f$2;
        Function0 function0 = this.f$3;
        controller.onTransitionAnimationEnd(z);
        controller2.onTransitionAnimationEnd(z);
        function0.invoke();
        return Unit.INSTANCE;
    }
}
