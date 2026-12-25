package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import java.lang.invoke.VarHandle;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrimaryBouncerToOccludedTransitionViewModel implements PrimaryBouncerTransition {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PrimaryBouncerToOccludedTransitionViewModel";
    private final Flow notificationBlurRadius;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PrimaryBouncerToOccludedTransitionViewModel(BlurConfig blurConfig, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, ShadeInteractor shadeInteractor, ShadeModeInteractor shadeModeInteractor, HeadsUpManager headsUpManager) {
        long jM6016getTO_OCCLUDED_DURATIONUwyO8pc = FromPrimaryBouncerTransitionInteractor.Companion.m6016getTO_OCCLUDED_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM6016getTO_OCCLUDED_DURATIONUwyO8pc, companion.getINVALID()).setupWithoutSceneContainer(companion.create(KeyguardState.PRIMARY_BOUNCER, KeyguardState.OCCLUDED));
        this.transitionAnimation = flowBuilder;
        Duration.Companion companion2 = Duration.Companion;
        long duration = DurationKt.toDuration(1, DurationUnit.MILLISECONDS);
        PrimaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0 primaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0 = new PrimaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0();
        primaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0.f$0 = shadeModeInteractor;
        primaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0.f$1 = shadeInteractor;
        primaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0.f$2 = headsUpManager;
        primaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0.f$3 = blurConfig;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, duration, primaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0, null, null, null, 252);
        this.notificationBlurRadius = flowBuilder.immediatelyTransitionTo(0.0f);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public Flow getNotificationBlurRadius() {
        return this.notificationBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }
}
