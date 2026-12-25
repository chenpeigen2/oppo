package com.android.systemui.keyguard.ui.viewmodel;

import android.view.animation.Interpolator;
import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.app.animation.Interpolators;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DreamingToLockscreenTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow dreamOverlayAlpha;
    private final Flow lockscreenAlpha;
    private final Flow shortcutsAlpha;
    private final Flow statusBarAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public DreamingToLockscreenTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        long jM5982getTO_LOCKSCREEN_DURATIONUwyO8pc = FromDreamingTransitionInteractor.Companion.m5982getTO_LOCKSCREEN_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Dream;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5982getTO_LOCKSCREEN_DURATIONUwyO8pc, companion.create(sceneKey, keyguardState)).setupWithoutSceneContainer(companion.create(KeyguardState.DREAMING, keyguardState));
        this.transitionAnimation = flowBuilder;
        Duration.Companion companion2 = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        final int i = 0;
        this.dreamOverlayAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(250, durationUnit), new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.DreamingToLockscreenTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i) {
                    case 0:
                        break;
                    case 1:
                        f.floatValue();
                        break;
                    case 2:
                        f.floatValue();
                        break;
                    default:
                        f.floatValue();
                        break;
                }
                return f;
            }
        }, 0L, null, null, null, null, null, 252);
        final int i2 = 1;
        Flow flowM6021sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(250, durationUnit), new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.DreamingToLockscreenTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i2) {
                    case 0:
                        break;
                    case 1:
                        f.floatValue();
                        break;
                    case 2:
                        f.floatValue();
                        break;
                    default:
                        f.floatValue();
                        break;
                }
                return f;
            }
        }, DurationKt.toDuration(233, durationUnit), null, null, null, null, null, 248);
        this.lockscreenAlpha = flowM6021sharedFlow74qcysc$default;
        final int i3 = 2;
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(250, durationUnit), new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.DreamingToLockscreenTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i3) {
                    case 0:
                        break;
                    case 1:
                        f.floatValue();
                        break;
                    case 2:
                        f.floatValue();
                        break;
                    default:
                        f.floatValue();
                        break;
                }
                return f;
            }
        }, DurationKt.toDuration(233, durationUnit), null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, null, 232);
        this.deviceEntryBackgroundViewAlpha = flowBuilder.immediatelyTransitionTo(1.0f);
        long duration = DurationKt.toDuration(233, durationUnit);
        long duration2 = DurationKt.toDuration(250, durationUnit);
        final int i4 = 3;
        this.deviceEntryParentViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration2, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.DreamingToLockscreenTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i4) {
                    case 0:
                        break;
                    case 1:
                        f.floatValue();
                        break;
                    case 2:
                        f.floatValue();
                        break;
                    default:
                        f.floatValue();
                        break;
                }
                return f;
            }
        }, duration, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, null, 232);
        this.statusBarAlpha = flowM6021sharedFlow74qcysc$default;
    }

    public final Flow dreamOverlayTranslationY(int i) {
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        long jM5982getTO_LOCKSCREEN_DURATIONUwyO8pc = FromDreamingTransitionInteractor.Companion.m5982getTO_LOCKSCREEN_DURATIONUwyO8pc();
        DreamingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 dreamingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 = new DreamingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(0);
        dreamingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, jM5982getTO_LOCKSCREEN_DURATIONUwyO8pc, dreamingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0, 0L, null, null, null, Interpolators.EMPHASIZED, null, 188);
    }

    public final Flow getDeviceEntryBackgroundViewAlpha() {
        return this.deviceEntryBackgroundViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getDreamOverlayAlpha() {
        return this.dreamOverlayAlpha;
    }

    public final Flow getLockscreenAlpha() {
        return this.lockscreenAlpha;
    }

    public final Flow getShortcutsAlpha() {
        return this.shortcutsAlpha;
    }

    public final Flow getStatusBarAlpha() {
        return this.statusBarAlpha;
    }

    public final Flow lockscreenTranslationY(int i) {
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        long jM5982getTO_LOCKSCREEN_DURATIONUwyO8pc = FromDreamingTransitionInteractor.Companion.m5982getTO_LOCKSCREEN_DURATIONUwyO8pc();
        Interpolator interpolator = Interpolators.EMPHASIZED;
        DreamingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 dreamingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 = new DreamingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(1);
        dreamingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, jM5982getTO_LOCKSCREEN_DURATIONUwyO8pc, dreamingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0, 0L, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), interpolator, null, ThemeUtilsKt.OPACITY_55);
    }
}
