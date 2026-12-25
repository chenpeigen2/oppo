package com.android.systemui.statusbar.policy.data.repository;

import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class UserSetupRepositoryImpl implements UserSetupRepository {
    private final CoroutineDispatcher bgDispatcher;
    private final DeviceProvisionedController deviceProvisionedController;
    private final StateFlow isUserSetUp;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.data.repository.UserSetupRepositoryImpl$isUserSetUp$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = UserSetupRepositoryImpl.this.new AnonymousClass1(continuation);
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
                UserSetupRepositoryImpl$isUserSetUp$1$callback$1 userSetupRepositoryImpl$isUserSetUp$1$callback$1 = new UserSetupRepositoryImpl$isUserSetUp$1$callback$1();
                userSetupRepositoryImpl$isUserSetUp$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) UserSetupRepositoryImpl.this.deviceProvisionedController;
                deviceProvisionedControllerImpl.getClass();
                deviceProvisionedControllerImpl.addCallback((DeviceProvisionedController.DeviceProvisionedListener) userSetupRepositoryImpl$isUserSetUp$1$callback$1);
                UserSetupRepositoryImpl userSetupRepositoryImpl = UserSetupRepositoryImpl.this;
                UserSetupRepositoryImpl$isUserSetUp$1$$ExternalSyntheticLambda0 userSetupRepositoryImpl$isUserSetUp$1$$ExternalSyntheticLambda0 = new UserSetupRepositoryImpl$isUserSetUp$1$$ExternalSyntheticLambda0();
                userSetupRepositoryImpl$isUserSetUp$1$$ExternalSyntheticLambda0.f$0 = userSetupRepositoryImpl;
                userSetupRepositoryImpl$isUserSetUp$1$$ExternalSyntheticLambda0.f$1 = userSetupRepositoryImpl$isUserSetUp$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(userSetupRepositoryImpl$isUserSetUp$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, userSetupRepositoryImpl$isUserSetUp$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.policy.data.repository.UserSetupRepositoryImpl$isUserSetUp$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Unit unit = Unit.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(unit, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.policy.data.repository.UserSetupRepositoryImpl$isUserSetUp$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSetupRepositoryImpl.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            UserSetupRepositoryImpl userSetupRepositoryImpl = UserSetupRepositoryImpl.this;
            this.label = 1;
            Object objAccess$fetchUserSetupState = UserSetupRepositoryImpl.access$fetchUserSetupState(userSetupRepositoryImpl, this);
            return objAccess$fetchUserSetupState == coroutine_suspended ? coroutine_suspended : objAccess$fetchUserSetupState;
        }
    }

    public UserSetupRepositoryImpl(DeviceProvisionedController deviceProvisionedController, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        this.deviceProvisionedController = deviceProvisionedController;
        this.bgDispatcher = coroutineDispatcher;
        this.isUserSetUp = FlowKt.stateIn(FlowKt.mapLatest(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), new AnonymousClass2(2, null)), new AnonymousClass3(null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
    }

    public static final Object access$fetchUserSetupState(UserSetupRepositoryImpl userSetupRepositoryImpl, Continuation continuation) {
        return BuildersKt.withContext(userSetupRepositoryImpl.bgDispatcher, new UserSetupRepositoryImpl$fetchUserSetupState$2(userSetupRepositoryImpl, null), continuation);
    }

    @Override // com.android.systemui.statusbar.policy.data.repository.UserSetupRepository
    public StateFlow isUserSetUp() {
        return this.isUserSetUp;
    }
}
