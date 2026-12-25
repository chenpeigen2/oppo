package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyLayoutKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ LazyLayoutItemContentFactory f$0;
    public /* synthetic */ LazyLayoutMeasurePolicy f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return this.f$1.mo543measure0kLqBqw(new LazyLayoutMeasureScopeImpl(this.f$0, (SubcomposeMeasureScope) obj), ((Constraints) obj2).value);
    }
}
