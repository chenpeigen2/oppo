package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.systemui.keyguard.domain.interactor.FromAodTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.FromDozingTransitionInteractor;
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
public final class DozingToOccludedTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryParentViewAlpha;
    private final Flow nonAuthUIAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public DozingToOccludedTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        long jM5971getTO_OCCLUDED_DURATIONUwyO8pc = FromAodTransitionInteractor.Companion.m5971getTO_OCCLUDED_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.DOZING;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5971getTO_OCCLUDED_DURATIONUwyO8pc, companion.create(keyguardState, Scenes.Occluded)).setupWithoutSceneContainer(companion.create(keyguardState, KeyguardState.OCCLUDED));
        this.transitionAnimation = flowBuilder;
        this.nonAuthUIAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, FromDozingTransitionInteractor.Companion.m5977getTO_OCCLUDED_DURATIONUwyO8pc(), new DozingToDreamingTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, 204);
        this.deviceEntryParentViewAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getNonAuthUIAlpha() {
        return this.nonAuthUIAlpha;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(250, durationUnit);
        long duration2 = DurationKt.toDuration(0, durationUnit);
        DozingToOccludedTransitionViewModel$$ExternalSyntheticLambda0 dozingToOccludedTransitionViewModel$$ExternalSyntheticLambda0 = new DozingToOccludedTransitionViewModel$$ExternalSyntheticLambda0();
        dozingToOccludedTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        DozingToOccludedTransitionViewModel$$ExternalSyntheticLambda1 dozingToOccludedTransitionViewModel$$ExternalSyntheticLambda1 = new DozingToOccludedTransitionViewModel$$ExternalSyntheticLambda1();
        dozingToOccludedTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        dozingToOccludedTransitionViewModel$$ExternalSyntheticLambda1.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, dozingToOccludedTransitionViewModel$$ExternalSyntheticLambda0, duration2, dozingToOccludedTransitionViewModel$$ExternalSyntheticLambda1, null, null, null, null, 240);
    }
}
