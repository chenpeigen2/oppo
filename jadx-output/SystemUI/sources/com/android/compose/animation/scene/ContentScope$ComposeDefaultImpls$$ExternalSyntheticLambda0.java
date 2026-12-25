package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ContentScope$ComposeDefaultImpls$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SceneTransitionLayoutState f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ SwipeSourceDetector f$3;
    public /* synthetic */ SwipeDetector f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ ContentScope f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SceneTransitionLayoutState sceneTransitionLayoutState = this.f$0;
        String str = this.f$1;
        Modifier modifier = this.f$2;
        SwipeSourceDetector swipeSourceDetector = this.f$3;
        SwipeDetector swipeDetector = this.f$4;
        Function1 function1 = this.f$5;
        ContentScope contentScope = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).intValue();
        ContentScope.ComposeDefaultImpls.NestedSceneTransitionLayout$default(sceneTransitionLayoutState, str, modifier, swipeSourceDetector, swipeDetector, function1, contentScope, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
