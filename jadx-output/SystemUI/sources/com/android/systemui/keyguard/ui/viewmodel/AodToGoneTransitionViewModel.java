package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.systemui.keyguard.domain.interactor.FromAodTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AodToGoneTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryParentViewAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public AodToGoneTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        long jM5969getTO_GONE_DURATIONUwyO8pc = FromAodTransitionInteractor.Companion.m5969getTO_GONE_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.AOD;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5969getTO_GONE_DURATIONUwyO8pc, companion.create(keyguardState, Scenes.Gone)).setupWithoutSceneContainer(companion.create(keyguardState, KeyguardState.GONE));
        this.transitionAnimation = flowBuilder;
        this.deviceEntryParentViewAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(200, DurationUnit.MILLISECONDS);
        AodToGoneTransitionViewModel$$ExternalSyntheticLambda0 aodToGoneTransitionViewModel$$ExternalSyntheticLambda0 = new AodToGoneTransitionViewModel$$ExternalSyntheticLambda0(1);
        aodToGoneTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AodToGoneTransitionViewModel$$ExternalSyntheticLambda1 aodToGoneTransitionViewModel$$ExternalSyntheticLambda1 = new AodToGoneTransitionViewModel$$ExternalSyntheticLambda1(1);
        aodToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        aodToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, aodToGoneTransitionViewModel$$ExternalSyntheticLambda0, 0L, aodToGoneTransitionViewModel$$ExternalSyntheticLambda1, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 212);
    }

    public final Flow notificationAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(200, DurationUnit.MILLISECONDS);
        AodToGoneTransitionViewModel$$ExternalSyntheticLambda0 aodToGoneTransitionViewModel$$ExternalSyntheticLambda0 = new AodToGoneTransitionViewModel$$ExternalSyntheticLambda0(0);
        aodToGoneTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AodToGoneTransitionViewModel$$ExternalSyntheticLambda1 aodToGoneTransitionViewModel$$ExternalSyntheticLambda1 = new AodToGoneTransitionViewModel$$ExternalSyntheticLambda1(0);
        aodToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        aodToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, aodToGoneTransitionViewModel$$ExternalSyntheticLambda0, 0L, aodToGoneTransitionViewModel$$ExternalSyntheticLambda1, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, 212);
    }
}
