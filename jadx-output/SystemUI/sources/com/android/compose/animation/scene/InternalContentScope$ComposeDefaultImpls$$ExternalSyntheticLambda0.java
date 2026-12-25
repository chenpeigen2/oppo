package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.InternalContentScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class InternalContentScope$ComposeDefaultImpls$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SceneTransitionLayoutState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ SwipeSourceDetector f$4;
    public /* synthetic */ SwipeDetector f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ InternalContentScope f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SceneTransitionLayoutState sceneTransitionLayoutState = this.f$0;
        Modifier modifier = this.f$1;
        Function1 function1 = this.f$2;
        String str = this.f$3;
        SwipeSourceDetector swipeSourceDetector = this.f$4;
        SwipeDetector swipeDetector = this.f$5;
        Function1 function12 = this.f$6;
        InternalContentScope internalContentScope = this.f$7;
        int i = this.f$8;
        int i2 = this.f$9;
        ((Integer) obj2).intValue();
        InternalContentScope.ComposeDefaultImpls.NestedSceneTransitionLayoutForTesting$default(sceneTransitionLayoutState, modifier, function1, str, swipeSourceDetector, swipeDetector, function12, internalContentScope, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
