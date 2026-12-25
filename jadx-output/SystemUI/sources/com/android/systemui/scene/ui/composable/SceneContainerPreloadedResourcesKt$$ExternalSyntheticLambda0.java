package com.android.systemui.scene.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SceneContainerPreloadedResourcesKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2 = this.f$0;
        int i = this.f$1;
        ((Integer) obj2).intValue();
        SceneContainerPreloadedResourcesKt.WithSceneContainerPreloadedResources(function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
