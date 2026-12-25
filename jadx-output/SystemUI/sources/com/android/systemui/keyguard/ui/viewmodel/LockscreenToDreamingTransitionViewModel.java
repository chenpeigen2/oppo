package com.android.systemui.keyguard.ui.viewmodel;

import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.phone.ScrimState;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenToDreamingTransitionViewModel implements DeviceEntryIconTransition {
    public static final Companion Companion = new Companion();
    public static final long DREAMING_ANIMATION_DURATION_MS = Duration.m11083getInWholeMillisecondsimpl(FromLockscreenTransitionInteractor.Companion.m5998getTO_DREAMING_DURATIONUwyO8pc());
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final Flow scrimAlpha;
    private final Flow shortcutsAlpha;
    private final Flow statusBarAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public LockscreenToDreamingTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        long jM5998getTO_DREAMING_DURATIONUwyO8pc = FromLockscreenTransitionInteractor.Companion.m5998getTO_DREAMING_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5998getTO_DREAMING_DURATIONUwyO8pc, companion.create(keyguardState, Scenes.Dream)).setupWithoutSceneContainer(companion.create(keyguardState, KeyguardState.DREAMING));
        this.transitionAnimation = flowBuilder;
        Duration.Companion companion2 = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        final int i = 0;
        Flow flowM6022sharedFlowWithShade74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, DurationKt.toDuration(250, durationUnit), new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i) {
                    case 0:
                        float fFloatValue = f.floatValue();
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion3 = LockscreenToDreamingTransitionViewModel.Companion;
                        return zBooleanValue ? Float.valueOf(0.0f) : Float.valueOf(1.0f - fFloatValue);
                    case 1:
                        float fFloatValue2 = f.floatValue();
                        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion4 = LockscreenToDreamingTransitionViewModel.Companion;
                        return zBooleanValue2 ? Float.valueOf(0.0f) : Float.valueOf(1.0f - fFloatValue2);
                    case 2:
                        float fFloatValue3 = f.floatValue();
                        boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion5 = LockscreenToDreamingTransitionViewModel.Companion;
                        return zBooleanValue3 ? Float.valueOf(0.0f) : Float.valueOf(1.0f - fFloatValue3);
                    default:
                        float fFloatValue4 = f.floatValue();
                        boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion6 = LockscreenToDreamingTransitionViewModel.Companion;
                        return Float.valueOf((1.0f - fFloatValue4) * (zBooleanValue4 ? ScrimState.SHADE_LOCKED.getBehindAlpha() : ScrimState.KEYGUARD.getBehindAlpha()));
                }
            }
        }, null, null, null, 252);
        this.lockscreenAlpha = flowM6022sharedFlowWithShade74qcysc$default;
        final int i2 = 1;
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, DurationKt.toDuration(250, durationUnit), new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i2) {
                    case 0:
                        float fFloatValue = f.floatValue();
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion3 = LockscreenToDreamingTransitionViewModel.Companion;
                        return zBooleanValue ? Float.valueOf(0.0f) : Float.valueOf(1.0f - fFloatValue);
                    case 1:
                        float fFloatValue2 = f.floatValue();
                        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion4 = LockscreenToDreamingTransitionViewModel.Companion;
                        return zBooleanValue2 ? Float.valueOf(0.0f) : Float.valueOf(1.0f - fFloatValue2);
                    case 2:
                        float fFloatValue3 = f.floatValue();
                        boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion5 = LockscreenToDreamingTransitionViewModel.Companion;
                        return zBooleanValue3 ? Float.valueOf(0.0f) : Float.valueOf(1.0f - fFloatValue3);
                    default:
                        float fFloatValue4 = f.floatValue();
                        boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion6 = LockscreenToDreamingTransitionViewModel.Companion;
                        return Float.valueOf((1.0f - fFloatValue4) * (zBooleanValue4 ? ScrimState.SHADE_LOCKED.getBehindAlpha() : ScrimState.KEYGUARD.getBehindAlpha()));
                }
            }
        }, null, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                float behindAlpha;
                Boolean bool = (Boolean) obj;
                switch (i) {
                    case 0:
                        bool.getClass();
                        LockscreenToDreamingTransitionViewModel.Companion companion3 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = 1.0f;
                        break;
                    case 1:
                        bool.getClass();
                        LockscreenToDreamingTransitionViewModel.Companion companion4 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = 0.0f;
                        break;
                    default:
                        bool.booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion5 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = ScrimState.KEYGUARD.getBehindAlpha();
                        break;
                }
                return Float.valueOf(behindAlpha);
            }
        }, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                float behindAlpha;
                Boolean bool = (Boolean) obj;
                switch (i2) {
                    case 0:
                        bool.getClass();
                        LockscreenToDreamingTransitionViewModel.Companion companion3 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = 1.0f;
                        break;
                    case 1:
                        bool.getClass();
                        LockscreenToDreamingTransitionViewModel.Companion companion4 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = 0.0f;
                        break;
                    default:
                        bool.booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion5 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = ScrimState.KEYGUARD.getBehindAlpha();
                        break;
                }
                return Float.valueOf(behindAlpha);
            }
        }, 204);
        final int i3 = 2;
        this.deviceEntryParentViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, DurationKt.toDuration(250, durationUnit), new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i3) {
                    case 0:
                        float fFloatValue = f.floatValue();
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion3 = LockscreenToDreamingTransitionViewModel.Companion;
                        return zBooleanValue ? Float.valueOf(0.0f) : Float.valueOf(1.0f - fFloatValue);
                    case 1:
                        float fFloatValue2 = f.floatValue();
                        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion4 = LockscreenToDreamingTransitionViewModel.Companion;
                        return zBooleanValue2 ? Float.valueOf(0.0f) : Float.valueOf(1.0f - fFloatValue2);
                    case 2:
                        float fFloatValue3 = f.floatValue();
                        boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion5 = LockscreenToDreamingTransitionViewModel.Companion;
                        return zBooleanValue3 ? Float.valueOf(0.0f) : Float.valueOf(1.0f - fFloatValue3);
                    default:
                        float fFloatValue4 = f.floatValue();
                        boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion6 = LockscreenToDreamingTransitionViewModel.Companion;
                        return Float.valueOf((1.0f - fFloatValue4) * (zBooleanValue4 ? ScrimState.SHADE_LOCKED.getBehindAlpha() : ScrimState.KEYGUARD.getBehindAlpha()));
                }
            }
        }, null, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                float behindAlpha;
                Boolean bool = (Boolean) obj;
                switch (i2) {
                    case 0:
                        bool.getClass();
                        LockscreenToDreamingTransitionViewModel.Companion companion3 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = 1.0f;
                        break;
                    case 1:
                        bool.getClass();
                        LockscreenToDreamingTransitionViewModel.Companion companion4 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = 0.0f;
                        break;
                    default:
                        bool.booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion5 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = ScrimState.KEYGUARD.getBehindAlpha();
                        break;
                }
                return Float.valueOf(behindAlpha);
            }
        }, null, 236);
        long duration = DurationKt.toDuration(250, durationUnit);
        final int i4 = 3;
        Flow flowM6022sharedFlowWithShade74qcysc$default2 = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, duration, new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i4) {
                    case 0:
                        float fFloatValue = f.floatValue();
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion3 = LockscreenToDreamingTransitionViewModel.Companion;
                        return zBooleanValue ? Float.valueOf(0.0f) : Float.valueOf(1.0f - fFloatValue);
                    case 1:
                        float fFloatValue2 = f.floatValue();
                        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion4 = LockscreenToDreamingTransitionViewModel.Companion;
                        return zBooleanValue2 ? Float.valueOf(0.0f) : Float.valueOf(1.0f - fFloatValue2);
                    case 2:
                        float fFloatValue3 = f.floatValue();
                        boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion5 = LockscreenToDreamingTransitionViewModel.Companion;
                        return zBooleanValue3 ? Float.valueOf(0.0f) : Float.valueOf(1.0f - fFloatValue3);
                    default:
                        float fFloatValue4 = f.floatValue();
                        boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion6 = LockscreenToDreamingTransitionViewModel.Companion;
                        return Float.valueOf((1.0f - fFloatValue4) * (zBooleanValue4 ? ScrimState.SHADE_LOCKED.getBehindAlpha() : ScrimState.KEYGUARD.getBehindAlpha()));
                }
            }
        }, null, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                float behindAlpha;
                Boolean bool = (Boolean) obj;
                switch (i3) {
                    case 0:
                        bool.getClass();
                        LockscreenToDreamingTransitionViewModel.Companion companion3 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = 1.0f;
                        break;
                    case 1:
                        bool.getClass();
                        LockscreenToDreamingTransitionViewModel.Companion companion4 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = 0.0f;
                        break;
                    default:
                        bool.booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion5 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = ScrimState.KEYGUARD.getBehindAlpha();
                        break;
                }
                return Float.valueOf(behindAlpha);
            }
        }, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                float behindAlpha;
                Boolean bool = (Boolean) obj;
                switch (i2) {
                    case 0:
                        bool.getClass();
                        LockscreenToDreamingTransitionViewModel.Companion companion3 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = 1.0f;
                        break;
                    case 1:
                        bool.getClass();
                        LockscreenToDreamingTransitionViewModel.Companion companion4 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = 0.0f;
                        break;
                    default:
                        bool.booleanValue();
                        LockscreenToDreamingTransitionViewModel.Companion companion5 = LockscreenToDreamingTransitionViewModel.Companion;
                        behindAlpha = ScrimState.KEYGUARD.getBehindAlpha();
                        break;
                }
                return Float.valueOf(behindAlpha);
            }
        }, 204);
        LockscreenToDreamingTransitionViewModel$special$$inlined$map$1 lockscreenToDreamingTransitionViewModel$special$$inlined$map$1 = new LockscreenToDreamingTransitionViewModel$special$$inlined$map$1();
        lockscreenToDreamingTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowM6022sharedFlowWithShade74qcysc$default2;
        VarHandle.storeStoreFence();
        this.scrimAlpha = lockscreenToDreamingTransitionViewModel$special$$inlined$map$1;
        this.statusBarAlpha = flowM6022sharedFlowWithShade74qcysc$default;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getLockscreenAlpha() {
        return this.lockscreenAlpha;
    }

    public final Flow getScrimAlpha() {
        return this.scrimAlpha;
    }

    public final Flow getShortcutsAlpha() {
        return this.shortcutsAlpha;
    }

    public final Flow getStatusBarAlpha() {
        return this.statusBarAlpha;
    }

    public final Flow lockscreenTranslationY(int i) {
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
        Interpolator interpolator = Interpolators.EMPHASIZED_ACCELERATE;
        LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda0 lockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda0 = new LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda0();
        lockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, lockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda0, 0L, null, new LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda1(), new LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda1(), interpolator, null, ThemeUtilsKt.OPACITY_55);
    }
}
