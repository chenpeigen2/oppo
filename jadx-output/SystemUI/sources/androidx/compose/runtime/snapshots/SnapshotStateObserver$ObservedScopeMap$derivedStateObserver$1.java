package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.DerivedState;
import androidx.compose.runtime.DerivedStateObserver;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1 implements DerivedStateObserver {
    public /* synthetic */ SnapshotStateObserver.ObservedScopeMap this$0;

    @Override // androidx.compose.runtime.DerivedStateObserver
    public final void done(DerivedState derivedState) {
        SnapshotStateObserver.ObservedScopeMap observedScopeMap = this.this$0;
        observedScopeMap.deriveStateScopeCount--;
    }

    @Override // androidx.compose.runtime.DerivedStateObserver
    public final void start(DerivedState derivedState) {
        this.this$0.deriveStateScopeCount++;
    }
}
