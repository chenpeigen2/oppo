package com.android.compose.animation.scene.mechanics;

import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.mechanics.MotionValue;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TransitionScopedMechanicsAdapter$update$4$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ TransitionState.Transition f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf((this.f$0.isProgressStable() && ((MotionValue) obj).isStable()) ? false : true);
    }
}
