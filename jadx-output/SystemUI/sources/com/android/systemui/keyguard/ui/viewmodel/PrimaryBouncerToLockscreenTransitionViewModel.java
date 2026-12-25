package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import com.android.app.animation.Interpolators;
import com.android.compose.animation.scene.OverlayKey;
import com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PrimaryBouncerToLockscreenTransitionViewModel implements DeviceEntryIconTransition, PrimaryBouncerTransition {
    private final BlurConfig blurConfig;
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow notificationBlurRadius;
    private final ShadeInteractor shadeInteractor;
    private final Flow shortcutsAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    /* renamed from: $r8$lambda$9yeFhhW6-uYMV8PcO_KXdthUnxQ, reason: not valid java name */
    public static Float m6053$r8$lambda$9yeFhhW6uYMV8PcO_KXdthUnxQ(PrimaryBouncerToLockscreenTransitionViewModel primaryBouncerToLockscreenTransitionViewModel, float f, boolean z) {
        BlurConfig blurConfig = primaryBouncerToLockscreenTransitionViewModel.blurConfig;
        return z ? Float.valueOf(blurConfig.getMaxBlurRadiusPx()) : Float.valueOf(MathUtils.lerp(blurConfig.getMaxBlurRadiusPx(), primaryBouncerToLockscreenTransitionViewModel.blurConfig.getMinBlurRadiusPx(), f));
    }

    /* renamed from: $r8$lambda$MuGGYvK7dhXF84Kn-F1-pBPHnTg, reason: not valid java name */
    public static Unit m6054$r8$lambda$MuGGYvK7dhXF84KnF1pBPHnTg(Ref$FloatRef ref$FloatRef, ViewStateAccessor viewStateAccessor, Ref$BooleanRef ref$BooleanRef, PrimaryBouncerToLockscreenTransitionViewModel primaryBouncerToLockscreenTransitionViewModel) {
        ref$FloatRef.element = ((Number) viewStateAccessor.getAlpha().invoke()).floatValue();
        ref$BooleanRef.element = ((Boolean) primaryBouncerToLockscreenTransitionViewModel.shadeInteractor.isQsExpanded().getValue()).booleanValue();
        return Unit.INSTANCE;
    }

    public PrimaryBouncerToLockscreenTransitionViewModel(BlurConfig blurConfig, ShadeInteractor shadeInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        this.blurConfig = blurConfig;
        this.shadeInteractor = shadeInteractor;
        FromPrimaryBouncerTransitionInteractor.Companion companion = FromPrimaryBouncerTransitionInteractor.Companion;
        long jM6015getTO_LOCKSCREEN_DURATIONUwyO8pc = companion.m6015getTO_LOCKSCREEN_DURATIONUwyO8pc();
        Edge.Companion companion2 = Edge.Companion;
        OverlayKey overlayKey = Overlays.Bouncer;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM6015getTO_LOCKSCREEN_DURATIONUwyO8pc, companion2.create(overlayKey, keyguardState)).setupWithoutSceneContainer(companion2.create(KeyguardState.PRIMARY_BOUNCER, keyguardState));
        this.transitionAnimation = flowBuilder;
        Duration.Companion companion3 = Duration.Companion;
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(250, DurationUnit.MILLISECONDS), new PrimaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda2(), 0L, null, null, null, Interpolators.EMPHASIZED_ACCELERATE, null, 188);
        this.deviceEntryBackgroundViewAlpha = flowBuilder.immediatelyTransitionTo(1.0f);
        this.deviceEntryParentViewAlpha = flowBuilder.immediatelyTransitionTo(1.0f);
        long jM6015getTO_LOCKSCREEN_DURATIONUwyO8pc2 = companion.m6015getTO_LOCKSCREEN_DURATIONUwyO8pc();
        PrimaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda3 primaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda3 = new PrimaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda3();
        primaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, jM6015getTO_LOCKSCREEN_DURATIONUwyO8pc2, primaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda3, null, null, null, 252);
        this.notificationBlurRadius = flowBuilder.immediatelyTransitionTo(0.0f);
    }

    public final Flow getDeviceEntryBackgroundViewAlpha() {
        return this.deviceEntryBackgroundViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public Flow getNotificationBlurRadius() {
        return this.notificationBlurRadius;
    }

    public final Flow getShortcutsAlpha() {
        return this.shortcutsAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(250, DurationUnit.MILLISECONDS);
        PrimaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 primaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 = new PrimaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda0();
        primaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
        primaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda0.f$1 = ref$FloatRef;
        VarHandle.storeStoreFence();
        PrimaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 primaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 = new PrimaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1();
        primaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        primaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$1 = viewStateAccessor;
        primaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$2 = ref$BooleanRef;
        primaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$3 = this;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, primaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda0, 0L, primaryBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1, null, null, null, null, 244);
    }
}
