package androidx.compose.ui.platform;

import androidx.lifecycle.Lifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class WrappedComposition$setContent$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ WrappedComposition f$0;
    public /* synthetic */ Lifecycle f$1;

    @Override // java.lang.Runnable
    public final void run() {
        WrappedComposition wrappedComposition = this.f$0;
        Lifecycle lifecycle = this.f$1;
        if (wrappedComposition.disposed) {
            return;
        }
        wrappedComposition.addedToLifecycle = lifecycle;
        lifecycle.addObserver(wrappedComposition);
    }
}
