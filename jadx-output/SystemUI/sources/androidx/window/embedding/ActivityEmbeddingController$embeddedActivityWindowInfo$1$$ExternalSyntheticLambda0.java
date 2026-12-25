package androidx.window.embedding;

import androidx.core.util.Consumer;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ActivityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ ProducerScope f$0;

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        this.f$0.mo11133trySendJP2dKIU((EmbeddedActivityWindowInfo) obj);
    }
}
