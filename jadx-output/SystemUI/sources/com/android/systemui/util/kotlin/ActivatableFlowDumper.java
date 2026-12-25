package com.android.systemui.util.kotlin;

import android.util.IndentingPrintWriter;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ActivatableFlowDumper extends FlowDumper {
    Object activateFlowDumper(Continuation continuation);

    @Override // com.android.systemui.util.kotlin.FlowDumper
    /* synthetic */ void dumpFlows(IndentingPrintWriter indentingPrintWriter);

    @Override // com.android.systemui.util.kotlin.FlowDumper
    /* synthetic */ SharedFlow dumpReplayCache(SharedFlow sharedFlow, String str);

    @Override // com.android.systemui.util.kotlin.FlowDumper
    /* synthetic */ StateFlow dumpValue(StateFlow stateFlow, String str);

    @Override // com.android.systemui.util.kotlin.FlowDumper
    /* synthetic */ Flow dumpWhileCollecting(Flow flow, String str);
}
