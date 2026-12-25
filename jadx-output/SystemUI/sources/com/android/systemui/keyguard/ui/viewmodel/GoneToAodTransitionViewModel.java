package com.android.systemui.keyguard.ui.viewmodel;

import android.view.animation.Interpolator;
import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.app.animation.Interpolators;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.FromGoneTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GoneToAodTransitionViewModel implements DeviceEntryIconTransition {
    private final KeyguardTransitionAnimationFlow animationFlow;
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow enterFromTopAnimationAlpha;
    private final Flow notificationAlpha;
    private final PowerInteractor powerInteractor;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public GoneToAodTransitionViewModel(DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, PowerInteractor powerInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        this.powerInteractor = powerInteractor;
        this.animationFlow = keyguardTransitionAnimationFlow;
        long jM5989getTO_AOD_DURATIONUwyO8pc = FromGoneTransitionInteractor.Companion.m5989getTO_AOD_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Gone;
        KeyguardState keyguardState = KeyguardState.AOD;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5989getTO_AOD_DURATIONUwyO8pc, companion.create(sceneKey, keyguardState)).setupWithoutSceneContainer(companion.create(KeyguardState.GONE, keyguardState));
        this.transitionAnimation = flowBuilder;
        Duration.Companion companion2 = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        final int i = 0;
        this.notificationAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(200, durationUnit), new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.GoneToAodTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i) {
                    case 0:
                        return Float.valueOf(1.0f - f.floatValue());
                    default:
                        f.floatValue();
                        return f;
                }
            }
        }, 0L, null, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, 220);
        long duration = DurationKt.toDuration(700, durationUnit);
        long duration2 = DurationKt.toDuration(400, durationUnit);
        final int i2 = 1;
        this.enterFromTopAnimationAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration2, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.GoneToAodTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i2) {
                    case 0:
                        return Float.valueOf(1.0f - f.floatValue());
                    default:
                        f.floatValue();
                        return f;
                }
            }
        }, duration, null, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, 216);
        this.deviceEntryBackgroundViewAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
        this.deviceEntryParentViewAlpha = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled(), new GoneToAodTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
    }

    public final Flow enterFromSideTranslationX(int i) {
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(500, durationUnit);
        long duration2 = DurationKt.toDuration(600, durationUnit);
        Interpolator interpolator = Interpolators.EMPHASIZED_DECELERATE;
        GoneToAodTransitionViewModel$$ExternalSyntheticLambda0 goneToAodTransitionViewModel$$ExternalSyntheticLambda0 = new GoneToAodTransitionViewModel$$ExternalSyntheticLambda0(0);
        goneToAodTransitionViewModel$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        return FlowKt.flow(new GoneToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1(KeyguardTransitionAnimationFlow.FlowBuilder.m6023sharedFlowWithState74qcysc$default(flowBuilder, duration2, goneToAodTransitionViewModel$$ExternalSyntheticLambda0, duration, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), interpolator, 152), null, this));
    }

    public final Flow enterFromTopTranslationY(int i) {
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(600, durationUnit);
        long duration2 = DurationKt.toDuration(500, durationUnit);
        Interpolator interpolator = Interpolators.EMPHASIZED_DECELERATE;
        GoneToAodTransitionViewModel$$ExternalSyntheticLambda0 goneToAodTransitionViewModel$$ExternalSyntheticLambda0 = new GoneToAodTransitionViewModel$$ExternalSyntheticLambda0(1);
        goneToAodTransitionViewModel$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        return FlowKt.flow(new GoneToAodTransitionViewModel$enterFromTopTranslationY$$inlined$transform$1(FlowKt.merge(SetsKt__SetsKt.mutableSetOf(KeyguardTransitionAnimationFlow.FlowBuilder.m6023sharedFlowWithState74qcysc$default(flowBuilder, duration2, goneToAodTransitionViewModel$$ExternalSyntheticLambda0, duration, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), interpolator, 152))), null, this));
    }

    public final Flow getDeviceEntryBackgroundViewAlpha() {
        return this.deviceEntryBackgroundViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getEnterFromTopAnimationAlpha() {
        return this.enterFromTopAnimationAlpha;
    }

    public final Flow getNotificationAlpha() {
        return this.notificationAlpha;
    }
}
