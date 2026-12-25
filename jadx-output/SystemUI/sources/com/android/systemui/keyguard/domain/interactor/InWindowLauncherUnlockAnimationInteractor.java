package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.repository.InWindowLauncherUnlockAnimationRepository;
import com.android.systemui.keyguard.data.repository.KeyguardSurfaceBehindRepository;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.shared.system.smartspace.SmartspaceState;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class InWindowLauncherUnlockAnimationInteractor {
    private final ActivityManagerWrapper activityManager;
    private final CoroutineScope backgroundScope;
    private final InWindowLauncherUnlockAnimationRepository repository;
    private final StateFlow shouldStartInWindowAnimation;
    private final StateFlow startedUnlockAnimation;
    private final StateFlow transitioningToGoneWithInWindowAnimation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ KeyguardTransitionInteractor $transitionInteractor;
        int label;
        final /* synthetic */ InWindowLauncherUnlockAnimationInteractor this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C02091 implements FlowCollector {
            public /* synthetic */ InWindowLauncherUnlockAnimationInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                if (!((Boolean) obj).booleanValue()) {
                    InWindowLauncherUnlockAnimationInteractor.access$updateIsLauncherUnderneath(this.this$0);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardTransitionInteractor keyguardTransitionInteractor, InWindowLauncherUnlockAnimationInteractor inWindowLauncherUnlockAnimationInteractor, Continuation continuation) {
            super(2, continuation);
            this.$transitionInteractor = keyguardTransitionInteractor;
            this.this$0 = inWindowLauncherUnlockAnimationInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$transitionInteractor, this.this$0, continuation);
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
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.$transitionInteractor.isCurrentlyIn(Scenes.Gone, KeyguardState.GONE));
                InWindowLauncherUnlockAnimationInteractor inWindowLauncherUnlockAnimationInteractor = this.this$0;
                C02091 c02091 = new C02091();
                c02091.this$0 = inWindowLauncherUnlockAnimationInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDistinctUntilChanged.collect(c02091, this) == coroutine_suspended) {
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

    public InWindowLauncherUnlockAnimationInteractor(InWindowLauncherUnlockAnimationRepository inWindowLauncherUnlockAnimationRepository, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, KeyguardTransitionInteractor keyguardTransitionInteractor, Lazy lazy, ActivityManagerWrapper activityManagerWrapper, KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor) {
        this.repository = inWindowLauncherUnlockAnimationRepository;
        this.backgroundScope = coroutineScope2;
        this.activityManager = activityManagerWrapper;
        this.startedUnlockAnimation = FlowKt.asStateFlow(inWindowLauncherUnlockAnimationRepository.getStartedUnlockAnimation());
        Edge.Companion companion = Edge.Companion;
        Flow flowIsInTransition = keyguardTransitionInteractor.isInTransition(companion.create((KeyguardState) null, Scenes.Gone), Edge.Companion.create$default(companion, null, KeyguardState.GONE, 1));
        InWindowLauncherUnlockAnimationInteractor$special$$inlined$map$1 inWindowLauncherUnlockAnimationInteractor$special$$inlined$map$1 = new InWindowLauncherUnlockAnimationInteractor$special$$inlined$map$1();
        inWindowLauncherUnlockAnimationInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIsInTransition;
        inWindowLauncherUnlockAnimationInteractor$special$$inlined$map$1.$wakeDirectlyToGoneInteractor$inlined = keyguardWakeDirectlyToGoneInteractor;
        inWindowLauncherUnlockAnimationInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion2 = SharingStarted.Companion;
        SharingStarted eagerly = companion2.getEagerly();
        Boolean bool = Boolean.FALSE;
        StateFlow stateFlowStateIn = FlowKt.stateIn(inWindowLauncherUnlockAnimationInteractor$special$$inlined$map$1, coroutineScope, eagerly, bool);
        this.transitioningToGoneWithInWindowAnimation = stateFlowStateIn;
        this.shouldStartInWindowAnimation = FlowKt.stateIn(FlowKt.combine(stateFlowStateIn, ((KeyguardSurfaceBehindRepository) lazy.get()).isSurfaceRemoteAnimationTargetAvailable(), new InWindowLauncherUnlockAnimationInteractor$shouldStartInWindowAnimation$1(3, null)), coroutineScope, companion2.getEagerly(), bool);
        BuildersKt.launch$default(coroutineScope2, null, null, new AnonymousClass1(keyguardTransitionInteractor, this, null), 3);
    }

    public static final void access$updateIsLauncherUnderneath(InWindowLauncherUnlockAnimationInteractor inWindowLauncherUnlockAnimationInteractor) {
        BuildersKt.launch$default(inWindowLauncherUnlockAnimationInteractor.backgroundScope, null, null, new InWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1(inWindowLauncherUnlockAnimationInteractor, null), 3);
    }

    public final CoroutineScope getBackgroundScope() {
        return this.backgroundScope;
    }

    public final StateFlow getShouldStartInWindowAnimation() {
        return this.shouldStartInWindowAnimation;
    }

    public final StateFlow getStartedUnlockAnimation() {
        return this.startedUnlockAnimation;
    }

    public final StateFlow getTransitioningToGoneWithInWindowAnimation() {
        return this.transitioningToGoneWithInWindowAnimation;
    }

    public final boolean isLauncherUnderneath() {
        return ((Boolean) this.repository.isLauncherUnderneath().getValue()).booleanValue();
    }

    public final void setLauncherActivityClass(String str) {
        this.repository.setLauncherActivityClass(str);
    }

    public final void setLauncherSmartspaceState(SmartspaceState smartspaceState) {
        this.repository.setLauncherSmartspaceState(smartspaceState);
    }

    public final void setManualUnlockAmount(float f) {
        this.repository.setManualUnlockAmount(Float.valueOf(f));
    }

    public final void setStartedUnlockAnimation(boolean z) {
        this.repository.setStartedUnlockAnimation(z);
    }
}
