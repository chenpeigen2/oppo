package androidx.window.embedding;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ActivityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ ActivityEmbeddingController f$0;
    public /* synthetic */ ActivityEmbeddingController$embeddedActivityWindowInfo$1$$ExternalSyntheticLambda0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ActivityEmbeddingController activityEmbeddingController = this.f$0;
        activityEmbeddingController.backend.removeEmbeddedActivityWindowInfoCallbackForActivity(this.f$1);
        return Unit.INSTANCE;
    }
}
