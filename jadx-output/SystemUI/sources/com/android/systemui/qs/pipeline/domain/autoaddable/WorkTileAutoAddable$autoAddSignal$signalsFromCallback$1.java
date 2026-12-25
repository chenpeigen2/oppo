package com.android.systemui.qs.pipeline.domain.autoaddable;

import android.content.pm.UserInfo;
import com.android.systemui.qs.pipeline.domain.model.AutoAddSignal;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $userId;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WorkTileAutoAddable this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Executor {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1(WorkTileAutoAddable workTileAutoAddable, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = workTileAutoAddable;
        this.$userId = i;
    }

    public static final void invokeSuspend$maybeSend(ProducerScope producerScope, WorkTileAutoAddable workTileAutoAddable, int i, List list) {
        List<UserInfo> list2 = list;
        boolean z = list2 instanceof Collection;
        if (z && list2.isEmpty()) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (((UserInfo) it.next()).id == i) {
                if (!z || !list2.isEmpty()) {
                    for (UserInfo userInfo : list2) {
                        if (userInfo.isManagedProfile() && userInfo.isEnabled()) {
                            producerScope.mo11133trySendJP2dKIU(new AutoAddSignal.Add(workTileAutoAddable.spec, workTileAutoAddable.workTileRestoreProcessor.pollLastPosition(i), 4));
                            return;
                        }
                    }
                }
                producerScope.mo11133trySendJP2dKIU(new AutoAddSignal.Remove(workTileAutoAddable.spec));
                return;
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1 workTileAutoAddable$autoAddSignal$signalsFromCallback$1 = new WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1(this.this$0, this.$userId, continuation);
        workTileAutoAddable$autoAddSignal$signalsFromCallback$1.L$0 = obj;
        return workTileAutoAddable$autoAddSignal$signalsFromCallback$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WorkTileAutoAddable workTileAutoAddable = this.this$0;
            int i2 = this.$userId;
            WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1 workTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1 = new WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1();
            workTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            workTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1.this$0 = workTileAutoAddable;
            workTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1.$userId = i2;
            VarHandle.storeStoreFence();
            workTileAutoAddable.userTracker.addCallback(workTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1, AnonymousClass1.INSTANCE);
            WorkTileAutoAddable workTileAutoAddable2 = this.this$0;
            invokeSuspend$maybeSend(producerScope, workTileAutoAddable2, this.$userId, workTileAutoAddable2.userTracker.getUserProfiles());
            WorkTileAutoAddable workTileAutoAddable3 = this.this$0;
            WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1$$ExternalSyntheticLambda0 workTileAutoAddable$autoAddSignal$signalsFromCallback$1$$ExternalSyntheticLambda0 = new WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1$$ExternalSyntheticLambda0();
            workTileAutoAddable$autoAddSignal$signalsFromCallback$1$$ExternalSyntheticLambda0.f$0 = workTileAutoAddable3;
            workTileAutoAddable$autoAddSignal$signalsFromCallback$1$$ExternalSyntheticLambda0.f$1 = workTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(workTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, workTileAutoAddable$autoAddSignal$signalsFromCallback$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
