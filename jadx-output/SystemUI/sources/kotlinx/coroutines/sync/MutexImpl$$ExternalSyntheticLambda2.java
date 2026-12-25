package kotlinx.coroutines.sync;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.sync.MutexImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class MutexImpl$$ExternalSyntheticLambda2 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutexImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MutexImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.unlock(this.f$1);
                break;
            default:
                MutexImpl mutexImpl = this.f$0;
                MutexImpl.CancellableContinuationWithOwner cancellableContinuationWithOwner = (MutexImpl.CancellableContinuationWithOwner) this.f$1;
                mutexImpl.owner.setValue(cancellableContinuationWithOwner.owner);
                mutexImpl.unlock(cancellableContinuationWithOwner.owner);
                break;
        }
        return Unit.INSTANCE;
    }
}
