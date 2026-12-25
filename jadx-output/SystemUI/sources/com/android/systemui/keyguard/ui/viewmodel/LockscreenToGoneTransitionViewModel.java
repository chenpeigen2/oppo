package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenToGoneTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryParentViewAlpha;
    private final KeyguardBypassController keyguardBypassController;
    private final Flow shortcutsAlpha;
    private final SysuiStatusBarStateController statusBarStateController;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    /* renamed from: $r8$lambda$tiof8ioGHykR0dz2l3PU-mjGj48, reason: not valid java name */
    public static Unit m6046$r8$lambda$tiof8ioGHykR0dz2l3PUmjGj48(Ref$BooleanRef ref$BooleanRef, LockscreenToGoneTransitionViewModel lockscreenToGoneTransitionViewModel, Ref$FloatRef ref$FloatRef, ViewStateAccessor viewStateAccessor) {
        ref$BooleanRef.element = ((StatusBarStateControllerImpl) lockscreenToGoneTransitionViewModel.statusBarStateController).leaveOpenOnKeyguardHide();
        ref$FloatRef.element = ((Number) viewStateAccessor.getAlpha().invoke()).floatValue();
        return Unit.INSTANCE;
    }

    public LockscreenToGoneTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, SysuiStatusBarStateController sysuiStatusBarStateController, KeyguardBypassController keyguardBypassController) {
        this.statusBarStateController = sysuiStatusBarStateController;
        this.keyguardBypassController = keyguardBypassController;
        long jM6000getTO_GONE_DURATIONUwyO8pc = FromLockscreenTransitionInteractor.Companion.m6000getTO_GONE_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM6000getTO_GONE_DURATIONUwyO8pc, companion.create(keyguardState, Scenes.Gone)).setupWithoutSceneContainer(companion.create(keyguardState, KeyguardState.GONE));
        this.transitionAnimation = flowBuilder;
        Duration.Companion companion2 = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(200, durationUnit), new LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 204);
        this.deviceEntryParentViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, DurationKt.toDuration(600, durationUnit), new LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda1(), null, new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(0), new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(0), 204);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getShortcutsAlpha() {
        return this.shortcutsAlpha;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(200, DurationUnit.MILLISECONDS);
        LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda4 lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda4 = new LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda4();
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda4.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda5 lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda5 = new LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda5();
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda5.f$0 = ref$FloatRef;
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda5.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda4, 0L, lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda5, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 196);
    }

    public final Flow notificationAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(80, DurationUnit.MILLISECONDS);
        LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda2 lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda2 = new LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda2();
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda2.f$0 = ref$BooleanRef;
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda2.f$1 = ref$FloatRef;
        VarHandle.storeStoreFence();
        LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3 lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3 = new LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3();
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3.f$0 = ref$BooleanRef;
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3.f$1 = this;
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3.f$2 = ref$FloatRef;
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3.f$3 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda2, 0L, lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda3, null, null, null, null, 244);
    }
}
