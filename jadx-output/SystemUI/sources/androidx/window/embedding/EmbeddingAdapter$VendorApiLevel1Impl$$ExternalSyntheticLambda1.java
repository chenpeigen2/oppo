package androidx.window.embedding;

import android.content.Context;
import android.view.WindowMetrics;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ SplitRule f$0;
    public /* synthetic */ Context f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.f$0.checkParentMetrics$window(this.f$1, (WindowMetrics) obj));
    }
}
