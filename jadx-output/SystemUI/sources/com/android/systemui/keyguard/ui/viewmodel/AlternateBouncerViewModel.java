package com.android.systemui.keyguard.ui.viewmodel;

import com.android.keyguard.KeyguardViewController;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricsAllowedInteractor;
import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.keyguard.DismissCallbackRegistry;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlternateBouncerViewModel extends ExclusiveActivatable {
    public final float alternateBouncerScrimAlpha = 0.66f;
    private final DismissCallbackRegistry dismissCallbackRegistry;
    private final Flow isVisible;
    private final KeyguardViewController keyguardViewController;
    private final PrimaryBouncerInteractor primaryBouncerInteractor;
    private final Flow registerForDismissGestures;
    private final Flow scrimAlpha;
    private final Flow scrimColor;
    private final Flow strongFaceAuthLockout;
    private final Flow transitionToAlternateBouncerProgress;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel$isVisible$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            throw null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new IllegalStateException("New code path not supported when SceneContainerFlag is disabled.".toString());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel$onActivated$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ AlternateBouncerViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel$onActivated$2$1$1, reason: invalid class name and collision with other inner class name */
            public final class C03081 implements FlowCollector {
                public /* synthetic */ AlternateBouncerViewModel this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.onStrongFaceAuthLockout();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AlternateBouncerViewModel alternateBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = alternateBouncerViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                    Flow strongFaceAuthLockout = this.this$0.getStrongFaceAuthLockout();
                    AlternateBouncerViewModel alternateBouncerViewModel = this.this$0;
                    C03081 c03081 = new C03081();
                    c03081.this$0 = alternateBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (strongFaceAuthLockout.collect(c03081, this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = AlternateBouncerViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(AlternateBouncerViewModel.this, null), 3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public AlternateBouncerViewModel(KeyguardViewController keyguardViewController, KeyguardTransitionInteractor keyguardTransitionInteractor, DismissCallbackRegistry dismissCallbackRegistry, Lazy lazy, PrimaryBouncerInteractor primaryBouncerInteractor, DeviceEntryBiometricsAllowedInteractor deviceEntryBiometricsAllowedInteractor, SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor) {
        this.keyguardViewController = keyguardViewController;
        this.dismissCallbackRegistry = dismissCallbackRegistry;
        this.primaryBouncerInteractor = primaryBouncerInteractor;
        this.isVisible = FlowKt.onEach(((AlternateBouncerInteractor) lazy.get()).isVisible(), new AnonymousClass1(2, null));
        Flow flowTransitionValue = keyguardTransitionInteractor.transitionValue(KeyguardState.ALTERNATE_BOUNCER);
        this.transitionToAlternateBouncerProgress = flowTransitionValue;
        AlternateBouncerViewModel$special$$inlined$map$1 alternateBouncerViewModel$special$$inlined$map$1 = new AlternateBouncerViewModel$special$$inlined$map$1();
        alternateBouncerViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransitionValue;
        alternateBouncerViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.scrimAlpha = alternateBouncerViewModel$special$$inlined$map$1;
        this.scrimColor = FlowKt.flowOf(-16777216);
        AlternateBouncerViewModel$special$$inlined$map$2 alternateBouncerViewModel$special$$inlined$map$2 = new AlternateBouncerViewModel$special$$inlined$map$2(0);
        alternateBouncerViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = flowTransitionValue;
        VarHandle.storeStoreFence();
        this.registerForDismissGestures = FlowKt.distinctUntilChanged(alternateBouncerViewModel$special$$inlined$map$2);
        this.strongFaceAuthLockout = FlowKt.transformLatest(deviceEntryBiometricsAllowedInteractor.isStrongFaceAuth(), new AlternateBouncerViewModel$special$$inlined$flatMapLatest$1(systemUIDeviceEntryFaceAuthInteractor, null));
    }

    public final Flow getRegisterForDismissGestures() {
        return this.registerForDismissGestures;
    }

    public final Flow getScrimAlpha() {
        return this.scrimAlpha;
    }

    public final Flow getScrimColor() {
        return this.scrimColor;
    }

    public final Flow getStrongFaceAuthLockout() {
        return this.strongFaceAuthLockout;
    }

    public final Flow getTransitionToAlternateBouncerProgress() {
        return this.transitionToAlternateBouncerProgress;
    }

    public final Flow isVisible() {
        return this.isVisible;
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void onBackRequested() {
        ((StatusBarKeyguardViewManager) this.keyguardViewController).hideAlternateBouncer(false);
        this.dismissCallbackRegistry.notifyDismissCancelled();
        this.primaryBouncerInteractor.setDismissAction(null, null);
    }

    public final void onRemovedFromWindow() {
        ((StatusBarKeyguardViewManager) this.keyguardViewController).hideAlternateBouncer(false);
    }

    public final void onStrongFaceAuthLockout() {
        ((StatusBarKeyguardViewManager) this.keyguardViewController).showPrimaryBouncer("strongFaceAuthLockout", true);
    }

    public final void onTapped() {
        ((StatusBarKeyguardViewManager) this.keyguardViewController).showPrimaryBouncer("AlternateBouncerViewModel#onTapped", true);
    }
}
