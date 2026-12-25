package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.FromAlternateBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlternateBouncerToAodTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public AlternateBouncerToAodTransitionViewModel(DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        FromAlternateBouncerTransitionInteractor.Companion companion = FromAlternateBouncerTransitionInteractor.Companion;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM6020setupVtjQ1oo = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(companion.m5960getTO_AOD_DURATIONUwyO8pc(), Edge.Companion.create(KeyguardState.ALTERNATE_BOUNCER, KeyguardState.AOD));
        this.transitionAnimation = flowBuilderM6020setupVtjQ1oo;
        this.deviceEntryBackgroundViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilderM6020setupVtjQ1oo, companion.m5960getTO_AOD_DURATIONUwyO8pc(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 204);
        this.deviceEntryParentViewAlpha = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled(), new AlternateBouncerToAodTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
    }

    public final Flow getDeviceEntryBackgroundViewAlpha() {
        return this.deviceEntryBackgroundViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        long jM5960getTO_AOD_DURATIONUwyO8pc = FromAlternateBouncerTransitionInteractor.Companion.m5960getTO_AOD_DURATIONUwyO8pc();
        AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2 alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2 = new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2();
        alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda3 alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda3 = new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda3();
        alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda3.f$0 = ref$FloatRef;
        alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda3.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, jM5960getTO_AOD_DURATIONUwyO8pc, alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2, 0L, alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda3, null, null, null, null, 244);
    }
}
