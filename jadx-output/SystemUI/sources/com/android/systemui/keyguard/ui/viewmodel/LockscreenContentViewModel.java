package com.android.systemui.keyguard.ui.viewmodel;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.keyguard.shared.transition.KeyguardTransitionAnimationCallback;
import com.android.systemui.keyguard.shared.transition.KeyguardTransitionAnimationCallbackDelegator;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenAlphaViewModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackAppearanceInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenContentViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final KeyguardTransitionAnimationCallback keyguardTransitionAnimationCallback;
    private final KeyguardTransitionAnimationCallbackDelegator keyguardTransitionAnimationCallbackDelegator;
    private final Lazy lockscreenAlphaViewModel$delegate;
    private final LockscreenAlphaViewModel.Factory lockscreenAlphaViewModelFactory;
    private final NotificationStackAppearanceInteractor notificationStackAppearanceInteractor;
    private final ReadOnlyProperty shadeMode$delegate;
    private final ViewStateAccessor viewStateAccessor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        LockscreenContentViewModel create(KeyguardTransitionAnimationCallback keyguardTransitionAnimationCallback, ViewStateAccessor viewStateAccessor);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.LockscreenContentViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.viewmodel.LockscreenContentViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ LockscreenContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(LockscreenContentViewModel lockscreenContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = lockscreenContentViewModel;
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
                    LockscreenAlphaViewModel lockscreenAlphaViewModel = this.this$0.getLockscreenAlphaViewModel();
                    this.label = 1;
                    if (lockscreenAlphaViewModel.activate(this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = LockscreenContentViewModel.this.new AnonymousClass2(continuation);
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
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(LockscreenContentViewModel.this, null), 7);
            LockscreenContentViewModel.this.keyguardTransitionAnimationCallbackDelegator.setDelegate(LockscreenContentViewModel.this.keyguardTransitionAnimationCallback);
            return Unit.INSTANCE;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LockscreenContentViewModel.class, "shadeMode", "getShadeMode()Lcom/android/systemui/shade/shared/model/ShadeMode;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public LockscreenContentViewModel(ShadeModeInteractor shadeModeInteractor, KeyguardTransitionAnimationCallbackDelegator keyguardTransitionAnimationCallbackDelegator, NotificationStackAppearanceInteractor notificationStackAppearanceInteractor, LockscreenAlphaViewModel.Factory factory, KeyguardTransitionAnimationCallback keyguardTransitionAnimationCallback, ViewStateAccessor viewStateAccessor) {
        super(3, null, false);
        this.keyguardTransitionAnimationCallbackDelegator = keyguardTransitionAnimationCallbackDelegator;
        this.notificationStackAppearanceInteractor = notificationStackAppearanceInteractor;
        this.lockscreenAlphaViewModelFactory = factory;
        this.keyguardTransitionAnimationCallback = keyguardTransitionAnimationCallback;
        this.viewStateAccessor = viewStateAccessor;
        this.shadeMode$delegate = hydratedStateOf(shadeModeInteractor.getShadeMode()).provideDelegate(this, $$delegatedProperties[0]);
        LockscreenContentViewModel$$ExternalSyntheticLambda0 lockscreenContentViewModel$$ExternalSyntheticLambda0 = new LockscreenContentViewModel$$ExternalSyntheticLambda0();
        lockscreenContentViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.lockscreenAlphaViewModel$delegate = LazyKt__LazyJVMKt.lazy(lockscreenContentViewModel$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LockscreenAlphaViewModel getLockscreenAlphaViewModel() {
        return (LockscreenAlphaViewModel) this.lockscreenAlphaViewModel$delegate.getValue();
    }

    public final float getAlpha() {
        return getLockscreenAlphaViewModel().getAlpha();
    }

    public final float getNonAuthUIAlpha() {
        return getLockscreenAlphaViewModel().getNonAuthUIAlpha();
    }

    public final ShadeMode getShadeMode() {
        return (ShadeMode) this.shadeMode$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onDeactivated(Continuation continuation) {
        this.keyguardTransitionAnimationCallbackDelegator.setDelegate(null);
        return Unit.INSTANCE;
    }

    public final void setContentAlphaForLockscreenFadeIn(float f) {
        this.notificationStackAppearanceInteractor.setAlphaForLockscreenFadeIn(f);
    }

    public final boolean shouldContentFadeIn(TransitionState.Transition transition) {
        return !Intrinsics.areEqual(getShadeMode(), ShadeMode.Dual.INSTANCE) && transition.isInitiatedByUserInput() && transition.isTransitioning(Scenes.Shade, Scenes.Lockscreen);
    }
}
