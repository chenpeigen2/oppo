package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.OverlayKey;
import com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.statusbar.phone.ScrimState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrimaryBouncerToDreamingTransitionViewModel implements PrimaryBouncerTransition {
    private final Flow bouncerAlpha;
    private final Flow notificationBlurRadius;
    private final Flow scrimAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    public PrimaryBouncerToDreamingTransitionViewModel(BlurConfig blurConfig, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        FromPrimaryBouncerTransitionInteractor.Companion companion = FromPrimaryBouncerTransitionInteractor.Companion;
        long jM6011getTO_DREAMING_DURATIONUwyO8pc = companion.m6011getTO_DREAMING_DURATIONUwyO8pc();
        Edge.Companion companion2 = Edge.Companion;
        OverlayKey overlayKey = Overlays.Bouncer;
        KeyguardState keyguardState = KeyguardState.DREAMING;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM6011getTO_DREAMING_DURATIONUwyO8pc, companion2.create(overlayKey, keyguardState)).setupWithoutSceneContainer(companion2.create(KeyguardState.PRIMARY_BOUNCER, keyguardState));
        this.transitionAnimation = flowBuilder;
        final int i = 0;
        this.bouncerAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, companion.m6011getTO_DREAMING_DURATIONUwyO8pc(), new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i) {
                    case 0:
                        return Float.valueOf(1.0f - f.floatValue());
                    default:
                        return Float.valueOf(ScrimState.BOUNCER.getBehindAlpha() * (1.0f - f.floatValue()));
                }
            }
        }, 0L, null, null, null, null, null, 252);
        PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda1 primaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda1 = new PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda1();
        primaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda1.f$0 = blurConfig;
        primaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda2 primaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda2 = new PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda2();
        primaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda2.f$0 = blurConfig;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, 0L, primaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda1, null, null, primaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda2, 221);
        this.notificationBlurRadius = flowBuilder.immediatelyTransitionTo(blurConfig.getMinBlurRadiusPx());
        final int i2 = 1;
        Flow flowM6021sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, companion.m6011getTO_DREAMING_DURATIONUwyO8pc(), new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i2) {
                    case 0:
                        return Float.valueOf(1.0f - f.floatValue());
                    default:
                        return Float.valueOf(ScrimState.BOUNCER.getBehindAlpha() * (1.0f - f.floatValue()));
                }
            }
        }, 0L, null, new PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda4(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 204);
        PrimaryBouncerToDreamingTransitionViewModel$special$$inlined$map$1 primaryBouncerToDreamingTransitionViewModel$special$$inlined$map$1 = new PrimaryBouncerToDreamingTransitionViewModel$special$$inlined$map$1();
        primaryBouncerToDreamingTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowM6021sharedFlow74qcysc$default;
        VarHandle.storeStoreFence();
        this.scrimAlpha = primaryBouncerToDreamingTransitionViewModel$special$$inlined$map$1;
    }

    public final Flow getBouncerAlpha() {
        return this.bouncerAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public Flow getNotificationBlurRadius() {
        return this.notificationBlurRadius;
    }

    public final Flow getScrimAlpha() {
        return this.scrimAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }
}
