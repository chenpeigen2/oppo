package androidx.datastore.core;

import androidx.datastore.core.Message;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SimpleActor {
    private final Function2 consumeMessage;
    private final Channel messageQueue = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
    private final AtomicInt remainingMessages = new AtomicInt();
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.SimpleActor$offer$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SimpleActor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
        
            if (r1.invoke(r6, r5) != r0) goto L19;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0050 A[PHI: r1 r6
  0x0050: PHI (r1v1 kotlin.jvm.functions.Function2) = (r1v2 kotlin.jvm.functions.Function2), (r1v4 kotlin.jvm.functions.Function2) binds: [B:14:0x004d, B:10:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r6v4 java.lang.Object) = (r6v11 java.lang.Object), (r6v0 java.lang.Object) binds: [B:14:0x004d, B:10:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0059 -> B:19:0x005c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L5c
            L12:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            L17:
                r5 = 0
                return r5
            L19:
                java.lang.Object r1 = r5.L$0
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L50
            L21:
                kotlin.ResultKt.throwOnFailure(r6)
                androidx.datastore.core.SimpleActor r6 = androidx.datastore.core.SimpleActor.this
                androidx.datastore.core.AtomicInt r6 = androidx.datastore.core.SimpleActor.access$getRemainingMessages$p(r6)
                int r6 = r6.get()
                if (r6 <= 0) goto L6b
            L30:
                androidx.datastore.core.SimpleActor r6 = androidx.datastore.core.SimpleActor.this
                kotlinx.coroutines.CoroutineScope r6 = androidx.datastore.core.SimpleActor.access$getScope$p(r6)
                kotlinx.coroutines.CoroutineScopeKt.ensureActive(r6)
                androidx.datastore.core.SimpleActor r6 = androidx.datastore.core.SimpleActor.this
                kotlin.jvm.functions.Function2 r1 = androidx.datastore.core.SimpleActor.access$getConsumeMessage$p(r6)
                androidx.datastore.core.SimpleActor r6 = androidx.datastore.core.SimpleActor.this
                kotlinx.coroutines.channels.Channel r6 = androidx.datastore.core.SimpleActor.access$getMessageQueue$p(r6)
                r5.L$0 = r1
                r5.label = r3
                java.lang.Object r6 = r6.receive(r5)
                if (r6 != r0) goto L50
                goto L5b
            L50:
                r4 = 0
                r5.L$0 = r4
                r5.label = r2
                java.lang.Object r6 = r1.invoke(r6, r5)
                if (r6 != r0) goto L5c
            L5b:
                return r0
            L5c:
                androidx.datastore.core.SimpleActor r6 = androidx.datastore.core.SimpleActor.this
                androidx.datastore.core.AtomicInt r6 = androidx.datastore.core.SimpleActor.access$getRemainingMessages$p(r6)
                int r6 = r6.decrementAndGet()
                if (r6 != 0) goto L30
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            L6b:
                java.lang.String r5 = "Check failed."
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.SimpleActor.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static Unit $r8$lambda$nRFxmKEQW4A55GP78dGHESugakE(Function1 function1, SimpleActor simpleActor, Function2 function2, Throwable th) {
        function1.invoke(th);
        simpleActor.messageQueue.close(th);
        while (true) {
            Object objM11141getOrNullimpl = ChannelResult.m11141getOrNullimpl(simpleActor.messageQueue.mo11132tryReceivePtdJZtk());
            if (objM11141getOrNullimpl == null) {
                return Unit.INSTANCE;
            }
            function2.invoke(objM11141getOrNullimpl, th);
        }
    }

    public SimpleActor(CoroutineScope coroutineScope, Function1 function1, Function2 function2, Function2 function22) {
        this.scope = coroutineScope;
        this.consumeMessage = function22;
        Job job = (Job) coroutineScope.getCoroutineContext().get(Job.Key);
        if (job != null) {
            SimpleActor$$ExternalSyntheticLambda0 simpleActor$$ExternalSyntheticLambda0 = new SimpleActor$$ExternalSyntheticLambda0();
            simpleActor$$ExternalSyntheticLambda0.f$0 = function1;
            simpleActor$$ExternalSyntheticLambda0.f$1 = this;
            simpleActor$$ExternalSyntheticLambda0.f$2 = function2;
            VarHandle.storeStoreFence();
            job.invokeOnCompletion(simpleActor$$ExternalSyntheticLambda0);
        }
    }

    public final void offer(Message.Update update) {
        Object objMo11133trySendJP2dKIU = this.messageQueue.mo11133trySendJP2dKIU(update);
        if (objMo11133trySendJP2dKIU instanceof ChannelResult.Closed) {
            Throwable thM11140exceptionOrNullimpl = ChannelResult.m11140exceptionOrNullimpl(objMo11133trySendJP2dKIU);
            if (thM11140exceptionOrNullimpl != null) {
                throw thM11140exceptionOrNullimpl;
            }
            throw new ClosedSendChannelException("Channel was closed normally");
        }
        if (objMo11133trySendJP2dKIU instanceof ChannelResult.Failed) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        } else if (this.remainingMessages.getAndIncrement() == 0) {
            BuildersKt.launch$default(this.scope, null, null, new AnonymousClass2(null), 3);
        }
    }
}
