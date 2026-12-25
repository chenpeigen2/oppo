package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SnapshotMutableFloatStateImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SnapshotMutableFloatStateImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.setFloatValue(((Float) obj).floatValue());
        return Unit.INSTANCE;
    }
}
