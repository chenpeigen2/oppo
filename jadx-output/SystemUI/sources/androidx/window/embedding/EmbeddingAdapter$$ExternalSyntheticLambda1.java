package androidx.window.embedding;

import androidx.window.embedding.EmbeddingAdapter;
import androidx.window.reflection.JFunction2;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EmbeddingAdapter$$ExternalSyntheticLambda1 implements JFunction2 {
    public /* synthetic */ EmbeddingAdapter f$0;
    public /* synthetic */ Function1 f$1;

    @Override // androidx.window.reflection.JFunction2
    public final Object apply(Object obj) {
        EmbeddingAdapter embeddingAdapter = this.f$0;
        Function1 function1 = this.f$1;
        EmbeddingAdapter.Companion companion = EmbeddingAdapter.Companion;
        return embeddingAdapter.translateSplitAttributes((SplitAttributes) function1.invoke(embeddingAdapter.translate((androidx.window.extensions.embedding.SplitAttributesCalculatorParams) obj)));
    }
}
