package com.android.systemui.keyguard.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.domain.interactor.OnBootTransitionInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.util.kotlin.Utils;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WindowManagerLockscreenVisibilityInteractor {
    public static final Companion Companion = new Companion();
    private static final Set<SceneKey> shadeScenes = SetsKt__SetsKt.setOf((Object[]) new SceneKey[]{Scenes.Shade, Scenes.QuickSettings});
    private final Flow aodVisibility;
    private final Flow defaultSurfaceBehindVisibility;
    private final Lazy deviceEntryInteractor;
    private final Flow goneToLockscreenLsVisibility;
    private final kotlin.Lazy isDeviceEntered$delegate;
    private final kotlin.Lazy isDeviceNotEntered$delegate;
    private final KeyguardInteractor keyguardInteractor;
    private final StateFlow lockscreenVisibility;
    private final Flow lockscreenVisibilityLegacy;
    private final Flow lockscreenVisibilityWithScenes;
    private final OnBootTransitionInteractor onBootTransitionInteractor;
    private final Lazy sceneBackInteractor;
    private final CoroutineScope scope;
    private final Flow surfaceBehindVisibility;
    private final Flow transitionSpecificSurfaceBehindVisibility;
    private final Flow usingKeyguardGoingAwayAnimation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public static WindowManagerLockscreenVisibilityInteractor$isDeviceNotEntered_delegate$lambda$3$$inlined$map$1 $r8$lambda$b_uFWc2sGfzwkut6aFPz8Huyl_M(WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor) {
        StateFlow stateFlow = (StateFlow) windowManagerLockscreenVisibilityInteractor.isDeviceEntered$delegate.getValue();
        WindowManagerLockscreenVisibilityInteractor$isDeviceNotEntered_delegate$lambda$3$$inlined$map$1 windowManagerLockscreenVisibilityInteractor$isDeviceNotEntered_delegate$lambda$3$$inlined$map$1 = new WindowManagerLockscreenVisibilityInteractor$isDeviceNotEntered_delegate$lambda$3$$inlined$map$1(0);
        windowManagerLockscreenVisibilityInteractor$isDeviceNotEntered_delegate$lambda$3$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        return windowManagerLockscreenVisibilityInteractor$isDeviceNotEntered_delegate$lambda$3$$inlined$map$1;
    }

    public WindowManagerLockscreenVisibilityInteractor(KeyguardInteractor keyguardInteractor, KeyguardTransitionRepository keyguardTransitionRepository, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardSurfaceBehindInteractor keyguardSurfaceBehindInteractor, FromLockscreenTransitionInteractor fromLockscreenTransitionInteractor, FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor, FromAlternateBouncerTransitionInteractor fromAlternateBouncerTransitionInteractor, NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor, Lazy lazy, Lazy lazy2, Lazy lazy3, KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor, Lazy lazy4, PowerInteractor powerInteractor, CoroutineScope coroutineScope, OnBootTransitionInteractor onBootTransitionInteractor) {
        this.keyguardInteractor = keyguardInteractor;
        this.sceneBackInteractor = lazy2;
        this.deviceEntryInteractor = lazy3;
        this.scope = coroutineScope;
        this.onBootTransitionInteractor = onBootTransitionInteractor;
        SceneKey sceneKey = Scenes.Gone;
        KeyguardState keyguardState = KeyguardState.GONE;
        this.defaultSurfaceBehindVisibility = FlowKt.combine(keyguardTransitionInteractor.isFinishedIn(sceneKey, keyguardState), keyguardWakeDirectlyToGoneInteractor.getCanWakeDirectlyToGone(), new WindowManagerLockscreenVisibilityInteractor$defaultSurfaceBehindVisibility$1(3, null));
        this.transitionSpecificSurfaceBehindVisibility = FlowKt.distinctUntilChanged(FlowKt.transformLatest(keyguardTransitionInteractor.getStartedKeyguardTransitionStep(), new WindowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$1(null, fromLockscreenTransitionInteractor, fromPrimaryBouncerTransitionInteractor, fromAlternateBouncerTransitionInteractor)));
        int i = 0;
        WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0 windowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0 = new WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0(i);
        windowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isDeviceEntered$delegate = LazyKt__LazyJVMKt.lazy(windowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0);
        WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0 windowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda02 = new WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0(1);
        windowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.isDeviceNotEntered$delegate = LazyKt__LazyJVMKt.lazy(windowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda02);
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.transformLatest(keyguardTransitionInteractor.isInTransition(), new WindowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$2(this, null)));
        this.surfaceBehindVisibility = flowDistinctUntilChanged;
        Edge.Companion companion = Edge.Companion;
        this.usingKeyguardGoingAwayAnimation = FlowKt.distinctUntilChanged(FlowKt.combine(keyguardTransitionInteractor.isInTransition(companion.create((KeyguardState) null, sceneKey), Edge.Companion.create$default(companion, null, keyguardState, 1)), keyguardTransitionInteractor.isFinishedIn(sceneKey, keyguardState), keyguardSurfaceBehindInteractor.isAnimatingSurface(), notificationLaunchAnimationInteractor.isLaunchAnimationRunning(), new WindowManagerLockscreenVisibilityInteractor$usingKeyguardGoingAwayAnimation$2(5, null)));
        StateFlow detailedWakefulness = powerInteractor.getDetailedWakefulness();
        WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1 windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1();
        windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = detailedWakefulness;
        windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.goneToLockscreenLsVisibility = FlowKt.distinctUntilChanged(windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1);
        this.lockscreenVisibilityWithScenes = LatestConflatedKt.flatMapLatestConflated(((DeviceProvisioningInteractor) lazy4.get()).isDeviceProvisioned(), new WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1(lazy, keyguardWakeDirectlyToGoneInteractor, this, null));
        Flow flowCombine = FlowKt.combine(keyguardTransitionInteractor.getCurrentKeyguardState(), keyguardTransitionInteractor.getStartedStepWithPrecedingStep(), keyguardWakeDirectlyToGoneInteractor.getCanWakeDirectlyToGone(), flowDistinctUntilChanged, new WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityLegacy$1(5, Utils.Companion, Utils.Companion.class, "toQuad", "toQuad(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/android/systemui/util/kotlin/Quad;", 4));
        WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$2 windowManagerLockscreenVisibilityInteractor$special$$inlined$map$2 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$2();
        windowManagerLockscreenVisibilityInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = flowCombine;
        windowManagerLockscreenVisibilityInteractor$special$$inlined$map$2.$transitionRepository$inlined = keyguardTransitionRepository;
        windowManagerLockscreenVisibilityInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.lockscreenVisibilityLegacy = windowManagerLockscreenVisibilityInteractor$special$$inlined$map$2;
        this.lockscreenVisibility = FlowKt.stateIn(FlowKt.distinctUntilChangedBy(windowManagerLockscreenVisibilityInteractor$special$$inlined$map$2, new WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda2()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), TuplesKt.to(Boolean.valueOf(onBootTransitionInteractor.showLockscreenOnBoot()), "initial value"));
        Flow flowTransitionValue = keyguardTransitionInteractor.transitionValue(KeyguardState.AOD);
        WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$3 windowManagerLockscreenVisibilityInteractor$special$$inlined$map$3 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$3(i);
        windowManagerLockscreenVisibilityInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = flowTransitionValue;
        VarHandle.storeStoreFence();
        this.aodVisibility = FlowKt.distinctUntilChanged(windowManagerLockscreenVisibilityInteractor$special$$inlined$map$3);
    }

    public static final Flow access$isDeviceNotEntered(WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor) {
        return (Flow) windowManagerLockscreenVisibilityInteractor.isDeviceNotEntered$delegate.getValue();
    }

    @Deprecated
    private static /* synthetic */ void getLockscreenVisibilityLegacy$annotations() {
    }

    public final Flow getAodVisibility() {
        return this.aodVisibility;
    }

    public final StateFlow getLockscreenVisibility() {
        return this.lockscreenVisibility;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final Flow getSurfaceBehindVisibility() {
        return this.surfaceBehindVisibility;
    }

    public final Flow getUsingKeyguardGoingAwayAnimation() {
        return this.usingKeyguardGoingAwayAnimation;
    }
}
