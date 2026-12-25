package com.android.systemui.qs.pipeline.domain.interactor;

import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AutoAddInteractor$collectAutoAddSignalsForUser$3 implements FlowCollector {
    public /* synthetic */ StateFlow $previouslyAdded;
    public /* synthetic */ int $userId;
    public /* synthetic */ AutoAddInteractor this$0;

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0110, code lost:
    
        if (r10.markTileAdded(r0, r8, r2) != r3) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x017f, code lost:
    
        if (r8.unmarkTileAdded(r0, r10, r2) != r3) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01ac, code lost:
    
        if (r8.unmarkTileAdded(r0, r10, r2) == r3) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01d9, code lost:
    
        if (r8.markTileAdded(r0, r10, r2) == r3) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(com.android.systemui.qs.pipeline.domain.model.AutoAddSignal r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$collectAutoAddSignalsForUser$3.emit(com.android.systemui.qs.pipeline.domain.model.AutoAddSignal, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
