package com.android.systemui.keyguard.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.CoreStartable;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepository;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardDismissTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardEnabledInteractor implements CoreStartable {
    private final CoroutineDispatcher backgroundDispatcher;
    private final BiometricSettingsRepository biometricSettingsRepository;
    private final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    private final StateFlow isKeyguardEnabled;
    private final Flow isKeyguardEnabledForUser;
    private final Lazy keyguardDismissTransitionInteractor;
    private final LockPatternUtils lockPatternUtils;
    private final KeyguardRepository repository;
    private final Lazy sceneInteractor;
    private final CoroutineScope scope;
    private final SelectedUserInteractor selectedUserInteractor;
    private final Flow showKeyguardWhenReenabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$isKeyguardEnabled$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$isKeyguardEnabledAndNotSuppressed$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13981 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C13981(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardEnabledInteractor.this.isKeyguardEnabledAndNotSuppressed(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$isKeyguardSuppressed$2, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardEnabledInteractor.this.new AnonymousClass2(this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(((Boolean) KeyguardEnabledInteractor.this.getRepository().isKeyguardEnabled().getValue()).booleanValue() && KeyguardEnabledInteractor.this.lockPatternUtils.isLockScreenDisabled(this.$userId));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$start$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C13991 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$start$1$4, reason: invalid class name */
        final /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function3 {
            public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

            public AnonymousClass4() {
                super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return new Pair(Boxing.boxBoolean(((Boolean) obj).booleanValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$start$1$5, reason: invalid class name */
        public final class AnonymousClass5 implements FlowCollector {
            public /* synthetic */ KeyguardEnabledInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) ((Pair) obj).component2()).booleanValue();
                KeyguardEnabledInteractor keyguardEnabledInteractor = this.this$0;
                if (keyguardEnabledInteractor.internalTransitionInteractor.currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getTo() != KeyguardState.GONE && !zBooleanValue) {
                    KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor = (KeyguardDismissTransitionInteractor) keyguardEnabledInteractor.keyguardDismissTransitionInteractor.get();
                    KeyguardDismissTransitionInteractor.Companion companion = KeyguardDismissTransitionInteractor.Companion;
                    keyguardDismissTransitionInteractor.startDismissKeyguardTransition("keyguard disabled", null);
                }
                return Unit.INSTANCE;
            }
        }

        public C13991(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardEnabledInteractor.this.new C13991(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13991) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsKeyguardEnabled = KeyguardEnabledInteractor.this.getRepository().isKeyguardEnabled();
                KeyguardEnabledInteractor$special$$inlined$map$2 keyguardEnabledInteractor$special$$inlined$map$2 = new KeyguardEnabledInteractor$special$$inlined$map$2(3);
                keyguardEnabledInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlowIsKeyguardEnabled;
                VarHandle.storeStoreFence();
                Flow flowSample = FlowKt.sample(keyguardEnabledInteractor$special$$inlined$map$2, KeyguardEnabledInteractor.this.getBiometricSettingsRepository().isCurrentUserInLockdown(), AnonymousClass4.INSTANCE);
                KeyguardEnabledInteractor keyguardEnabledInteractor = KeyguardEnabledInteractor.this;
                AnonymousClass5 anonymousClass5 = new AnonymousClass5();
                anonymousClass5.this$0 = keyguardEnabledInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowSample.collect(anonymousClass5, this) == coroutine_suspended) {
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

    public KeyguardEnabledInteractor(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, KeyguardRepository keyguardRepository, BiometricSettingsRepository biometricSettingsRepository, SelectedUserInteractor selectedUserInteractor, LockPatternUtils lockPatternUtils, Lazy lazy, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, Lazy lazy2, AuthenticationInteractor authenticationInteractor, KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor, Lazy lazy3) {
        this.scope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.repository = keyguardRepository;
        this.biometricSettingsRepository = biometricSettingsRepository;
        this.selectedUserInteractor = selectedUserInteractor;
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardDismissTransitionInteractor = lazy;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.sceneInteractor = lazy3;
        Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(selectedUserInteractor.getSelectedUser(), new KeyguardEnabledInteractor$isKeyguardEnabledForUser$1(this, null));
        this.isKeyguardEnabledForUser = flowFlatMapLatestConflated;
        int i = 1;
        int i2 = 0;
        StateFlow stateFlowStateIn = kotlinx.coroutines.flow.FlowKt.stateIn(kotlinx.coroutines.flow.FlowKt.combine(keyguardRepository.isKeyguardEnabled(), flowFlatMapLatestConflated, new AnonymousClass1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.valueOf(((Boolean) keyguardRepository.isKeyguardEnabled().getValue()).booleanValue() && !lockPatternUtils.isLockScreenDisabled(selectedUserInteractor.getSelectedUserId())));
        this.isKeyguardEnabled = stateFlowStateIn;
        KeyguardEnabledInteractor$special$$inlined$map$2 keyguardEnabledInteractor$special$$inlined$map$2 = new KeyguardEnabledInteractor$special$$inlined$map$2(2);
        keyguardEnabledInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        Flow flowSample = FlowKt.sample(keyguardEnabledInteractor$special$$inlined$map$2, biometricSettingsRepository.isCurrentUserInLockdown(), KeyguardEnabledInteractor$showKeyguardWhenReenabled$4.INSTANCE);
        KeyguardEnabledInteractor$special$$inlined$map$1 keyguardEnabledInteractor$special$$inlined$map$1 = new KeyguardEnabledInteractor$special$$inlined$map$1(i2);
        keyguardEnabledInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowSample;
        keyguardEnabledInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        StateFlow authenticationMethod = authenticationInteractor.getAuthenticationMethod();
        KeyguardEnabledInteractor$special$$inlined$map$2 keyguardEnabledInteractor$special$$inlined$map$22 = new KeyguardEnabledInteractor$special$$inlined$map$2(i2);
        keyguardEnabledInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = authenticationMethod;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(keyguardEnabledInteractor$special$$inlined$map$22);
        KeyguardEnabledInteractor$special$$inlined$map$3 keyguardEnabledInteractor$special$$inlined$map$3 = new KeyguardEnabledInteractor$special$$inlined$map$3(i);
        keyguardEnabledInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        MutableSharedFlow showNowEvents = keyguardServiceShowLockscreenInteractor.getShowNowEvents();
        KeyguardEnabledInteractor$special$$inlined$map$1 keyguardEnabledInteractor$special$$inlined$map$12 = new KeyguardEnabledInteractor$special$$inlined$map$1(i);
        keyguardEnabledInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = showNowEvents;
        keyguardEnabledInteractor$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardEnabledInteractor$special$$inlined$map$3 keyguardEnabledInteractor$special$$inlined$map$32 = new KeyguardEnabledInteractor$special$$inlined$map$3(i2);
        keyguardEnabledInteractor$special$$inlined$map$32.$this_unsafeTransform$inlined = keyguardEnabledInteractor$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        this.showKeyguardWhenReenabled = kotlinx.coroutines.flow.FlowKt.merge(keyguardEnabledInteractor$special$$inlined$map$1, keyguardEnabledInteractor$special$$inlined$map$3, keyguardEnabledInteractor$special$$inlined$map$32);
    }

    public final CoroutineDispatcher getBackgroundDispatcher() {
        return this.backgroundDispatcher;
    }

    public final BiometricSettingsRepository getBiometricSettingsRepository() {
        return this.biometricSettingsRepository;
    }

    public final KeyguardRepository getRepository() {
        return this.repository;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final Flow getShowKeyguardWhenReenabled() {
        return this.showKeyguardWhenReenabled;
    }

    public final Object hydrateTableLogBuffer(TableLogBuffer tableLogBuffer, Continuation continuation) {
        StateFlow stateFlow = this.isKeyguardEnabled;
        Object objCollect = kotlinx.coroutines.flow.FlowKt.collect(DiffableExtensionsKt.logDiffsForTable(stateFlow, tableLogBuffer, "", "isKeyguardEnabled", ((Boolean) stateFlow.getValue()).booleanValue()), continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final StateFlow isKeyguardEnabled() {
        return this.isKeyguardEnabled;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isKeyguardEnabledAndNotSuppressed(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor.C13981
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$isKeyguardEnabledAndNotSuppressed$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor.C13981) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$isKeyguardEnabledAndNotSuppressed$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$isKeyguardEnabledAndNotSuppressed$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L54
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.keyguard.data.repository.KeyguardRepository r5 = r4.repository
            kotlinx.coroutines.flow.StateFlow r5 = r5.isKeyguardEnabled()
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L5d
            r0.label = r3
            com.android.systemui.user.domain.interactor.SelectedUserInteractor r5 = r4.selectedUserInteractor
            int r5 = r5.getSelectedUserId()
            java.lang.Object r5 = r4.isKeyguardSuppressed(r5, r0)
            if (r5 != r1) goto L54
            return r1
        L54:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r4 = r5.booleanValue()
            if (r4 != 0) goto L5d
            goto L5e
        L5d:
            r3 = 0
        L5e:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor.isKeyguardEnabledAndNotSuppressed(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object isKeyguardSuppressed(int i, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(i, null), continuation);
    }

    public final void notifyKeyguardEnabled(boolean z) {
        this.repository.setKeyguardEnabled(z);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C13991(null), 7);
    }
}
