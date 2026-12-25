package androidx.window.embedding;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SplitController$splitInfoList$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ SplitController f$0;
    public /* synthetic */ SplitController$splitInfoList$1$$ExternalSyntheticLambda0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SplitController splitController = this.f$0;
        splitController.embeddingBackend.removeSplitListenerForActivity(this.f$1);
        return Unit.INSTANCE;
    }
}
