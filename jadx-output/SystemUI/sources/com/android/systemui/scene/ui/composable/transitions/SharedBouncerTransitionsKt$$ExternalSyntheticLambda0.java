package com.android.systemui.scene.ui.composable.transitions;

import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.scene.ui.viewmodel.ToBouncerTransitionViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SharedBouncerTransitionsKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ToBouncerTransitionViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ToBouncerTransitionKt.toBouncerTransition((TransitionBuilder) obj, this.f$0);
        return Unit.INSTANCE;
    }
}
