package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PredictiveBackHandlerKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SceneTransitionLayoutImpl f$0;
    public /* synthetic */ UserActionResult f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$0;
        UserActionResult userActionResult = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).intValue();
        PredictiveBackHandlerKt.PredictiveBackHandler(sceneTransitionLayoutImpl, userActionResult, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
