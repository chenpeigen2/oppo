package com.android.systemui.dreams.data.repository;

import android.app.DreamManager;
import android.os.RemoteException;
import android.util.Log;
import com.android.app.tracing.FlowTracing;
import com.android.systemui.dreams.shared.model.DreamPlaylistModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DreamRepositoryImpl$listenForDreamChanges$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ DreamManager $manager;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DreamRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DreamRepositoryImpl$listenForDreamChanges$1(DreamRepositoryImpl dreamRepositoryImpl, DreamManager dreamManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dreamRepositoryImpl;
        this.$manager = dreamManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DreamRepositoryImpl$listenForDreamChanges$1 dreamRepositoryImpl$listenForDreamChanges$1 = new DreamRepositoryImpl$listenForDreamChanges$1(this.this$0, this.$manager, continuation);
        dreamRepositoryImpl$listenForDreamChanges$1.L$0 = obj;
        return dreamRepositoryImpl$listenForDreamChanges$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DreamRepositoryImpl$listenForDreamChanges$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            DreamRepositoryImpl$listenForDreamChanges$1$listener$1 dreamRepositoryImpl$listenForDreamChanges$1$listener$1 = new DreamRepositoryImpl$listenForDreamChanges$1$listener$1();
            dreamRepositoryImpl$listenForDreamChanges$1$listener$1.$initialFetchDone = ref$BooleanRef;
            dreamRepositoryImpl$listenForDreamChanges$1$listener$1.$$this$tracedConflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            DreamRepositoryImpl dreamRepositoryImpl = this.this$0;
            DreamManager dreamManager = this.$manager;
            try {
                dreamManager.registerListener(ExecutorsKt.asExecutor(dreamRepositoryImpl.bgDispatcher), dreamRepositoryImpl$listenForDreamChanges$1$listener$1);
                if (!ref$BooleanRef.element) {
                    producerScope.mo11133trySendJP2dKIU(DreamPlaylistModel.Companion.from(dreamManager.getDreamPlaylist()));
                }
            } catch (Exception e) {
                if (!(e instanceof RemoteException) && !(e.getCause() instanceof RemoteException)) {
                    throw e;
                }
                Log.e(DreamRepositoryImpl.TAG, "Failed to register listener or fetch initial playlist", e);
            }
            FlowTracing flowTracing = FlowTracing.INSTANCE;
            DreamManager dreamManager2 = this.$manager;
            DreamRepositoryImpl$listenForDreamChanges$1$$ExternalSyntheticLambda0 dreamRepositoryImpl$listenForDreamChanges$1$$ExternalSyntheticLambda0 = new DreamRepositoryImpl$listenForDreamChanges$1$$ExternalSyntheticLambda0();
            dreamRepositoryImpl$listenForDreamChanges$1$$ExternalSyntheticLambda0.f$1 = dreamManager2;
            dreamRepositoryImpl$listenForDreamChanges$1$$ExternalSyntheticLambda0.f$2 = dreamRepositoryImpl$listenForDreamChanges$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(ref$BooleanRef);
            this.L$2 = SpillingKt.nullOutSpilledVariable(dreamRepositoryImpl$listenForDreamChanges$1$listener$1);
            this.label = 1;
            if (flowTracing.tracedAwaitClose(producerScope, "DreamRepository#listenForDreamChanges", dreamRepositoryImpl$listenForDreamChanges$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
