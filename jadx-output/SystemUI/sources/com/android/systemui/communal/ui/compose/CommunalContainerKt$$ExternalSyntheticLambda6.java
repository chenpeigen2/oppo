package com.android.systemui.communal.ui.compose;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.systemui.communal.shared.model.CommunalSceneDataSourceDelegator;
import com.android.systemui.scene.ui.composable.SceneTransitionLayoutDataSource;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ MutableSceneTransitionLayoutState f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ CommunalSceneDataSourceDelegator f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        CommunalSceneDataSourceDelegator communalSceneDataSourceDelegator = this.f$2;
        communalSceneDataSourceDelegator.setDelegate(new SceneTransitionLayoutDataSource(mutableSceneTransitionLayoutState, coroutineScope));
        CommunalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1 communalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1 = new CommunalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1(0);
        communalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1.$dataSourceDelegator$inlined = communalSceneDataSourceDelegator;
        VarHandle.storeStoreFence();
        return communalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1;
    }
}
