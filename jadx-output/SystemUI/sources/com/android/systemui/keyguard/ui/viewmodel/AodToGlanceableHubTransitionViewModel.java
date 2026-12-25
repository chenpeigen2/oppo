package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.systemui.keyguard.dagger.GlanceableHubBlurComponent;
import com.android.systemui.keyguard.domain.interactor.FromAodTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AodToGlanceableHubTransitionViewModel implements DeviceEntryIconTransition, GlanceableHubTransition {
    private final Flow deviceEntryParentViewAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;
    private final Flow zoomOut;

    public AodToGlanceableHubTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, GlanceableHubBlurComponent.Factory factory) {
        long jM5968getTO_GLANCEABLE_HUB_DURATIONUwyO8pc = FromAodTransitionInteractor.Companion.m5968getTO_GLANCEABLE_HUB_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.AOD;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5968getTO_GLANCEABLE_HUB_DURATIONUwyO8pc, companion.create(keyguardState, Scenes.Communal)).setupWithoutSceneContainer(companion.create(keyguardState, KeyguardState.GLANCEABLE_HUB));
        this.transitionAnimation = flowBuilder;
        this.deviceEntryParentViewAlpha = flowBuilder.immediatelyTransitionTo(1.0f);
        this.zoomOut = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, 0L, new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, 205);
        this.windowBlurRadius = factory.create(flowBuilder).getBlurProvider().getEnterBlurRadius();
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public Flow getZoomOut() {
        return this.zoomOut;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(250, durationUnit);
        long duration2 = DurationKt.toDuration(100, durationUnit);
        AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1 aodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1 = new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1();
        aodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2 aodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2 = new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2();
        aodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2.f$0 = ref$FloatRef;
        aodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, aodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1, duration2, aodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda2, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 208);
    }
}
