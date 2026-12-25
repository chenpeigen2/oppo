package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LookaheadScope;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SceneTransitionLayoutKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ SceneTransitionLayoutState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ boolean f$10;
    public /* synthetic */ String f$11;
    public /* synthetic */ Function1 f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ SceneTransitions f$2;
    public /* synthetic */ SwipeSourceDetector f$3;
    public /* synthetic */ SwipeDetector f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ Map f$7;
    public /* synthetic */ List f$8;
    public /* synthetic */ LookaheadScope f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SceneTransitionLayoutState sceneTransitionLayoutState = this.f$0;
        Modifier modifier = this.f$1;
        SceneTransitions sceneTransitions = this.f$2;
        SwipeSourceDetector swipeSourceDetector = this.f$3;
        SwipeDetector swipeDetector = this.f$4;
        float f = this.f$5;
        Function1 function1 = this.f$6;
        Map map = this.f$7;
        List list = this.f$8;
        LookaheadScope lookaheadScope = this.f$9;
        boolean z = this.f$10;
        String str = this.f$11;
        Function1 function12 = this.f$12;
        int i = this.f$13;
        int i2 = this.f$14;
        int i3 = this.f$15;
        ((Integer) obj2).intValue();
        SceneTransitionLayoutKt.SceneTransitionLayoutForTesting(sceneTransitionLayoutState, modifier, sceneTransitions, swipeSourceDetector, swipeDetector, f, function1, map, list, lookaheadScope, z, str, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
