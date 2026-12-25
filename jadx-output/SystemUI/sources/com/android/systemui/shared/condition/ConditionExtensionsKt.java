package com.android.systemui.shared.condition;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ConditionExtensionsKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.condition.ConditionExtensionsKt$toFlow$1, reason: invalid class name and case insensitive filesystem */
    final class C16041 extends SuspendLambda implements Function2 {
        final /* synthetic */ Condition $this_toFlow;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16041(Condition condition, Continuation continuation) {
            super(2, continuation);
            this.$this_toFlow = condition;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C16041 c16041 = new C16041(this.$this_toFlow, continuation);
            c16041.L$0 = obj;
            return c16041;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16041) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConditionExtensionsKt$toFlow$1$callback$1 conditionExtensionsKt$toFlow$1$callback$1 = new ConditionExtensionsKt$toFlow$1$callback$1();
                conditionExtensionsKt$toFlow$1$callback$1.$$this$callbackFlow = producerScope;
                VarHandle.storeStoreFence();
                this.$this_toFlow.addCallback(conditionExtensionsKt$toFlow$1$callback$1);
                conditionExtensionsKt$toFlow$1$callback$1.onConditionChanged(this.$this_toFlow);
                Condition condition = this.$this_toFlow;
                ConditionExtensionsKt$toFlow$1$$ExternalSyntheticLambda0 conditionExtensionsKt$toFlow$1$$ExternalSyntheticLambda0 = new ConditionExtensionsKt$toFlow$1$$ExternalSyntheticLambda0();
                conditionExtensionsKt$toFlow$1$$ExternalSyntheticLambda0.f$0 = condition;
                conditionExtensionsKt$toFlow$1$$ExternalSyntheticLambda0.f$1 = conditionExtensionsKt$toFlow$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(conditionExtensionsKt$toFlow$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, conditionExtensionsKt$toFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public static final Condition toCondition(Flow flow, CoroutineScope coroutineScope, int i) {
        return toCondition(flow, coroutineScope, i, null);
    }

    public static final Flow toFlow(Condition condition) {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new C16041(condition, null)));
    }

    public static final Condition toCondition(Flow flow, CoroutineScope coroutineScope, int i, Boolean bool) {
        return new Condition(flow, coroutineScope, i, bool) { // from class: com.android.systemui.shared.condition.ConditionExtensionsKt.toCondition.1
            public final /* synthetic */ CoroutineScope $scope;
            public final /* synthetic */ int $strategy;
            public final /* synthetic */ Flow $this_toCondition;
            public Job job;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(coroutineScope, bool, false);
                this.$scope = coroutineScope;
                this.$strategy = i;
            }

            public final Job getJob() {
                return this.job;
            }

            @Override // com.android.systemui.shared.condition.Condition
            public int getStartStrategy() {
                return this.$strategy;
            }

            public final void setJob(Job job) {
                this.job = job;
            }

            @Override // com.android.systemui.shared.condition.Condition
            public final Object start(Continuation continuation) {
                this.job = BuildersKt.launch$default(this.$scope, null, null, new ConditionExtensionsKt$toCondition$1$start$2(this.$this_toCondition, this, null), 3);
                return Unit.INSTANCE;
            }

            @Override // com.android.systemui.shared.condition.Condition
            public final void stop() {
                Job job = this.job;
                if (job != null) {
                    Job.Key key = Job.Key;
                    job.cancel(null);
                }
                this.job = null;
            }
        };
    }
}
