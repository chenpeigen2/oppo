package androidx.datastore.core;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DataStoreInMemoryCache {
    private final MutableStateFlow cachedValue = StateFlowKt.MutableStateFlow(UnInitialized.INSTANCE);

    private static /* synthetic */ void getCachedValue$annotations() {
    }

    public final State getCurrentState() {
        return (State) this.cachedValue.getValue();
    }

    public final Flow getFlow() {
        return this.cachedValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.datastore.core.State tryUpdate(androidx.datastore.core.State r5) {
        /*
            r4 = this;
            kotlinx.coroutines.flow.MutableStateFlow r4 = r4.cachedValue
        L2:
            java.lang.Object r0 = r4.getValue()
            r1 = r0
            androidx.datastore.core.State r1 = (androidx.datastore.core.State) r1
            boolean r2 = r1 instanceof androidx.datastore.core.ReadException
            if (r2 != 0) goto L3c
            androidx.datastore.core.UnInitialized r2 = androidx.datastore.core.UnInitialized.INSTANCE
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 == 0) goto L16
            goto L3c
        L16:
            boolean r2 = r1 instanceof androidx.datastore.core.Data
            if (r2 == 0) goto L28
            int r2 = r5.getVersion()
            r3 = r1
            androidx.datastore.core.Data r3 = (androidx.datastore.core.Data) r3
            int r3 = r3.getVersion()
            if (r2 <= r3) goto L3d
            goto L3c
        L28:
            boolean r2 = r1 instanceof androidx.datastore.core.Final
            if (r2 == 0) goto L2d
            goto L3d
        L2d:
            boolean r4 = r1 instanceof androidx.datastore.core.NoValueDataState
            r5 = 0
            if (r4 == 0) goto L38
            java.lang.String r4 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r5
        L38:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r5
        L3c:
            r1 = r5
        L3d:
            r2 = r4
            kotlinx.coroutines.flow.StateFlowImpl r2 = (kotlinx.coroutines.flow.StateFlowImpl) r2
            boolean r0 = r2.compareAndSet(r0, r1)
            if (r0 == 0) goto L2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreInMemoryCache.tryUpdate(androidx.datastore.core.State):androidx.datastore.core.State");
    }
}
