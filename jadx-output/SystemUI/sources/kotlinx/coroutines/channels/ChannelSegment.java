package kotlinx.coroutines.channels;

import kotlinx.atomicfu.AtomicArray;
import kotlinx.atomicfu.AtomicFU_commonKt;
import kotlinx.coroutines.internal.Segment;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ChannelSegment extends Segment {
    private final BufferedChannel _channel;
    private final AtomicArray data;

    public ChannelSegment(long j, ChannelSegment channelSegment, BufferedChannel bufferedChannel, int i) {
        super(j, channelSegment, i);
        this._channel = bufferedChannel;
        this.data = AtomicFU_commonKt.atomicArrayOfNulls(BufferedChannelKt.SEGMENT_SIZE * 2);
    }

    public final boolean casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(int i, Object obj, Object obj2) {
        return this.data.get((i * 2) + 1).compareAndSet(obj, obj2);
    }

    public final Object getAndSetState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(int i, Object obj) {
        return this.data.get((i * 2) + 1).getAndSet(obj);
    }

    public final BufferedChannel getChannel() {
        BufferedChannel bufferedChannel = this._channel;
        bufferedChannel.getClass();
        return bufferedChannel;
    }

    public final Object getElement$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(int i) {
        return this.data.get(i * 2).getValue();
    }

    @Override // kotlinx.coroutines.internal.Segment
    public int getNumberOfSlots() {
        return BufferedChannelKt.SEGMENT_SIZE;
    }

    public final Object getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(int i) {
        return this.data.get((i * 2) + 1).getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0053, code lost:
    
        setElementLazy(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0056, code lost:
    
        if (r0 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0058, code lost:
    
        r4 = getChannel().onUndeliveredElement;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005e, code lost:
    
        if (r4 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0060, code lost:
    
        kotlinx.coroutines.internal.OnUndeliveredElementKt.callUndeliveredElement(r4, r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0063, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    @Override // kotlinx.coroutines.internal.Segment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCancellation(int r5, java.lang.Throwable r6, kotlin.coroutines.CoroutineContext r7) {
        /*
            r4 = this;
            int r6 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            if (r5 < r6) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r5 = r5 - r6
        La:
            java.lang.Object r6 = r4.getElement$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r5)
        Le:
            java.lang.Object r1 = r4.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r5)
            boolean r2 = r1 instanceof kotlinx.coroutines.Waiter
            r3 = 0
            if (r2 != 0) goto L64
            boolean r2 = r1 instanceof kotlinx.coroutines.channels.WaiterEB
            if (r2 == 0) goto L1c
            goto L64
        L1c:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_SEND$p()
            if (r1 == r2) goto L53
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_RCV$p()
            if (r1 != r2) goto L29
            goto L53
        L29:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getRESUMING_BY_EB$p()
            if (r1 == r2) goto Le
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getRESUMING_BY_RCV$p()
            if (r1 != r2) goto L36
            goto Le
        L36:
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.channels.BufferedChannelKt.access$getDONE_RCV$p()
            if (r1 == r4) goto L8a
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            if (r1 != r4) goto L41
            goto L8a
        L41:
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            if (r1 != r4) goto L48
            goto L8a
        L48:
            java.lang.String r4 = "unexpected state: "
            java.lang.String r4 = androidx.compose.runtime.tooling.ComposeStackTraceBuilder$$ExternalSyntheticOutline0.m(r1, r4)
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return
        L53:
            r4.setElementLazy(r5, r3)
            if (r0 == 0) goto L8a
            kotlinx.coroutines.channels.BufferedChannel r4 = r4.getChannel()
            kotlin.jvm.functions.Function1 r4 = r4.onUndeliveredElement
            if (r4 == 0) goto L8a
            kotlinx.coroutines.internal.OnUndeliveredElementKt.callUndeliveredElement(r4, r6, r7)
            return
        L64:
            if (r0 == 0) goto L6b
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_SEND$p()
            goto L6f
        L6b:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_RCV$p()
        L6f:
            boolean r1 = r4.casState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r5, r1, r2)
            if (r1 == 0) goto Le
            r4.setElementLazy(r5, r3)
            r1 = r0 ^ 1
            r4.onCancelledRequest(r5, r1)
            if (r0 == 0) goto L8a
            kotlinx.coroutines.channels.BufferedChannel r4 = r4.getChannel()
            kotlin.jvm.functions.Function1 r4 = r4.onUndeliveredElement
            if (r4 == 0) goto L8a
            kotlinx.coroutines.internal.OnUndeliveredElementKt.callUndeliveredElement(r4, r6, r7)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelSegment.onCancellation(int, java.lang.Throwable, kotlin.coroutines.CoroutineContext):void");
    }

    public final void onCancelledRequest(int i, boolean z) {
        if (z) {
            getChannel().waitExpandBufferCompletion$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host((this.id * BufferedChannelKt.SEGMENT_SIZE) + i);
        }
        onSlotCleaned();
    }

    public final void setElementLazy(int i, Object obj) {
        this.data.get(i * 2).lazySet(obj);
    }

    public final void setState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(int i, Object obj) {
        this.data.get((i * 2) + 1).setValue(obj);
    }
}
