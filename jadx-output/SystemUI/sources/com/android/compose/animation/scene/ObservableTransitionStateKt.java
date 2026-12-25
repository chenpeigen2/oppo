package com.android.compose.animation.scene;

import androidx.compose.runtime.SnapshotStateKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ObservableTransitionStateKt {
    public static final Flow observableTransitionState(SceneTransitionLayoutState sceneTransitionLayoutState) {
        ObservableTransitionStateKt$$ExternalSyntheticLambda1 observableTransitionStateKt$$ExternalSyntheticLambda1 = new ObservableTransitionStateKt$$ExternalSyntheticLambda1(5);
        observableTransitionStateKt$$ExternalSyntheticLambda1.f$0 = sceneTransitionLayoutState;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda1));
    }
}
