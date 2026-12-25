package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.systemui.keyguard.domain.interactor.FromAlternateBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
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
public final class AlternateBouncerToGoneTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryParentViewAlpha;
    private final Flow scrimAlpha;
    private final Flow showAllNotifications;
    private final SysuiStatusBarStateController statusBarStateController;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public static Unit $r8$lambda$tmUwiL5soEiRwjxb_wJSm8YKQ8w(Ref$BooleanRef ref$BooleanRef, AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel, Ref$FloatRef ref$FloatRef, ViewStateAccessor viewStateAccessor) {
        ref$BooleanRef.element = ((StatusBarStateControllerImpl) alternateBouncerToGoneTransitionViewModel.statusBarStateController).leaveOpenOnKeyguardHide();
        ref$FloatRef.element = ((Number) viewStateAccessor.getAlpha().invoke()).floatValue();
        return Unit.INSTANCE;
    }

    public AlternateBouncerToGoneTransitionViewModel(BouncerToGoneFlows bouncerToGoneFlows, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, SysuiStatusBarStateController sysuiStatusBarStateController) {
        this.statusBarStateController = sysuiStatusBarStateController;
        FromAlternateBouncerTransitionInteractor.Companion companion = FromAlternateBouncerTransitionInteractor.Companion;
        long jM5963getTO_GONE_DURATIONUwyO8pc = companion.m5963getTO_GONE_DURATIONUwyO8pc();
        Edge.Companion companion2 = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.ALTERNATE_BOUNCER;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5963getTO_GONE_DURATIONUwyO8pc, companion2.create(keyguardState, Scenes.Gone)).setupWithoutSceneContainer(companion2.create(keyguardState, KeyguardState.GONE));
        this.transitionAnimation = flowBuilder;
        this.showAllNotifications = bouncerToGoneFlows.m6040showAllNotificationsVtjQ1oo(companion.m5963getTO_GONE_DURATIONUwyO8pc(), keyguardState);
        this.scrimAlpha = bouncerToGoneFlows.m6039scrimAlphaVtjQ1oo(companion.m5963getTO_GONE_DURATIONUwyO8pc(), keyguardState);
        this.deviceEntryParentViewAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getScrimAlpha() {
        return this.scrimAlpha;
    }

    public final Flow getShowAllNotifications() {
        return this.showAllNotifications;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(200, DurationUnit.MILLISECONDS);
        AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0 alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0 = new AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0();
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1 alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1 = new AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1();
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda2 alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda2 = new AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda2();
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda2.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0, 0L, alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1, alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda2, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 196);
    }

    public final Flow notificationAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(200, DurationUnit.MILLISECONDS);
        AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3 alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3 = new AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3();
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3.f$0 = ref$BooleanRef;
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3.f$1 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4 alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4 = new AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4();
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4.f$0 = ref$BooleanRef;
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4.f$1 = this;
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4.f$2 = ref$FloatRef;
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4.f$3 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3, 0L, alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, 212);
    }
}
