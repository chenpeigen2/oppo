package com.android.compose.animation.scene;

import androidx.compose.material3.MotionScheme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class HoistedSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ HoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$delegate$1$1 f$0;
    public /* synthetic */ SceneTransitions f$1;
    public /* synthetic */ MotionScheme f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$delegate$1$1 hoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$delegate$1$1 = this.f$0;
        SceneTransitions sceneTransitions = this.f$1;
        MotionScheme motionScheme = this.f$2;
        hoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$delegate$1$1.setTransitions(sceneTransitions);
        hoistedSceneTransitionLayoutStateImpl$rememberUiBoundState$delegate$1$1.setMotionScheme(motionScheme);
        return Unit.INSTANCE;
    }
}
