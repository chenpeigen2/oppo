package com.android.compose.animation.scene;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class TransitionDslImplKt {
    public static final SceneTransitions transitionsImpl(Function1 function1) {
        SceneTransitionsBuilderImpl sceneTransitionsBuilderImpl = new SceneTransitionsBuilderImpl();
        function1.invoke(sceneTransitionsBuilderImpl);
        return new SceneTransitions(sceneTransitionsBuilderImpl.getDefaultTransitionSpec(), sceneTransitionsBuilderImpl.getTransitionSpecs(), sceneTransitionsBuilderImpl.getInterruptionHandler());
    }
}
