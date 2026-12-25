package androidx.activity;

import androidx.lifecycle.Lifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OnBackPressedDispatcher$$ExternalSyntheticLambda1 implements AutoCloseable {
    public /* synthetic */ Lifecycle f$0;
    public /* synthetic */ OnBackPressedDispatcher$addCallback$observer$1 f$1;

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f$0.removeObserver(this.f$1);
    }
}
