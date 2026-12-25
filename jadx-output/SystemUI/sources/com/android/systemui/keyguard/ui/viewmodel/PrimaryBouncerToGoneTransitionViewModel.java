package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PrimaryBouncerToGoneTransitionViewModel implements PrimaryBouncerTransition {
    private final BlurConfig blurConfig;
    private final Flow bouncerAlpha;
    public boolean leaveShadeOpen;
    private final Flow lockscreenAlpha;
    private final Flow notificationBlurRadius;
    private final PrimaryBouncerInteractor primaryBouncerInteractor;
    private final Flow scrimAlpha;
    private final Flow showAllNotifications;
    private final SysuiStatusBarStateController statusBarStateController;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    public boolean willRunDismissFromKeyguard;
    private final Flow windowBlurRadius;

    public static Float $r8$lambda$1FTOgvGTqFfGHoPQXOJps1a0QLg(PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, float f) {
        boolean z = primaryBouncerToGoneTransitionViewModel.leaveShadeOpen;
        BlurConfig blurConfig = primaryBouncerToGoneTransitionViewModel.blurConfig;
        return z ? Float.valueOf(blurConfig.getMaxBlurRadiusPx()) : Float.valueOf(MathUtils.lerp(blurConfig.getMaxBlurRadiusPx(), primaryBouncerToGoneTransitionViewModel.blurConfig.getMinBlurRadiusPx(), f));
    }

    public static Unit $r8$lambda$_9zi3DF5Fu8Sdr_5jSbv9RqJU6A(PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, Function0 function0) {
        primaryBouncerToGoneTransitionViewModel.leaveShadeOpen = ((StatusBarStateControllerImpl) primaryBouncerToGoneTransitionViewModel.statusBarStateController).leaveOpenOnKeyguardHide();
        primaryBouncerToGoneTransitionViewModel.willRunDismissFromKeyguard = ((Boolean) ((PrimaryBouncerToGoneTransitionViewModel$lockscreenAlpha$2) function0).invoke()).booleanValue();
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$lWELFsJu3GE3SVa3V7D_XWqn_-k, reason: not valid java name */
    public static Unit m6051$r8$lambda$lWELFsJu3GE3SVa3V7D_XWqn_k(Ref$FloatRef ref$FloatRef, ViewStateAccessor viewStateAccessor, PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel) {
        ref$FloatRef.element = ((Number) viewStateAccessor.getAlpha().invoke()).floatValue();
        primaryBouncerToGoneTransitionViewModel.leaveShadeOpen = ((StatusBarStateControllerImpl) primaryBouncerToGoneTransitionViewModel.statusBarStateController).leaveOpenOnKeyguardHide();
        primaryBouncerToGoneTransitionViewModel.willRunDismissFromKeyguard = primaryBouncerToGoneTransitionViewModel.primaryBouncerInteractor.willRunDismissFromKeyguard();
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$zc_JBu3zv1sHvqa18PH2pF62c-k, reason: not valid java name */
    public static Unit m6052$r8$lambda$zc_JBu3zv1sHvqa18PH2pF62ck(PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel) {
        primaryBouncerToGoneTransitionViewModel.leaveShadeOpen = ((StatusBarStateControllerImpl) primaryBouncerToGoneTransitionViewModel.statusBarStateController).leaveOpenOnKeyguardHide();
        return Unit.INSTANCE;
    }

    public PrimaryBouncerToGoneTransitionViewModel(BlurConfig blurConfig, SysuiStatusBarStateController sysuiStatusBarStateController, PrimaryBouncerInteractor primaryBouncerInteractor, Lazy lazy, BouncerToGoneFlows bouncerToGoneFlows, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        this.blurConfig = blurConfig;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.primaryBouncerInteractor = primaryBouncerInteractor;
        FromPrimaryBouncerTransitionInteractor.Companion companion = FromPrimaryBouncerTransitionInteractor.Companion;
        long jM6013getTO_GONE_DURATIONUwyO8pc = companion.m6013getTO_GONE_DURATIONUwyO8pc();
        Edge.Companion companion2 = Edge.Companion;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM6020setupVtjQ1oo = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM6013getTO_GONE_DURATIONUwyO8pc, companion2.getINVALID());
        KeyguardState keyguardState = KeyguardState.PRIMARY_BOUNCER;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = flowBuilderM6020setupVtjQ1oo.setupWithoutSceneContainer(companion2.create(keyguardState, KeyguardState.GONE));
        this.transitionAnimation = flowBuilder;
        this.showAllNotifications = bouncerToGoneFlows.m6040showAllNotificationsVtjQ1oo(companion.m6013getTO_GONE_DURATIONUwyO8pc(), keyguardState);
        PrimaryBouncerToGoneTransitionViewModel$bouncerAlpha$2 primaryBouncerToGoneTransitionViewModel$bouncerAlpha$2 = new PrimaryBouncerToGoneTransitionViewModel$bouncerAlpha$2(0, primaryBouncerInteractor, PrimaryBouncerInteractor.class, "willRunDismissFromKeyguard", "willRunDismissFromKeyguard()Z", 0);
        long jM6014getTO_GONE_SHORT_DURATIONUwyO8pc = companion.m6014getTO_GONE_SHORT_DURATIONUwyO8pc();
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0(2);
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        int i = 0;
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7(i);
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7.f$0 = this;
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7.f$1 = primaryBouncerToGoneTransitionViewModel$bouncerAlpha$2;
        VarHandle.storeStoreFence();
        this.bouncerAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, jM6014getTO_GONE_SHORT_DURATIONUwyO8pc, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0, 0L, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7, null, null, null, null, 244);
        PrimaryBouncerToGoneTransitionViewModel$lockscreenAlpha$2 primaryBouncerToGoneTransitionViewModel$lockscreenAlpha$2 = new PrimaryBouncerToGoneTransitionViewModel$lockscreenAlpha$2(0, primaryBouncerInteractor, PrimaryBouncerInteractor.class, "willRunDismissFromKeyguard", "willRunDismissFromKeyguard()Z", 0);
        Duration.Companion companion3 = Duration.Companion;
        long duration = DurationKt.toDuration(50, DurationUnit.MILLISECONDS);
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda02 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0(i);
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        int i2 = 1;
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda72 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda7(i2);
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda72.f$0 = this;
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda72.f$1 = primaryBouncerToGoneTransitionViewModel$lockscreenAlpha$2;
        VarHandle.storeStoreFence();
        this.lockscreenAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda02, 0L, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda72, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 212);
        long jM6014getTO_GONE_SHORT_DURATIONUwyO8pc2 = companion.m6014getTO_GONE_SHORT_DURATIONUwyO8pc();
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda03 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0(i2);
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3();
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, jM6014getTO_GONE_SHORT_DURATIONUwyO8pc2, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda03, 0L, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3, null, null, null, null, 244);
        this.notificationBlurRadius = flowBuilder.immediatelyTransitionTo(0.0f);
        this.scrimAlpha = bouncerToGoneFlows.m6039scrimAlphaVtjQ1oo(companion.m6013getTO_GONE_DURATIONUwyO8pc(), keyguardState);
    }

    public final Flow getBouncerAlpha() {
        return this.bouncerAlpha;
    }

    public final Flow getLockscreenAlpha() {
        return this.lockscreenAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public Flow getNotificationBlurRadius() {
        return this.notificationBlurRadius;
    }

    public final Flow getScrimAlpha() {
        return this.scrimAlpha;
    }

    public final Flow getShowAllNotifications() {
        return this.showAllNotifications;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }

    public final Flow notificationAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(200, DurationUnit.MILLISECONDS);
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4();
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4.f$0 = this;
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4.f$1 = ref$FloatRef;
        VarHandle.storeStoreFence();
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5();
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5.f$0 = ref$FloatRef;
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5.f$1 = viewStateAccessor;
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5.f$2 = this;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4, 0L, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda5, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, 212);
    }
}
