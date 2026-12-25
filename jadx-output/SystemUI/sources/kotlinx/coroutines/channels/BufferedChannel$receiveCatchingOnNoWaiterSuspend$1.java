package kotlinx.coroutines.channels;

import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BufferedChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(BufferedChannel bufferedChannel, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = bufferedChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        BufferedChannel bufferedChannel = this.this$0;
        int i = BufferedChannel.$r8$clinit;
        Object objM11131receiveCatchingOnNoWaiterSuspendGKJJFZk = bufferedChannel.m11131receiveCatchingOnNoWaiterSuspendGKJJFZk(null, 0, 0L, this);
        return objM11131receiveCatchingOnNoWaiterSuspendGKJJFZk == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM11131receiveCatchingOnNoWaiterSuspendGKJJFZk : new ChannelResult(objM11131receiveCatchingOnNoWaiterSuspendGKJJFZk);
    }
}
