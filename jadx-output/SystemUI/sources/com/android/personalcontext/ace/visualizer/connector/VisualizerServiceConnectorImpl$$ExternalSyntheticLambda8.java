package com.android.personalcontext.ace.visualizer.connector;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class VisualizerServiceConnectorImpl$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ VisualizerServiceConnectorImpl f$0;
    public /* synthetic */ SaveableStateRegistry f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VisualizerServiceConnectorImpl visualizerServiceConnectorImpl = this.f$0;
        SaveableStateRegistry saveableStateRegistry = this.f$1;
        MutableState mutableState = this.f$2;
        VisualizerServiceConnectorImpl$createEmbeddedView$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$$inlined$onDispose$1 visualizerServiceConnectorImpl$createEmbeddedView$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$$inlined$onDispose$1 = new VisualizerServiceConnectorImpl$createEmbeddedView$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$$inlined$onDispose$1();
        visualizerServiceConnectorImpl$createEmbeddedView$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$$inlined$onDispose$1.this$0 = visualizerServiceConnectorImpl;
        visualizerServiceConnectorImpl$createEmbeddedView$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$$inlined$onDispose$1.$saveableStateRegistry$inlined = saveableStateRegistry;
        visualizerServiceConnectorImpl$createEmbeddedView$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$$inlined$onDispose$1.$currentInfo$delegate$inlined = mutableState;
        VarHandle.storeStoreFence();
        return visualizerServiceConnectorImpl$createEmbeddedView$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$$inlined$onDispose$1;
    }
}
