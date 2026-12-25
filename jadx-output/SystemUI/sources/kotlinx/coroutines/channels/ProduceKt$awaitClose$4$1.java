package kotlinx.coroutines.channels;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ProduceKt$awaitClose$4$1 implements Function1 {
    public /* synthetic */ CancellableContinuationImpl $cont;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CancellableContinuationImpl cancellableContinuationImpl = this.$cont;
        Unit unit = Unit.INSTANCE;
        cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(unit));
        return unit;
    }
}
