package androidx.compose.runtime;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GapComposer$derivedStateObserver$1 implements DerivedStateObserver {
    public /* synthetic */ GapComposer this$0;

    @Override // androidx.compose.runtime.DerivedStateObserver
    public final void done(DerivedState derivedState) {
        GapComposer gapComposer = this.this$0;
        gapComposer.childrenComposing--;
    }

    @Override // androidx.compose.runtime.DerivedStateObserver
    public final void start(DerivedState derivedState) {
        this.this$0.childrenComposing++;
    }
}
