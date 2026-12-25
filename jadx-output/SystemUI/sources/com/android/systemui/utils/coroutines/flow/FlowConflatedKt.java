package com.android.systemui.utils.coroutines.flow;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class FlowConflatedKt {
    public static final <T> Flow conflatedCallbackFlow(Function2 function2) {
        return FlowKt.conflate(FlowKt.callbackFlow(function2));
    }

    public static final <T> Flow conflatedChannelFlow(Function2 function2) {
        return FlowKt.conflate(FlowKt.channelFlow(function2));
    }
}
