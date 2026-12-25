package androidx.window.embedding;

import androidx.window.embedding.ExtensionEmbeddingBackend;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExtensionEmbeddingBackend$SplitListenerWrapper$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ExtensionEmbeddingBackend.SplitListenerWrapper f$0;
    public /* synthetic */ List f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.callback.accept(this.f$1);
    }
}
