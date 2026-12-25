package com.android.systemui.statusbar.notification.stack.domain.interactor;

import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class SummarizationOnboardingInteractor$summarizationDisabled$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ BroadcastDispatcher $broadcastDispatcher;
    final /* synthetic */ SelectedUserInteractor $userInteractor;
    /* synthetic */ int I$0;
    int label;
    final /* synthetic */ SummarizationOnboardingInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor$summarizationDisabled$1$4, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ SelectedUserInteractor $userInteractor;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(SelectedUserInteractor selectedUserInteractor, Continuation continuation) {
            super(2, continuation);
            this.$userInteractor = selectedUserInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$userInteractor, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Integer numBoxInt = Boxing.boxInt(this.$userInteractor.getSelectedUserId());
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(numBoxInt, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor$summarizationDisabled$1$5, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        /* synthetic */ int I$0;
        int label;
        final /* synthetic */ SummarizationOnboardingInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(SummarizationOnboardingInteractor summarizationOnboardingInteractor, Continuation continuation) {
            super(2, continuation);
            this.this$0 = summarizationOnboardingInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.this$0, continuation);
            anonymousClass5.I$0 = ((Number) obj).intValue();
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SummarizationOnboardingInteractor summarizationOnboardingInteractor = this.this$0;
            this.I$0 = i;
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(summarizationOnboardingInteractor.bgDispatcher, new SummarizationOnboardingInteractor$isDisabled$2(summarizationOnboardingInteractor, i, null), this);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummarizationOnboardingInteractor$summarizationDisabled$1(BroadcastDispatcher broadcastDispatcher, SelectedUserInteractor selectedUserInteractor, SummarizationOnboardingInteractor summarizationOnboardingInteractor, Continuation continuation) {
        super(2, continuation);
        this.$broadcastDispatcher = broadcastDispatcher;
        this.$userInteractor = selectedUserInteractor;
        this.this$0 = summarizationOnboardingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SummarizationOnboardingInteractor$summarizationDisabled$1 summarizationOnboardingInteractor$summarizationDisabled$1 = new SummarizationOnboardingInteractor$summarizationDisabled$1(this.$broadcastDispatcher, this.$userInteractor, this.this$0, continuation);
        summarizationOnboardingInteractor$summarizationDisabled$1.I$0 = ((Number) obj).intValue();
        return summarizationOnboardingInteractor$summarizationDisabled$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SummarizationOnboardingInteractor$summarizationDisabled$1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        BroadcastDispatcher broadcastDispatcher = this.$broadcastDispatcher;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.app.action.ALLOWED_NAS_ADJUSTMENT_KEYS_CHANGED");
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, UserHandle.SYSTEM, 4, new SummarizationOnboardingInteractor$summarizationDisabled$1$$ExternalSyntheticLambda0(), 8));
        SummarizationOnboardingInteractor$summarizationDisabled$1$invokeSuspend$$inlined$filter$1 summarizationOnboardingInteractor$summarizationDisabled$1$invokeSuspend$$inlined$filter$1 = new SummarizationOnboardingInteractor$summarizationDisabled$1$invokeSuspend$$inlined$filter$1();
        summarizationOnboardingInteractor$summarizationDisabled$1$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        summarizationOnboardingInteractor$summarizationDisabled$1$invokeSuspend$$inlined$filter$1.$userId$inlined = i;
        VarHandle.storeStoreFence();
        return LatestConflatedKt.mapLatestConflated(FlowKt.onStart(summarizationOnboardingInteractor$summarizationDisabled$1$invokeSuspend$$inlined$filter$1, new AnonymousClass4(this.$userInteractor, null)), new AnonymousClass5(this.this$0, null));
    }
}
