package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.dagger.GlanceableHubBlurComponent;
import com.android.systemui.keyguard.domain.interactor.FromGlanceableHubTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import com.android.systemui.scene.shared.model.Scenes;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlanceableHubToAodTransitionViewModel implements DeviceEntryIconTransition, GlanceableHubTransition {
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;
    private final Flow zoomOut;

    public GlanceableHubToAodTransitionViewModel(DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, GlanceableHubBlurComponent.Factory factory) {
        long jM5985getTO_AOD_DURATIONUwyO8pc = FromGlanceableHubTransitionInteractor.Companion.m5985getTO_AOD_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Communal;
        KeyguardState keyguardState = KeyguardState.AOD;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5985getTO_AOD_DURATIONUwyO8pc, companion.create(sceneKey, keyguardState)).setupWithoutSceneContainer(companion.create(KeyguardState.GLANCEABLE_HUB, keyguardState));
        this.transitionAnimation = flowBuilder;
        this.deviceEntryBackgroundViewAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
        Duration.Companion companion2 = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(233, durationUnit);
        long duration2 = DurationKt.toDuration(250, durationUnit);
        final int i = 0;
        this.lockscreenAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration2, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToAodTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i) {
                    case 0:
                        f.floatValue();
                        return f;
                    default:
                        return Float.valueOf(1.0f - f.floatValue());
                }
            }
        }, duration, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, 200);
        final int i2 = 1;
        this.zoomOut = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, 0L, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToAodTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i2) {
                    case 0:
                        f.floatValue();
                        return f;
                    default:
                        return Float.valueOf(1.0f - f.floatValue());
                }
            }
        }, 0L, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, "GLANCEABLE_HUB->AOD: zoomOut", 77);
        this.deviceEntryParentViewAlpha = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled(), new GlanceableHubToAodTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
        this.windowBlurRadius = factory.create(flowBuilder).getBlurProvider().getExitBlurRadius();
    }

    public final Flow getDeviceEntryBackgroundViewAlpha() {
        return this.deviceEntryBackgroundViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getLockscreenAlpha() {
        return this.lockscreenAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public Flow getZoomOut() {
        return this.zoomOut;
    }
}
