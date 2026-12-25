package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenToOccludedTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenTranslationY;
    private final Flow shortcutsAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public LockscreenToOccludedTransitionViewModel(ConfigurationInteractor configurationInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        long jM6001getTO_OCCLUDED_DURATIONUwyO8pc = FromLockscreenTransitionInteractor.Companion.m6001getTO_OCCLUDED_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM6001getTO_OCCLUDED_DURATIONUwyO8pc, companion.create(keyguardState, Scenes.Occluded)).setupWithoutSceneContainer(companion.create(keyguardState, KeyguardState.OCCLUDED));
        this.transitionAnimation = flowBuilder;
        Duration.Companion companion2 = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        final int i = 0;
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, DurationKt.toDuration(250, durationUnit), new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i) {
                    case 0:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    default:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                }
            }
        }, null, new LockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda1(), new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(0), 204);
        this.lockscreenTranslationY = FlowKt.transformLatest(configurationInteractor.dimensionPixelSize(R.dimen.lockscreen_to_occluded_transition_lockscreen_translation_y), new LockscreenToOccludedTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
        final int i2 = 1;
        this.deviceEntryParentViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, DurationKt.toDuration(250, durationUnit), new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i2) {
                    case 0:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    default:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                }
            }
        }, null, new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(0), null, 236);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getLockscreenTranslationY() {
        return this.lockscreenTranslationY;
    }

    public final Flow getShortcutsAlpha() {
        return this.shortcutsAlpha;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(250, DurationUnit.MILLISECONDS);
        LockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda3 lockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda3 = new LockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda3();
        lockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda3.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        LockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda4 lockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda4 = new LockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda4();
        lockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda4.f$0 = ref$FloatRef;
        lockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda4.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, duration, lockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda3, lockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda4, null, null, 244);
    }
}
