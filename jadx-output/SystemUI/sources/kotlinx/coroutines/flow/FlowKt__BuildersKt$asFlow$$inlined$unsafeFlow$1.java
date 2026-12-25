package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_asFlow$inlined;

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Object objEmit = flowCollector.emit(((Function0) this.$this_asFlow$inlined).invoke(), continuation);
                if (objEmit != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Object objEmit2 = flowCollector.emit(this.$this_asFlow$inlined, continuation);
                if (objEmit2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
