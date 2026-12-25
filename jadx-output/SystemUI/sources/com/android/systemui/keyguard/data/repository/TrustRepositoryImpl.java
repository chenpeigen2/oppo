package com.android.systemui.keyguard.data.repository;

import android.app.trust.TrustManager;
import android.content.pm.UserInfo;
import com.android.keyguard.logging.TrustRepositoryLogger;
import com.android.systemui.keyguard.shared.model.ActiveUnlockModel;
import com.android.systemui.keyguard.shared.model.TrustManagedModel;
import com.android.systemui.keyguard.shared.model.TrustModel;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TrustRepositoryImpl implements TrustRepository {
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Flow isCurrentUserActiveUnlockEnabled;
    private final StateFlow isCurrentUserTrustUsuallyManaged;
    private final TrustRepositoryLogger logger;
    private final SharedFlow trust;
    private final TrustManager trustManager;
    private final UserRepository userRepository;
    private final Map<Integer, TrustModel> latestTrustModelForUser = new LinkedHashMap();
    private final Map<Integer, ActiveUnlockModel> activeUnlockRunningForUser = new LinkedHashMap();
    private final Map<Integer, TrustManagedModel> trustManagedForUser = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserActiveUnlockEnabled$3, reason: invalid class name */
    final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new Pair(obj, (UserInfo) obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserActiveUnlockEnabled$5, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass5(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = TrustRepositoryImpl.this.new AnonymousClass5(continuation);
            anonymousClass5.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass5) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            TrustRepositoryImpl.this.logger.isCurrentUserActiveUnlockRunning(z);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserActiveUnlockEnabled$6, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass6(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass6 anonymousClass6 = TrustRepositoryImpl.this.new AnonymousClass6(continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ActiveUnlockModel activeUnlockModel = (ActiveUnlockModel) TrustRepositoryImpl.this.activeUnlockRunningForUser.get(Boxing.boxInt(TrustRepositoryImpl.this.userRepository.getSelectedUserInfo().id));
                Boolean boolBoxBoolean = Boxing.boxBoolean(activeUnlockModel != null ? activeUnlockModel.isRunning : false);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserTrustManaged$3, reason: invalid class name and case insensitive filesystem */
    final /* synthetic */ class C13903 extends AdaptedFunctionReference implements Function3 {
        public static final C13903 INSTANCE = new C13903();

        public C13903() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new Pair(obj, (UserInfo) obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserTrustManaged$5, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C13915 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public C13915(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13915 c13915 = TrustRepositoryImpl.this.new C13915(continuation);
            c13915.Z$0 = ((Boolean) obj).booleanValue();
            return c13915;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((C13915) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            TrustRepositoryImpl.this.logger.isCurrentUserTrustManaged(z);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserTrustManaged$6, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C13926 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13926 c13926 = new C13926(2, continuation);
            c13926.L$0 = obj;
            return c13926;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13926) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserTrusted$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final /* synthetic */ class C13933 extends AdaptedFunctionReference implements Function3 {
        public static final C13933 INSTANCE = new C13933();

        public C13933() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new Pair(obj, (UserInfo) obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserTrusted$5, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C13945 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public C13945(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13945 c13945 = TrustRepositoryImpl.this.new C13945(continuation);
            c13945.Z$0 = ((Boolean) obj).booleanValue();
            return c13945;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((C13945) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            TrustRepositoryImpl.this.logger.isCurrentUserTrusted(z);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserTrusted$6, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C13956 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13956 c13956 = new C13956(2, continuation);
            c13956.L$0 = obj;
            return c13956;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13956) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$reportKeyguardShowingChanged$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TrustRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            TrustRepositoryImpl.this.trustManager.reportKeyguardShowingChanged();
            return Unit.INSTANCE;
        }
    }

    public TrustRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, UserRepository userRepository, TrustManager trustManager, TrustRepositoryLogger trustRepositoryLogger) {
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.userRepository = userRepository;
        this.trustManager = trustManager;
        this.logger = trustRepositoryLogger;
        Flow flowOnEach = FlowKt.onEach(FlowConflatedKt.conflatedCallbackFlow(new TrustRepositoryImpl$trust$1(this, null)), new TrustRepositoryImpl$trust$2(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharedFlow sharedFlowShareIn = FlowKt.shareIn(flowOnEach, coroutineScope, companion.getEagerly(), 1);
        this.trust = sharedFlowShareIn;
        Flow flowCombine = FlowKt.combine(sharedFlowShareIn, userRepository.selectedUserInfo(), AnonymousClass3.INSTANCE);
        TrustRepositoryImpl$special$$inlined$map$1 trustRepositoryImpl$special$$inlined$map$1 = new TrustRepositoryImpl$special$$inlined$map$1(0);
        trustRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowCombine;
        trustRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isCurrentUserActiveUnlockEnabled = FlowKt.onStart(FlowKt.onEach(FlowKt.distinctUntilChanged(trustRepositoryImpl$special$$inlined$map$1), new AnonymousClass5(null)), new AnonymousClass6(null));
        this.isCurrentUserTrustUsuallyManaged = FlowKt.stateIn(FlowKt.transformLatest(userRepository.selectedUserInfo(), new TrustRepositoryImpl$special$$inlined$flatMapLatest$1(this, null)), coroutineScope, companion.getEagerly(), Boolean.FALSE);
    }

    public static final boolean access$isUserTrustManaged(TrustRepositoryImpl trustRepositoryImpl, int i) {
        TrustManagedModel trustManagedModel = trustRepositoryImpl.trustManagedForUser.get(Integer.valueOf(i));
        if (trustManagedModel != null) {
            return trustManagedModel.isTrustManaged;
        }
        return false;
    }

    @Override // com.android.systemui.keyguard.data.repository.TrustRepository
    public Flow getTrustAgentRequestingToDismissKeyguard() {
        Flow flowCombine = FlowKt.combine(this.trust, this.userRepository.selectedUserInfo(), TrustRepositoryImpl$trustAgentRequestingToDismissKeyguard$3.INSTANCE);
        TrustRepositoryImpl$special$$inlined$map$1 trustRepositoryImpl$special$$inlined$map$1 = new TrustRepositoryImpl$special$$inlined$map$1(2);
        trustRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowCombine;
        trustRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(trustRepositoryImpl$special$$inlined$map$1);
        TrustRepositoryImpl$special$$inlined$map$4 trustRepositoryImpl$special$$inlined$map$4 = new TrustRepositoryImpl$special$$inlined$map$4(1);
        trustRepositoryImpl$special$$inlined$map$4.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        TrustRepositoryImpl$special$$inlined$map$4 trustRepositoryImpl$special$$inlined$map$42 = new TrustRepositoryImpl$special$$inlined$map$4(0);
        trustRepositoryImpl$special$$inlined$map$42.$this_unsafeTransform$inlined = trustRepositoryImpl$special$$inlined$map$4;
        VarHandle.storeStoreFence();
        return trustRepositoryImpl$special$$inlined$map$42;
    }

    @Override // com.android.systemui.keyguard.data.repository.TrustRepository
    public Flow isCurrentUserActiveUnlockEnabled() {
        return this.isCurrentUserActiveUnlockEnabled;
    }

    @Override // com.android.systemui.keyguard.data.repository.TrustRepository
    public StateFlow isCurrentUserTrustManaged() {
        Flow flowCombine = FlowKt.combine(this.trust, this.userRepository.selectedUserInfo(), C13903.INSTANCE);
        TrustRepositoryImpl$special$$inlined$map$1 trustRepositoryImpl$special$$inlined$map$1 = new TrustRepositoryImpl$special$$inlined$map$1(1);
        trustRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowCombine;
        trustRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(FlowKt.onStart(FlowKt.onEach(FlowKt.distinctUntilChanged(trustRepositoryImpl$special$$inlined$map$1), new C13915(null)), new C13926(2, null)), this.applicationScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
    }

    @Override // com.android.systemui.keyguard.data.repository.TrustRepository
    public StateFlow isCurrentUserTrustUsuallyManaged() {
        return this.isCurrentUserTrustUsuallyManaged;
    }

    @Override // com.android.systemui.keyguard.data.repository.TrustRepository
    public StateFlow isCurrentUserTrusted() {
        Flow flowCombine = FlowKt.combine(this.trust, this.userRepository.selectedUserInfo(), C13933.INSTANCE);
        TrustRepositoryImpl$special$$inlined$map$1 trustRepositoryImpl$special$$inlined$map$1 = new TrustRepositoryImpl$special$$inlined$map$1(3);
        trustRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowCombine;
        trustRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(FlowKt.onStart(FlowKt.onEach(FlowKt.distinctUntilChanged(trustRepositoryImpl$special$$inlined$map$1), new C13945(null)), new C13956(2, null)), this.applicationScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.valueOf(isCurrentUserTrusted(this.userRepository.getSelectedUserInfo().id)));
    }

    @Override // com.android.systemui.keyguard.data.repository.TrustRepository
    public Object reportKeyguardShowingChanged(Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final boolean isCurrentUserTrusted(int i) {
        TrustModel trustModel = this.latestTrustModelForUser.get(Integer.valueOf(i));
        if (trustModel != null) {
            return trustModel.isTrusted;
        }
        return false;
    }
}
