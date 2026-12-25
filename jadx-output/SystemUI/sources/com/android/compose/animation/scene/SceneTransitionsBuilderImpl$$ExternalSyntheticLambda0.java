package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SceneTransitionsBuilderImpl f$0;
    public /* synthetic */ Function1 f$1;

    public /* synthetic */ SceneTransitionsBuilderImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Function1 function1 = this.f$1;
        TransitionState.Transition transition = (TransitionState.Transition) obj;
        switch (i) {
        }
        return SceneTransitionsBuilderImpl.transformationSpec(transition, function1);
    }
}
