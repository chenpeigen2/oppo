package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.R;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.FromOccludedTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OccludedToLockscreenTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final Flow lockscreenTranslationY;
    private final Flow shortcutsAlpha;
    private final Flow statusBarAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public OccludedToLockscreenTransitionViewModel(DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, ConfigurationInteractor configurationInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor) {
        FromOccludedTransitionInteractor.Companion companion = FromOccludedTransitionInteractor.Companion;
        long jM6007getTO_LOCKSCREEN_DURATIONUwyO8pc = companion.m6007getTO_LOCKSCREEN_DURATIONUwyO8pc();
        Edge.Companion companion2 = Edge.Companion;
        SceneKey sceneKey = Scenes.Occluded;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM6007getTO_LOCKSCREEN_DURATIONUwyO8pc, companion2.create(sceneKey, keyguardState)).setupWithoutSceneContainer(companion2.create(KeyguardState.OCCLUDED, keyguardState));
        this.transitionAnimation = flowBuilder;
        this.lockscreenTranslationY = FlowKt.transformLatest(configurationInteractor.dimensionPixelSize(R.dimen.occluded_to_lockscreen_transition_lockscreen_translation_y), new OccludedToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
        Duration.Companion companion3 = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        final int i = 0;
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(250, durationUnit), new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.OccludedToLockscreenTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = i;
                Float f = (Float) obj;
                f.floatValue();
                return f;
            }
        }, 0L, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, null, 236);
        final int i2 = 1;
        Flow flowM6021sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(250, durationUnit), new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.OccludedToLockscreenTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i22 = i2;
                Float f = (Float) obj;
                f.floatValue();
                return f;
            }
        }, DurationKt.toDuration(233, durationUnit), null, null, null, null, null, 248);
        Flow flowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(keyguardInteractor.isKeyguardOccluded());
        OccludedToLockscreenTransitionViewModel$special$$inlined$filter$1 occludedToLockscreenTransitionViewModel$special$$inlined$filter$1 = new OccludedToLockscreenTransitionViewModel$special$$inlined$filter$1();
        occludedToLockscreenTransitionViewModel$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowPairwise;
        occludedToLockscreenTransitionViewModel$special$$inlined$filter$1.$keyguardTransitionInteractor$inlined = keyguardTransitionInteractor;
        VarHandle.storeStoreFence();
        OccludedToLockscreenTransitionViewModel$special$$inlined$map$1 occludedToLockscreenTransitionViewModel$special$$inlined$map$1 = new OccludedToLockscreenTransitionViewModel$special$$inlined$map$1();
        occludedToLockscreenTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = occludedToLockscreenTransitionViewModel$special$$inlined$filter$1;
        VarHandle.storeStoreFence();
        this.lockscreenAlpha = FlowKt.merge(flowM6021sharedFlow74qcysc$default, occludedToLockscreenTransitionViewModel$special$$inlined$map$1);
        this.statusBarAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, companion.m6007getTO_LOCKSCREEN_DURATIONUwyO8pc(), new DozingToGoneTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new OccludedToLockscreenTransitionViewModel$$ExternalSyntheticLambda2(), new OccludedToLockscreenTransitionViewModel$$ExternalSyntheticLambda2(), null, null, 204);
        this.deviceEntryBackgroundViewAlpha = flowBuilder.immediatelyTransitionTo(1.0f);
        final int i3 = 2;
        this.deviceEntryParentViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(250, durationUnit), new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.OccludedToLockscreenTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i22 = i3;
                Float f = (Float) obj;
                f.floatValue();
                return f;
            }
        }, DurationKt.toDuration(233, durationUnit), null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, null, 232);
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

    public final Flow getLockscreenTranslationY() {
        return this.lockscreenTranslationY;
    }

    public final Flow getShortcutsAlpha() {
        return this.shortcutsAlpha;
    }

    public final Flow getStatusBarAlpha() {
        return this.statusBarAlpha;
    }
}
