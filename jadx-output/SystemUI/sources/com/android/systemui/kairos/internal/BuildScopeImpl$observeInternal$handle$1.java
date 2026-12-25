package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.Maybe;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BuildScopeImpl$observeInternal$handle$1 implements DisposableHandle {
    public /* synthetic */ AtomicReference $subRef;
    public /* synthetic */ BuildScopeImpl this$0;

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        Maybe maybe = (Maybe) this.$subRef.getAndSet(new Maybe(Maybe.Companion.m5872getAbsentf9iE5qs()));
        if (maybe != null) {
            BuildScopeImpl buildScopeImpl = this.this$0;
            Object objM5871unboximpl = maybe.m5871unboximpl();
            if (objM5871unboximpl != Maybe.MissingValue.INSTANCE) {
                Network network = buildScopeImpl.getNetwork();
                BuildScopeImpl$$ExternalSyntheticLambda13 buildScopeImpl$$ExternalSyntheticLambda13 = new BuildScopeImpl$$ExternalSyntheticLambda13(1);
                buildScopeImpl$$ExternalSyntheticLambda13.f$0 = (Output) objM5871unboximpl;
                VarHandle.storeStoreFence();
                network.transaction("observeEffect cancelled", buildScopeImpl$$ExternalSyntheticLambda13);
            }
        }
    }
}
