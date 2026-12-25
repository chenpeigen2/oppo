package com.android.systemui.accessibility.data.repository;

import android.os.Handler;
import android.view.accessibility.AccessibilityManager;
import com.android.app.tracing.FlowTracing;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AccessibilityRepositoryImpl implements AccessibilityRepository {
    private final Executor bgExecutor;
    private final Handler bgHandler;
    private final CoroutineScope bgScope;
    private final Flow isEnabled;
    private final StateFlow isEnabledFiltered;
    private final Flow isTouchExplorationEnabled;
    private final AccessibilityManager manager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.AccessibilityRepositoryImpl$isEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = AccessibilityRepositoryImpl.this.new AnonymousClass1(continuation);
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
                AccessibilityRepositoryImpl$isEnabled$1$listener$1 accessibilityRepositoryImpl$isEnabled$1$listener$1 = new AccessibilityRepositoryImpl$isEnabled$1$listener$1(1, producerScope, ProducerScope.class, "trySend", "trySend-JP2dKIU(Ljava/lang/Object;)Ljava/lang/Object;", 8);
                AccessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_AccessibilityStateChangeListener$0 accessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_AccessibilityStateChangeListener$0 = new AccessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_AccessibilityStateChangeListener$0();
                accessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_AccessibilityStateChangeListener$0.function = accessibilityRepositoryImpl$isEnabled$1$listener$1;
                VarHandle.storeStoreFence();
                AccessibilityRepositoryImpl.this.manager.addAccessibilityStateChangeListener(accessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_AccessibilityStateChangeListener$0, AccessibilityRepositoryImpl.this.bgHandler);
                producerScope.mo11133trySendJP2dKIU(Boxing.boxBoolean(AccessibilityRepositoryImpl.this.manager.isEnabled()));
                FlowTracing flowTracing = FlowTracing.INSTANCE;
                AccessibilityRepositoryImpl accessibilityRepositoryImpl = AccessibilityRepositoryImpl.this;
                AccessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0 accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0 = new AccessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0(0);
                accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0.f$0 = accessibilityRepositoryImpl;
                accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0.f$1 = accessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_AccessibilityStateChangeListener$0;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(accessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_AccessibilityStateChangeListener$0);
                this.label = 1;
                if (flowTracing.tracedAwaitClose(producerScope, "AccessibilityRepository", accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.accessibility.data.repository.AccessibilityRepositoryImpl$isEnabledFiltered$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C11791 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C11791(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C11791 c11791 = AccessibilityRepositoryImpl.this.new C11791(continuation);
            c11791.L$0 = obj;
            return c11791;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11791) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AccessibilityRepositoryImpl$isEnabledFiltered$1$listener$1 accessibilityRepositoryImpl$isEnabledFiltered$1$listener$1 = new AccessibilityRepositoryImpl$isEnabledFiltered$1$listener$1();
                accessibilityRepositoryImpl$isEnabledFiltered$1$listener$1.$$this$tracedConflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                AccessibilityRepositoryImpl.this.manager.addAccessibilityServicesStateChangeListener(AccessibilityRepositoryImpl.this.bgExecutor, accessibilityRepositoryImpl$isEnabledFiltered$1$listener$1);
                FlowTracing flowTracing = FlowTracing.INSTANCE;
                AccessibilityRepositoryImpl accessibilityRepositoryImpl = AccessibilityRepositoryImpl.this;
                AccessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0 accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0 = new AccessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0(i2);
                accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0.f$0 = accessibilityRepositoryImpl;
                accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0.f$1 = accessibilityRepositoryImpl$isEnabledFiltered$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(accessibilityRepositoryImpl$isEnabledFiltered$1$listener$1);
                this.label = 1;
                if (flowTracing.tracedAwaitClose(producerScope, "AccessibilityRepository", accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.accessibility.data.repository.AccessibilityRepositoryImpl$isTouchExplorationEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C11801 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C11801(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C11801 c11801 = AccessibilityRepositoryImpl.this.new C11801(continuation);
            c11801.L$0 = obj;
            return c11801;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11801) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AccessibilityRepositoryImpl$isTouchExplorationEnabled$1$listener$1 accessibilityRepositoryImpl$isTouchExplorationEnabled$1$listener$1 = new AccessibilityRepositoryImpl$isTouchExplorationEnabled$1$listener$1(1, producerScope, ProducerScope.class, "trySend", "trySend-JP2dKIU(Ljava/lang/Object;)Ljava/lang/Object;", 8);
                AccessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0 accessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0 = new AccessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0();
                accessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0.function = accessibilityRepositoryImpl$isTouchExplorationEnabled$1$listener$1;
                VarHandle.storeStoreFence();
                AccessibilityRepositoryImpl.this.manager.addTouchExplorationStateChangeListener(accessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0, AccessibilityRepositoryImpl.this.bgHandler);
                producerScope.mo11133trySendJP2dKIU(Boxing.boxBoolean(AccessibilityRepositoryImpl.this.manager.isTouchExplorationEnabled()));
                FlowTracing flowTracing = FlowTracing.INSTANCE;
                AccessibilityRepositoryImpl accessibilityRepositoryImpl = AccessibilityRepositoryImpl.this;
                AccessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0 accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0 = new AccessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0(2);
                accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0.f$0 = accessibilityRepositoryImpl;
                accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0.f$1 = accessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(accessibilityRepositoryKt$sam$android_view_accessibility_AccessibilityManager_TouchExplorationStateChangeListener$0);
                this.label = 1;
                if (flowTracing.tracedAwaitClose(producerScope, "AccessibilityRepository", accessibilityRepositoryImpl$isEnabled$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public AccessibilityRepositoryImpl(AccessibilityManager accessibilityManager, Executor executor, Handler handler, CoroutineScope coroutineScope) {
        this.manager = accessibilityManager;
        this.bgExecutor = executor;
        this.bgHandler = handler;
        this.bgScope = coroutineScope;
        FlowTracing flowTracing = FlowTracing.INSTANCE;
        this.isTouchExplorationEnabled = FlowKt.distinctUntilChanged(flowTracing.tracedConflatedCallbackFlow("AccessibilityRepository", new C11801(null)));
        this.isEnabled = FlowKt.distinctUntilChanged(flowTracing.tracedConflatedCallbackFlow("AccessibilityRepository", new AnonymousClass1(null)));
        this.isEnabledFiltered = FlowKt.stateIn(flowTracing.tracedConflatedCallbackFlow("AccessibilityRepository", new C11791(null)), coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
    }

    /* renamed from: getRecommendedTimeout-UqaQ4Hc, reason: not valid java name */
    public final long m5435getRecommendedTimeoutUqaQ4Hc(int i, long j) {
        Duration.Companion companion = Duration.Companion;
        return DurationKt.toDuration(this.manager.getRecommendedTimeoutMillis((int) Duration.m11083getInWholeMillisecondsimpl(j), i), DurationUnit.MILLISECONDS);
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityRepository
    public Flow isEnabled() {
        return this.isEnabled;
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityRepository
    public StateFlow isEnabledFiltered() {
        return this.isEnabledFiltered;
    }

    @Override // com.android.systemui.accessibility.data.repository.AccessibilityRepository
    public Flow isTouchExplorationEnabled() {
        return this.isTouchExplorationEnabled;
    }
}
