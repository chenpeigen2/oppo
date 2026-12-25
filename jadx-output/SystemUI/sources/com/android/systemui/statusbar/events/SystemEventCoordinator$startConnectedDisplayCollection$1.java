package com.android.systemui.statusbar.events;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class SystemEventCoordinator$startConnectedDisplayCollection$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ConnectedDisplayEvent $connectedDisplayEvent;
    int label;
    final /* synthetic */ SystemEventCoordinator this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.SystemEventCoordinator$startConnectedDisplayCollection$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ ConnectedDisplayEvent $connectedDisplayEvent;
        public /* synthetic */ SystemEventCoordinator this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            SystemStatusAnimationScheduler systemStatusAnimationScheduler = this.this$0.scheduler;
            if (systemStatusAnimationScheduler == null) {
                systemStatusAnimationScheduler = null;
            }
            systemStatusAnimationScheduler.onStatusEvent(this.$connectedDisplayEvent);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemEventCoordinator$startConnectedDisplayCollection$1(SystemEventCoordinator systemEventCoordinator, ConnectedDisplayEvent connectedDisplayEvent, Continuation continuation) {
        super(2, continuation);
        this.this$0 = systemEventCoordinator;
        this.$connectedDisplayEvent = connectedDisplayEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SystemEventCoordinator$startConnectedDisplayCollection$1(this.this$0, this.$connectedDisplayEvent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SystemEventCoordinator$startConnectedDisplayCollection$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = this.this$0.onDisplayConnectedFlow;
            SystemEventCoordinator systemEventCoordinator = this.this$0;
            ConnectedDisplayEvent connectedDisplayEvent = this.$connectedDisplayEvent;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = systemEventCoordinator;
            anonymousClass1.$connectedDisplayEvent = connectedDisplayEvent;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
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
