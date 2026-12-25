package com.android.systemui.supervision.data.repository;

import android.app.supervision.SupervisionManager;
import android.content.pm.UserInfo;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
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
/* loaded from: classes4.dex */
final class SupervisionRepositoryImpl$supervision$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Provider $supervisionManagerProvider;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SupervisionRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.supervision.data.repository.SupervisionRepositoryImpl$supervision$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Provider $supervisionManagerProvider;
        final /* synthetic */ UserInfo $userInfo;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ SupervisionRepositoryImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.supervision.data.repository.SupervisionRepositoryImpl$supervision$1$1$SupervisionStateListener */
        public final class SupervisionStateListener extends SupervisionManager.SupervisionListener {
            public final /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
            public final /* synthetic */ SupervisionManager $supervisionManager;
            public final /* synthetic */ UserInfo $userInfo;
            public final /* synthetic */ SupervisionRepositoryImpl this$0;

            public SupervisionStateListener(UserInfo userInfo, SupervisionManager supervisionManager, SupervisionRepositoryImpl supervisionRepositoryImpl, ProducerScope producerScope) {
                this.$userInfo = userInfo;
                this.$supervisionManager = supervisionManager;
                this.this$0 = supervisionRepositoryImpl;
                this.$$this$conflatedCallbackFlow = producerScope;
            }

            public final void onSupervisionDisabled(int i) {
                UserInfo userInfo = this.$userInfo;
                if (userInfo.id == i) {
                    AnonymousClass1.invokeSuspend$refreshState(this.$supervisionManager, userInfo, this.this$0, this.$$this$conflatedCallbackFlow, Boolean.FALSE);
                }
            }

            public final void onSupervisionEnabled(int i) {
                UserInfo userInfo = this.$userInfo;
                if (userInfo.id == i) {
                    AnonymousClass1.invokeSuspend$refreshState(this.$supervisionManager, userInfo, this.this$0, this.$$this$conflatedCallbackFlow, Boolean.TRUE);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Provider provider, UserInfo userInfo, SupervisionRepositoryImpl supervisionRepositoryImpl, Continuation continuation) {
            super(2, continuation);
            this.$supervisionManagerProvider = provider;
            this.$userInfo = userInfo;
            this.this$0 = supervisionRepositoryImpl;
        }

        public static final void invokeSuspend$refreshState(SupervisionManager supervisionManager, UserInfo userInfo, SupervisionRepositoryImpl supervisionRepositoryImpl, ProducerScope producerScope, Boolean bool) {
            boolean zBooleanValue = bool != null ? bool.booleanValue() : supervisionManager.isSupervisionEnabledForUser(userInfo.id);
            userInfo.getUserHandle();
            supervisionRepositoryImpl.currentModelForUser = SupervisionRepositoryImpl.access$createSupervisionMode(supervisionRepositoryImpl, zBooleanValue);
            ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, supervisionRepositoryImpl.currentModelForUser, SupervisionRepositoryImpl.LOG_TAG, String.valueOf(supervisionRepositoryImpl.currentModelForUser));
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$supervisionManagerProvider, this.$userInfo, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SupervisionManager supervisionManager = (SupervisionManager) this.$supervisionManagerProvider.get();
                invokeSuspend$refreshState(supervisionManager, this.$userInfo, this.this$0, producerScope, null);
                SupervisionStateListener supervisionStateListener = new SupervisionStateListener(this.$userInfo, supervisionManager, this.this$0, producerScope);
                supervisionManager.registerSupervisionListenerForUser(this.$userInfo.id, supervisionStateListener);
                SupervisionRepositoryImpl$supervision$1$1$$ExternalSyntheticLambda0 supervisionRepositoryImpl$supervision$1$1$$ExternalSyntheticLambda0 = new SupervisionRepositoryImpl$supervision$1$1$$ExternalSyntheticLambda0();
                supervisionRepositoryImpl$supervision$1$1$$ExternalSyntheticLambda0.f$0 = supervisionManager;
                supervisionRepositoryImpl$supervision$1$1$$ExternalSyntheticLambda0.f$1 = supervisionStateListener;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(supervisionManager);
                this.L$2 = SpillingKt.nullOutSpilledVariable(supervisionStateListener);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, supervisionRepositoryImpl$supervision$1$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupervisionRepositoryImpl$supervision$1(Provider provider, SupervisionRepositoryImpl supervisionRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.$supervisionManagerProvider = provider;
        this.this$0 = supervisionRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SupervisionRepositoryImpl$supervision$1 supervisionRepositoryImpl$supervision$1 = new SupervisionRepositoryImpl$supervision$1(this.$supervisionManagerProvider, this.this$0, continuation);
        supervisionRepositoryImpl$supervision$1.L$0 = obj;
        return supervisionRepositoryImpl$supervision$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SupervisionRepositoryImpl$supervision$1) create((UserInfo) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserInfo userInfo = (UserInfo) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(this.$supervisionManagerProvider, userInfo, this.this$0, null));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
