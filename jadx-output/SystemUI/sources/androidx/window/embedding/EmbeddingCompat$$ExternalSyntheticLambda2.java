package androidx.window.embedding;

import androidx.window.embedding.EmbeddingInterfaceCompat;
import androidx.window.reflection.Consumer2;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EmbeddingCompat$$ExternalSyntheticLambda2 implements Consumer2 {
    public /* synthetic */ EmbeddingInterfaceCompat.EmbeddingCallbackInterface f$0;
    public /* synthetic */ EmbeddingCompat f$1;

    @Override // androidx.window.reflection.Consumer2
    public final void accept(Object obj) {
        this.f$0.onSplitInfoChanged(this.f$1.adapter.translate((List<? extends androidx.window.extensions.embedding.SplitInfo>) obj));
    }
}
