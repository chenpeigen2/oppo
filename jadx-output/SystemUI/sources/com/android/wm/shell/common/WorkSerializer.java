package com.android.wm.shell.common;

import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WorkSerializer {
    private final Channel channel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.common.WorkSerializer$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WorkSerializer.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
        
            if (r8.invoke(r7) == r0) goto L25;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x004a A[PHI: r1 r8
  0x004a: PHI (r1v3 kotlinx.coroutines.channels.ChannelIterator) = (r1v6 kotlinx.coroutines.channels.ChannelIterator), (r1v9 kotlinx.coroutines.channels.ChannelIterator) binds: [B:18:0x0047, B:15:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x004a: PHI (r8v10 java.lang.Object) = (r8v17 java.lang.Object), (r8v0 java.lang.Object) binds: [B:18:0x0047, B:15:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v13, types: [kotlinx.coroutines.channels.ChannelIterator] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0068 -> B:27:0x007b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x006b -> B:27:0x007b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x007d -> B:27:0x007b). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2d
                if (r1 == r4) goto L25
                if (r1 != r3) goto L1f
                java.lang.Object r1 = r7.L$1
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                java.lang.Object r1 = r7.L$0
                kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L1b java.util.concurrent.CancellationException -> L1d
                goto L7b
            L1b:
                r8 = move-exception
                goto L6b
            L1d:
                r8 = move-exception
                goto L7d
            L1f:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r2
            L25:
                java.lang.Object r1 = r7.L$0
                kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L4a
            L2d:
                kotlin.ResultKt.throwOnFailure(r8)
                com.android.wm.shell.common.WorkSerializer r8 = com.android.wm.shell.common.WorkSerializer.this
                kotlinx.coroutines.channels.Channel r8 = com.android.wm.shell.common.WorkSerializer.access$getChannel$p(r8)
                kotlinx.coroutines.channels.ChannelIterator r8 = r8.iterator()
            L3a:
                r7.L$0 = r8
                r7.L$1 = r2
                r7.label = r4
                r1 = r8
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1
                java.lang.Object r8 = r1.hasNext(r7)
                if (r8 != r0) goto L4a
                goto L6a
            L4a:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 == 0) goto L8e
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1
                java.lang.Object r8 = r1.next()
                kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
                r7.L$0 = r1     // Catch: java.lang.Throwable -> L1b java.util.concurrent.CancellationException -> L1d
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Throwable -> L1b java.util.concurrent.CancellationException -> L1d
                r7.L$1 = r5     // Catch: java.lang.Throwable -> L1b java.util.concurrent.CancellationException -> L1d
                r7.label = r3     // Catch: java.lang.Throwable -> L1b java.util.concurrent.CancellationException -> L1d
                java.lang.Object r8 = r8.invoke(r7)     // Catch: java.lang.Throwable -> L1b java.util.concurrent.CancellationException -> L1d
                if (r8 != r0) goto L7b
            L6a:
                return r0
            L6b:
                com.android.wm.shell.protolog.ShellProtoLogGroup r5 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL
                r8.printStackTrace()
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                java.lang.Object[] r8 = new java.lang.Object[]{r8}
                java.lang.String r6 = "Error in CoroutineQueue %s"
                com.android.internal.protolog.ProtoLog.e(r5, r6, r8)
            L7b:
                r8 = r1
                goto L3a
            L7d:
                com.android.wm.shell.protolog.ShellProtoLogGroup r5 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL
                r8.printStackTrace()
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                java.lang.Object[] r8 = new java.lang.Object[]{r8}
                java.lang.String r6 = "CoroutineQueue got cancelled %s"
                com.android.internal.protolog.ProtoLog.w(r5, r6, r8)
                goto L7b
            L8e:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.WorkSerializer.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public WorkSerializer(CoroutineScope coroutineScope, int i, BufferOverflow bufferOverflow) {
        WorkSerializer$$ExternalSyntheticLambda0 workSerializer$$ExternalSyntheticLambda0 = new WorkSerializer$$ExternalSyntheticLambda0();
        workSerializer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.channel = ChannelKt.Channel(i, bufferOverflow, workSerializer$$ExternalSyntheticLambda0);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit channel$lambda$0(WorkSerializer workSerializer, Function1 function1) {
        workSerializer.onUndeliveredElement();
        return Unit.INSTANCE;
    }

    public final boolean close() {
        return this.channel.close(null);
    }

    public final void onUndeliveredElement() {
        ProtoLog.w(ShellProtoLogGroup.WM_SHELL, "An element in WorkSerializer was undelivered", new Object[0]);
    }

    /* renamed from: post-JP2dKIU, reason: not valid java name */
    public final Object m7415postJP2dKIU(Function1 function1) {
        Object objMo11133trySendJP2dKIU = this.channel.mo11133trySendJP2dKIU(function1);
        if (objMo11133trySendJP2dKIU instanceof ChannelResult.Failed) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL;
            Throwable thM11140exceptionOrNullimpl = ChannelResult.m11140exceptionOrNullimpl(objMo11133trySendJP2dKIU);
            ProtoLog.w(shellProtoLogGroup, "Failed to post work to WorkSerializer %s", new Object[]{thM11140exceptionOrNullimpl != null ? ExceptionsKt__ExceptionsKt.stackTraceToString(thM11140exceptionOrNullimpl) : null});
        }
        return objMo11133trySendJP2dKIU;
    }

    public /* synthetic */ WorkSerializer(CoroutineScope coroutineScope, int i, BufferOverflow bufferOverflow, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, (i2 & 2) != 0 ? Integer.MAX_VALUE : i, (i2 & 4) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }
}
