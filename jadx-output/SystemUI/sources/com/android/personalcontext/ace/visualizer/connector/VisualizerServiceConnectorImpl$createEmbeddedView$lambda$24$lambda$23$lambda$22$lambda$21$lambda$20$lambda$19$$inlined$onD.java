package com.android.personalcontext.ace.visualizer.connector;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VisualizerServiceConnectorImpl$createEmbeddedView$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ MutableState $currentInfo$delegate$inlined;
    public /* synthetic */ SaveableStateRegistry $saveableStateRegistry$inlined;
    public /* synthetic */ VisualizerServiceConnectorImpl this$0;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.this$0.savedComposeStates.put(((IInsightSurfaceClientInfo) this.$currentInfo$delegate$inlined.getValue()).getId(), this.$saveableStateRegistry$inlined.performSave());
    }
}
