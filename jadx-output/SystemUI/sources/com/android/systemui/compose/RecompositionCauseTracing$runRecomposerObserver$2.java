package com.android.systemui.compose;

import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.RecomposerInfo;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecompositionCauseTracing$runRecomposerObserver$2 implements FlowCollector {
    public /* synthetic */ RecompositionCauseTracing this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        RecompositionCauseTracing recompositionCauseTracing = this.this$0;
        for (RecomposerInfo recomposerInfo : (Set) obj) {
            if (!recompositionCauseTracing.observers.containsKey(recomposerInfo)) {
                Recomposer.RecomposerInfoImpl recomposerInfoImpl = (Recomposer.RecomposerInfoImpl) recomposerInfo;
                recompositionCauseTracing.observers.put(recomposerInfoImpl, recomposerInfoImpl.observe(recompositionCauseTracing.observer));
            }
        }
        return Unit.INSTANCE;
    }
}
