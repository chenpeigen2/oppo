package com.android.compose.animation.scene;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SceneTransitionsBuilder {
    static /* synthetic */ void from$default(SceneTransitionsBuilder sceneTransitionsBuilder, ContentKey contentKey, ContentKey contentKey2, TransitionKey transitionKey, Integer num, String str, Function1 function1, Function1 function12, int i) {
        if ((i & 2) != 0) {
            contentKey2 = null;
        }
        if ((i & 4) != 0) {
            transitionKey = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        if ((i & 32) != 0) {
            function1 = null;
        }
        ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).from(contentKey, contentKey2, transitionKey, num, str, function1, null, function12);
    }

    /* renamed from: default, reason: not valid java name */
    void mo4906default(Function1 function1, Function1 function12);

    void from(ContentKey contentKey, ContentKey contentKey2, TransitionKey transitionKey, Integer num, String str, Function1 function1, Function1 function12, Function1 function13);

    InterruptionHandler getInterruptionHandler();

    void setInterruptionHandler(InterruptionHandler interruptionHandler);

    void to(ContentKey contentKey, TransitionKey transitionKey, Integer num, String str, Function1 function1, Function1 function12, Function1 function13);
}
