package com.android.systemui.keyguard.ui;

import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ KeyguardTransitionAnimationFlow f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Ref$BooleanRef ref$BooleanRef = this.f$0;
        KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow = this.f$1;
        Function0 function0 = this.f$2;
        ref$BooleanRef.element = ((Boolean) ((ShadeInteractor) keyguardTransitionAnimationFlow.shadeInteractor.get()).isAnyFullyExpanded().getValue()).booleanValue();
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
