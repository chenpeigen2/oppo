package kotlinx.coroutines.sync;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MutexImpl$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ MutexImpl f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MutexImpl mutexImpl = this.f$0;
        MutexImpl$$ExternalSyntheticLambda2 mutexImpl$$ExternalSyntheticLambda2 = new MutexImpl$$ExternalSyntheticLambda2(0);
        mutexImpl$$ExternalSyntheticLambda2.f$0 = mutexImpl;
        mutexImpl$$ExternalSyntheticLambda2.f$1 = obj2;
        VarHandle.storeStoreFence();
        return mutexImpl$$ExternalSyntheticLambda2;
    }
}
