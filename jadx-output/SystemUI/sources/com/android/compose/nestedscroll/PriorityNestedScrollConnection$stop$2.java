package com.android.compose.nestedscroll;

import androidx.compose.ui.unit.Velocity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class PriorityNestedScrollConnection$stop$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScrollController $controller;
    final /* synthetic */ float $velocity;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PriorityNestedScrollConnection this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.nestedscroll.PriorityNestedScrollConnection$stop$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ScrollController $controller;
        final /* synthetic */ float $velocity;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ScrollController scrollController, float f, Continuation continuation) {
            super(2, continuation);
            this.$controller = scrollController;
            this.$velocity = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$controller, this.$velocity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScrollController scrollController = this.$controller;
                float f = this.$velocity;
                OnStopScopeImpl onStopScopeImpl = new OnStopScopeImpl(scrollController);
                this.L$0 = SpillingKt.nullOutSpilledVariable(scrollController);
                this.I$0 = 0;
                this.label = 1;
                obj = scrollController.onStop(onStopScopeImpl, f, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxFloat(((Number) obj).floatValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriorityNestedScrollConnection$stop$2(PriorityNestedScrollConnection priorityNestedScrollConnection, ScrollController scrollController, float f, Continuation continuation) {
        super(2, continuation);
        this.this$0 = priorityNestedScrollConnection;
        this.$controller = scrollController;
        this.$velocity = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PriorityNestedScrollConnection$stop$2 priorityNestedScrollConnection$stop$2 = new PriorityNestedScrollConnection$stop$2(this.this$0, this.$controller, this.$velocity, continuation);
        priorityNestedScrollConnection$stop$2.L$0 = obj;
        return priorityNestedScrollConnection$stop$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PriorityNestedScrollConnection$stop$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PriorityNestedScrollConnection priorityNestedScrollConnection;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PriorityNestedScrollConnection priorityNestedScrollConnection2 = this.this$0;
                Deferred deferredAsync$default = BuildersKt.async$default(coroutineScope, null, 3, new AnonymousClass1(this.$controller, this.$velocity, null));
                this.this$0.stoppingJob = deferredAsync$default;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = priorityNestedScrollConnection2;
                this.label = 1;
                Object objAwait = deferredAsync$default.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                priorityNestedScrollConnection = priorityNestedScrollConnection2;
                obj = objAwait;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                priorityNestedScrollConnection = (PriorityNestedScrollConnection) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            return Velocity.m4600boximpl(priorityNestedScrollConnection.$$delegate_0.mo4870toVelocityadjELrA$1(((Number) obj).floatValue()));
        } finally {
            if (Intrinsics.areEqual(this.this$0.currentController, this.$controller)) {
                this.this$0.currentController = null;
            }
        }
    }
}
