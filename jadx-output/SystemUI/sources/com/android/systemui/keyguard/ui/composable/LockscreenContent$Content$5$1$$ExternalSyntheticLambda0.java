package com.android.systemui.keyguard.ui.composable;

import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenContent$Content$5$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TransitionState.Transition f$0;
    public /* synthetic */ ContentScope f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TransitionState.Transition transition = this.f$0;
        return Boolean.valueOf((Intrinsics.areEqual(transition, this.f$1.getLayoutState().getCurrentTransition()) && transition.isUserInputOngoing()) ? false : true);
    }
}
