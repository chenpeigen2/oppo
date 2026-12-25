package kotlinx.coroutines.sync;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SemaphoreAndMutexImpl$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ SemaphoreAndMutexImpl f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        this.f$0.release();
        return Unit.INSTANCE;
    }
}
