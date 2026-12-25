package com.android.systemui.keyguard.ui.transitions;

import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlanceableHubBlurProvider {
    private final Flow enterBlurRadius;
    private final Flow exitBlurRadius;
    public boolean wasInEditModeAtStart;

    public GlanceableHubBlurProvider(KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder, BlurConfig blurConfig, CommunalSceneInteractor communalSceneInteractor) {
        GlanceableHubBlurProvider$$ExternalSyntheticLambda0 glanceableHubBlurProvider$$ExternalSyntheticLambda0 = new GlanceableHubBlurProvider$$ExternalSyntheticLambda0(0);
        glanceableHubBlurProvider$$ExternalSyntheticLambda0.f$0 = this;
        glanceableHubBlurProvider$$ExternalSyntheticLambda0.f$1 = blurConfig;
        VarHandle.storeStoreFence();
        GlanceableHubBlurProvider$$ExternalSyntheticLambda1 glanceableHubBlurProvider$$ExternalSyntheticLambda1 = new GlanceableHubBlurProvider$$ExternalSyntheticLambda1(0);
        glanceableHubBlurProvider$$ExternalSyntheticLambda1.f$0 = this;
        glanceableHubBlurProvider$$ExternalSyntheticLambda1.f$1 = communalSceneInteractor;
        glanceableHubBlurProvider$$ExternalSyntheticLambda1.f$2 = blurConfig;
        VarHandle.storeStoreFence();
        GlanceableHubBlurProvider$$ExternalSyntheticLambda2 glanceableHubBlurProvider$$ExternalSyntheticLambda2 = new GlanceableHubBlurProvider$$ExternalSyntheticLambda2(0);
        glanceableHubBlurProvider$$ExternalSyntheticLambda2.f$0 = this;
        glanceableHubBlurProvider$$ExternalSyntheticLambda2.f$1 = blurConfig;
        VarHandle.storeStoreFence();
        GlanceableHubBlurProvider$$ExternalSyntheticLambda3 glanceableHubBlurProvider$$ExternalSyntheticLambda3 = new GlanceableHubBlurProvider$$ExternalSyntheticLambda3(0);
        glanceableHubBlurProvider$$ExternalSyntheticLambda3.f$0 = blurConfig;
        VarHandle.storeStoreFence();
        this.exitBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, 0L, glanceableHubBlurProvider$$ExternalSyntheticLambda0, 0L, glanceableHubBlurProvider$$ExternalSyntheticLambda1, glanceableHubBlurProvider$$ExternalSyntheticLambda2, glanceableHubBlurProvider$$ExternalSyntheticLambda3, null, null, 197);
        GlanceableHubBlurProvider$$ExternalSyntheticLambda0 glanceableHubBlurProvider$$ExternalSyntheticLambda02 = new GlanceableHubBlurProvider$$ExternalSyntheticLambda0(1);
        glanceableHubBlurProvider$$ExternalSyntheticLambda02.f$0 = this;
        glanceableHubBlurProvider$$ExternalSyntheticLambda02.f$1 = blurConfig;
        VarHandle.storeStoreFence();
        GlanceableHubBlurProvider$$ExternalSyntheticLambda1 glanceableHubBlurProvider$$ExternalSyntheticLambda12 = new GlanceableHubBlurProvider$$ExternalSyntheticLambda1(1);
        glanceableHubBlurProvider$$ExternalSyntheticLambda12.f$0 = this;
        glanceableHubBlurProvider$$ExternalSyntheticLambda12.f$1 = communalSceneInteractor;
        glanceableHubBlurProvider$$ExternalSyntheticLambda12.f$2 = blurConfig;
        VarHandle.storeStoreFence();
        GlanceableHubBlurProvider$$ExternalSyntheticLambda3 glanceableHubBlurProvider$$ExternalSyntheticLambda32 = new GlanceableHubBlurProvider$$ExternalSyntheticLambda3(1);
        glanceableHubBlurProvider$$ExternalSyntheticLambda32.f$0 = blurConfig;
        VarHandle.storeStoreFence();
        GlanceableHubBlurProvider$$ExternalSyntheticLambda2 glanceableHubBlurProvider$$ExternalSyntheticLambda22 = new GlanceableHubBlurProvider$$ExternalSyntheticLambda2(1);
        glanceableHubBlurProvider$$ExternalSyntheticLambda22.f$0 = this;
        glanceableHubBlurProvider$$ExternalSyntheticLambda22.f$1 = blurConfig;
        VarHandle.storeStoreFence();
        this.enterBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, 0L, glanceableHubBlurProvider$$ExternalSyntheticLambda02, 0L, glanceableHubBlurProvider$$ExternalSyntheticLambda12, glanceableHubBlurProvider$$ExternalSyntheticLambda32, glanceableHubBlurProvider$$ExternalSyntheticLambda22, null, null, 197);
    }

    public final Flow getEnterBlurRadius() {
        return this.enterBlurRadius;
    }

    public final Flow getExitBlurRadius() {
        return this.exitBlurRadius;
    }
}
