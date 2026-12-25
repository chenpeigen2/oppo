package com.android.systemui.shade.display;

import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class StatusBarTouchShadeDisplayPolicy$monitorDisplayRemovals$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ StatusBarTouchShadeDisplayPolicy this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy$monitorDisplayRemovals$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ StatusBarTouchShadeDisplayPolicy this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy$monitorDisplayRemovals$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ StatusBarTouchShadeDisplayPolicy this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy = this.this$0;
                if (!((Set) obj).contains(statusBarTouchShadeDisplayPolicy.currentDisplayId.getValue())) {
                    statusBarTouchShadeDisplayPolicy.currentDisplayId.setValue(Boxing.boxInt(0));
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy, Continuation continuation) {
            super(2, continuation);
            this.this$0 = statusBarTouchShadeDisplayPolicy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!z) {
                    return Unit.INSTANCE;
                }
                StateFlow stateFlow = this.this$0.availableDisplayIds;
                StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy = this.this$0;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = statusBarTouchShadeDisplayPolicy;
                VarHandle.storeStoreFence();
                this.Z$0 = z;
                this.label = 1;
                if (stateFlow.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusBarTouchShadeDisplayPolicy$monitorDisplayRemovals$1(StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy, Continuation continuation) {
        super(2, continuation);
        this.this$0 = statusBarTouchShadeDisplayPolicy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StatusBarTouchShadeDisplayPolicy$monitorDisplayRemovals$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StatusBarTouchShadeDisplayPolicy$monitorDisplayRemovals$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow subscriptionCount = this.this$0.currentDisplayId.getSubscriptionCount();
            StatusBarTouchShadeDisplayPolicy$monitorDisplayRemovals$1$invokeSuspend$$inlined$map$1 statusBarTouchShadeDisplayPolicy$monitorDisplayRemovals$1$invokeSuspend$$inlined$map$1 = new StatusBarTouchShadeDisplayPolicy$monitorDisplayRemovals$1$invokeSuspend$$inlined$map$1();
            statusBarTouchShadeDisplayPolicy$monitorDisplayRemovals$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = subscriptionCount;
            VarHandle.storeStoreFence();
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(statusBarTouchShadeDisplayPolicy$monitorDisplayRemovals$1$invokeSuspend$$inlined$map$1);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
            this.label = 1;
            if (FlowKt.collectLatest(flowDistinctUntilChanged, anonymousClass2, this) == coroutine_suspended) {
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
