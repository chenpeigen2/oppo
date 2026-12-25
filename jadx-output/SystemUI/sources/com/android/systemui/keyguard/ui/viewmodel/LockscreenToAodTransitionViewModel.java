package com.android.systemui.keyguard.ui.viewmodel;

import android.view.animation.Interpolator;
import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.app.animation.Interpolators;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockscreenToAodTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlphaOnFold;
    private final Flow notificationAlphaOnFold;
    private final PowerInteractor powerInteractor;
    private final Flow shortcutsAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimationOnFold;

    public LockscreenToAodTransitionViewModel(DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, PowerInteractor powerInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        this.powerInteractor = powerInteractor;
        FromLockscreenTransitionInteractor.Companion companion = FromLockscreenTransitionInteractor.Companion;
        long jM5995getTO_AOD_DURATIONUwyO8pc = companion.m5995getTO_AOD_DURATIONUwyO8pc();
        Edge.Companion companion2 = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardState keyguardState2 = KeyguardState.AOD;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM6020setupVtjQ1oo = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5995getTO_AOD_DURATIONUwyO8pc, companion2.create(keyguardState, keyguardState2));
        this.transitionAnimation = flowBuilderM6020setupVtjQ1oo;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM6020setupVtjQ1oo2 = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(companion.m5996getTO_AOD_FOLD_DURATIONUwyO8pc(), companion2.create(keyguardState, keyguardState2));
        this.transitionAnimationOnFold = flowBuilderM6020setupVtjQ1oo2;
        Duration.Companion companion3 = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        this.deviceEntryBackgroundViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilderM6020setupVtjQ1oo, DurationKt.toDuration(300, durationUnit), new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda3(), null, new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(0), new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(0), 204);
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilderM6020setupVtjQ1oo, DurationKt.toDuration(250, durationUnit), new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(1), 0L, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 204);
        this.lockscreenAlphaOnFold = FlowKt.flow(new LockscreenToAodTransitionViewModel$special$$inlined$transform$1(KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilderM6020setupVtjQ1oo2, DurationKt.toDuration(500, durationUnit), new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(2), DurationKt.toDuration(600, durationUnit), null, null, null, null, null, 248), null, this));
        this.notificationAlphaOnFold = FlowKt.flow(new LockscreenToAodTransitionViewModel$special$$inlined$transform$2(KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilderM6020setupVtjQ1oo2, DurationKt.toDuration(Transitions.TRANSIT_DESKTOP_MODE_TYPES, durationUnit), new DozingToGoneTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, 220), null, this));
        this.deviceEntryParentViewAlpha = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled(), new LockscreenToAodTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
    }

    public final Flow enterFromSideTranslationX(int i) {
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimationOnFold;
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(600, durationUnit);
        long duration2 = DurationKt.toDuration(500, durationUnit);
        Interpolator interpolator = Interpolators.EMPHASIZED_DECELERATE;
        LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda0 lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda0 = new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda0();
        lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        return FlowKt.flow(new LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1(KeyguardTransitionAnimationFlow.FlowBuilder.m6023sharedFlowWithState74qcysc$default(flowBuilder, duration2, lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda0, duration, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), interpolator, 152), null, this));
    }

    public final Flow getDeviceEntryBackgroundViewAlpha() {
        return this.deviceEntryBackgroundViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getLockscreenAlphaOnFold() {
        return this.lockscreenAlphaOnFold;
    }

    public final Flow getNotificationAlphaOnFold() {
        return this.notificationAlphaOnFold;
    }

    public final Flow getShortcutsAlpha() {
        return this.shortcutsAlpha;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
        LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda1 lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda1 = new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda1();
        lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda2 lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda2 = new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda2();
        lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda2.f$0 = ref$FloatRef;
        lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda2.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return FlowKt.flow(new LockscreenToAodTransitionViewModel$lockscreenAlpha$$inlined$transform$1(KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda1, 0L, lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda2, null, null, null, null, 244), null, this));
    }
}
