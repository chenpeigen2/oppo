package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.selects.SelectClause1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ReceiveChannel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.channels.ReceiveChannel$receiveOrNull$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1<E> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReceiveChannel.receiveOrNull$suspendImpl(ReceiveChannel.this, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object receiveOrNull$suspendImpl(kotlinx.coroutines.channels.ReceiveChannel r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r0 = r5 instanceof kotlinx.coroutines.channels.ReceiveChannel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            kotlinx.coroutines.channels.ReceiveChannel$receiveOrNull$1 r0 = (kotlinx.coroutines.channels.ReceiveChannel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.channels.ReceiveChannel$receiveOrNull$1 r0 = new kotlinx.coroutines.channels.ReceiveChannel$receiveOrNull$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.L$0
            kotlinx.coroutines.channels.ReceiveChannel r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.channels.ChannelResult r5 = (kotlinx.coroutines.channels.ChannelResult) r5
            java.lang.Object r4 = r5.m11143unboximpl()
            goto L4c
        L33:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L3a:
            kotlin.ResultKt.throwOnFailure(r5)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r4 = r4.mo11130receiveCatchingJP2dKIU(r0)
            if (r4 != r1) goto L4c
            return r1
        L4c:
            java.lang.Object r4 = kotlinx.coroutines.channels.ChannelResult.m11141getOrNullimpl(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ReceiveChannel.receiveOrNull$suspendImpl(kotlinx.coroutines.channels.ReceiveChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    void cancel(CancellationException cancellationException);

    SelectClause1 getOnReceive();

    SelectClause1 getOnReceiveCatching();

    default SelectClause1 getOnReceiveOrNull() {
        return ((BufferedChannel) this).getOnReceiveOrNull();
    }

    ChannelIterator iterator();

    @Deprecated
    default Object poll() throws Throwable {
        Object objMo11132tryReceivePtdJZtk = mo11132tryReceivePtdJZtk();
        boolean z = objMo11132tryReceivePtdJZtk instanceof ChannelResult.Failed;
        if (z) {
            Throwable thM11140exceptionOrNullimpl = ChannelResult.m11140exceptionOrNullimpl(objMo11132tryReceivePtdJZtk);
            if (thM11140exceptionOrNullimpl == null) {
                return null;
            }
            throw StackTraceRecoveryKt.recoverStackTrace(thM11140exceptionOrNullimpl);
        }
        if (!z) {
            return objMo11132tryReceivePtdJZtk;
        }
        if (!(objMo11132tryReceivePtdJZtk instanceof ChannelResult.Closed)) {
            Path$$ExternalSyntheticBUOutline0.m$1("Trying to call 'getOrThrow' on a failed result of a non-closed channel");
            return null;
        }
        Throwable th = ((ChannelResult.Closed) objMo11132tryReceivePtdJZtk).cause;
        if (th != null) {
            throw th;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Trying to call 'getOrThrow' on a channel closed without a cause");
        return null;
    }

    Object receive(Continuation continuation);

    /* renamed from: receiveCatching-JP2dKIU */
    Object mo11130receiveCatchingJP2dKIU(Continuation continuation);

    @Deprecated
    default Object receiveOrNull(Continuation continuation) {
        return receiveOrNull$suspendImpl(this, continuation);
    }

    /* renamed from: tryReceive-PtdJZtk */
    Object mo11132tryReceivePtdJZtk();
}
