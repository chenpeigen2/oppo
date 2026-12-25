package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.scene.shared.model.Overlays;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockscreenToPrimaryBouncerTransitionViewModel implements DeviceEntryIconTransition, PrimaryBouncerTransition {
    private final BlurConfig blurConfig;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow notificationAlpha;
    private final Flow notificationBlurRadius;
    private final Flow shortcutsAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    public static Float $r8$lambda$AhXD_Jlf9QqTfEpcoi5sYRLOx5g(LockscreenToPrimaryBouncerTransitionViewModel lockscreenToPrimaryBouncerTransitionViewModel, float f, boolean z) {
        BlurConfig blurConfig = lockscreenToPrimaryBouncerTransitionViewModel.blurConfig;
        return z ? Float.valueOf(blurConfig.getMaxBlurRadiusPx()) : Float.valueOf(MathUtils.lerp(blurConfig.getMinBlurRadiusPx(), lockscreenToPrimaryBouncerTransitionViewModel.blurConfig.getMaxBlurRadiusPx(), f));
    }

    public static Float $r8$lambda$hpGu_7qF8yVAkScwdperNe5H1cw(LockscreenToPrimaryBouncerTransitionViewModel lockscreenToPrimaryBouncerTransitionViewModel, boolean z) {
        if (z) {
            return Float.valueOf(lockscreenToPrimaryBouncerTransitionViewModel.blurConfig.getMaxBlurRadiusPx());
        }
        return null;
    }

    public LockscreenToPrimaryBouncerTransitionViewModel(BlurConfig blurConfig, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        this.blurConfig = blurConfig;
        FromLockscreenTransitionInteractor.Companion companion = FromLockscreenTransitionInteractor.Companion;
        long jM6002getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc = companion.m6002getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc();
        Edge.Companion companion2 = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM6002getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc, companion2.create(keyguardState, Overlays.Bouncer)).setupWithoutSceneContainer(companion2.create(keyguardState, KeyguardState.PRIMARY_BOUNCER));
        this.transitionAnimation = flowBuilder;
        Duration.Companion companion3 = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        final int i = 0;
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(200, durationUnit), new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                    case 0:
                        return Float.valueOf(1.0f - ((Float) obj).floatValue());
                    default:
                        return Float.valueOf(((Boolean) obj).booleanValue() ? 1.0f : 0.0f);
                }
            }
        }, 0L, null, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 220);
        final int i2 = 0;
        final int i3 = 1;
        this.notificationAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, DurationKt.toDuration(200, durationUnit), new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i2) {
                    case 0:
                        return Float.valueOf(((Boolean) obj2).booleanValue() ? 1.0f : 1.0f - f.floatValue());
                    default:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                }
            }
        }, null, null, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i3) {
                    case 0:
                        return Float.valueOf(1.0f - ((Float) obj).floatValue());
                    default:
                        return Float.valueOf(((Boolean) obj).booleanValue() ? 1.0f : 0.0f);
                }
            }
        }, 220);
        long duration = DurationKt.toDuration(1, durationUnit);
        LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3 lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3 = new LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3(i2);
        lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.notificationBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, duration, lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3, null, null, null, 252);
        this.deviceEntryParentViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, DurationKt.toDuration(250, durationUnit), new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i3) {
                    case 0:
                        return Float.valueOf(((Boolean) obj2).booleanValue() ? 1.0f : 1.0f - f.floatValue());
                    default:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                }
            }
        }, null, new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(0), new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(0), 204);
        long jM6002getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc2 = companion.m6002getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc();
        LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3 lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda32 = new LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3(i3);
        lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, jM6002getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc2, lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda32, null, null, null, 252);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getNotificationAlpha() {
        return this.notificationAlpha;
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
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(200, DurationUnit.MILLISECONDS);
        LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda6 lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda6 = new LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda6();
        lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda6.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda7 lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda7 = new LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda7();
        lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda7.f$0 = ref$FloatRef;
        lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda7.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda6, 0L, lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda7, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 212);
    }
}
