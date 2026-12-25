package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.ChannelFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class FlowKt__ChannelsKt {
    public static final <T> Flow consumeAsFlow(ReceiveChannel receiveChannel) {
        return new ChannelAsFlow(receiveChannel, true);
    }

    public static final <T> Object emitAll(FlowCollector flowCollector, ReceiveChannel receiveChannel, Continuation continuation) {
        Object objEmitAllImpl$FlowKt__ChannelsKt = emitAllImpl$FlowKt__ChannelsKt(flowCollector, receiveChannel, true, continuation);
        return objEmitAllImpl$FlowKt__ChannelsKt == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmitAllImpl$FlowKt__ChannelsKt : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x009c, code lost:
    
        if (r2.emit(r11, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {all -> 0x003d, blocks: (B:13:0x0037, B:24:0x0061, B:28:0x007a, B:30:0x0082, B:20:0x0053, B:23:0x005d), top: B:44:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x009c -> B:14:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object emitAllImpl$FlowKt__ChannelsKt(kotlinx.coroutines.flow.FlowCollector r8, kotlinx.coroutines.channels.ReceiveChannel r9, boolean r10, kotlin.coroutines.Continuation r11) {
        /*
            boolean r0 = r11 instanceof kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            if (r0 == 0) goto L13
            r0 = r11
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r0 = (kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r0 = new kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L57
            if (r2 == r4) goto L45
            if (r2 != r3) goto L3f
            boolean r10 = r0.Z$0
            java.lang.Object r8 = r0.L$2
            kotlinx.coroutines.channels.ChannelIterator r8 = (kotlinx.coroutines.channels.ChannelIterator) r8
            java.lang.Object r9 = r0.L$1
            kotlinx.coroutines.channels.ReceiveChannel r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L3d
        L3a:
            r11 = r8
            r8 = r2
            goto L61
        L3d:
            r8 = move-exception
            goto La7
        L3f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r5
        L45:
            boolean r10 = r0.Z$0
            java.lang.Object r8 = r0.L$2
            kotlinx.coroutines.channels.ChannelIterator r8 = (kotlinx.coroutines.channels.ChannelIterator) r8
            java.lang.Object r9 = r0.L$1
            kotlinx.coroutines.channels.ReceiveChannel r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L3d
            goto L7a
        L57:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.flow.FlowKt.ensureActive(r8)
            kotlinx.coroutines.channels.ChannelIterator r11 = r9.iterator()     // Catch: java.lang.Throwable -> L3d
        L61:
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L3d
            r0.L$1 = r9     // Catch: java.lang.Throwable -> L3d
            r0.L$2 = r11     // Catch: java.lang.Throwable -> L3d
            r0.L$3 = r5     // Catch: java.lang.Throwable -> L3d
            r0.Z$0 = r10     // Catch: java.lang.Throwable -> L3d
            r0.label = r4     // Catch: java.lang.Throwable -> L3d
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r11 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r11     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r2 = r11.hasNext(r0)     // Catch: java.lang.Throwable -> L3d
            if (r2 != r1) goto L76
            goto L9e
        L76:
            r7 = r2
            r2 = r8
            r8 = r11
            r11 = r7
        L7a:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L3d
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L3d
            if (r11 == 0) goto L9f
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r8 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r8     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r11 = r8.next()     // Catch: java.lang.Throwable -> L3d
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L3d
            r0.L$1 = r9     // Catch: java.lang.Throwable -> L3d
            r0.L$2 = r8     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)     // Catch: java.lang.Throwable -> L3d
            r0.L$3 = r6     // Catch: java.lang.Throwable -> L3d
            r0.Z$0 = r10     // Catch: java.lang.Throwable -> L3d
            r0.label = r3     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r11 = r2.emit(r11, r0)     // Catch: java.lang.Throwable -> L3d
            if (r11 != r1) goto L3a
        L9e:
            return r1
        L9f:
            if (r10 == 0) goto La4
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r9, r5)
        La4:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        La7:
            throw r8     // Catch: java.lang.Throwable -> La8
        La8:
            r11 = move-exception
            if (r10 == 0) goto Lae
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r9, r8)
        Lae:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ChannelsKt.emitAllImpl$FlowKt__ChannelsKt(kotlinx.coroutines.flow.FlowCollector, kotlinx.coroutines.channels.ReceiveChannel, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <T> ReceiveChannel produceIn(Flow flow, CoroutineScope coroutineScope) {
        return ChannelFlowKt.asChannelFlow(flow).produceImpl(coroutineScope);
    }

    public static final <T> Flow receiveAsFlow(ReceiveChannel receiveChannel) {
        return new ChannelAsFlow(receiveChannel, false);
    }
}
