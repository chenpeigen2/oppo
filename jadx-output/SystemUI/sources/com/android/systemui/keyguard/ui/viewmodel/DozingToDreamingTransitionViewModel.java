package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.systemui.keyguard.domain.interactor.FromDozingTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.scene.shared.model.Scenes;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DozingToDreamingTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final Flow nonAuthUIAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public DozingToDreamingTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        FromDozingTransitionInteractor.Companion companion = FromDozingTransitionInteractor.Companion;
        long jM5973getTO_DREAMING_DURATIONUwyO8pc = companion.m5973getTO_DREAMING_DURATIONUwyO8pc();
        Edge.Companion companion2 = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.DOZING;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5973getTO_DREAMING_DURATIONUwyO8pc, companion2.create(keyguardState, Scenes.Dream)).setupWithoutSceneContainer(companion2.create(keyguardState, KeyguardState.DREAMING));
        this.transitionAnimation = flowBuilder;
        this.lockscreenAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
        this.nonAuthUIAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, companion.m5973getTO_DREAMING_DURATIONUwyO8pc(), new DozingToDreamingTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, 204);
        this.deviceEntryParentViewAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getLockscreenAlpha() {
        return this.lockscreenAlpha;
    }

    public final Flow getNonAuthUIAlpha() {
        return this.nonAuthUIAlpha;
    }
}
