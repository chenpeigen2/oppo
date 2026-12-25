package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.keyguard.dagger.GlanceableHubBlurComponent;
import com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenToGlanceableHubTransitionViewModel implements GlanceableHubTransition, DeviceEntryIconTransition {
    private final GlanceableHubBlurComponent.Factory blurFactory;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow keyguardAlpha;
    private final Flow keyguardTranslationX;
    private final Flow notificationAlpha;
    private final Flow notificationTranslationX;
    private final Flow shortcutsAlpha;
    private final Flow showUmo;
    private final Flow statusBarAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;
    private final Flow zoomOut;

    public LockscreenToGlanceableHubTransitionViewModel(ConfigurationInteractor configurationInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, GlanceableHubBlurComponent.Factory factory) {
        this.blurFactory = factory;
        long jM5999getTO_GLANCEABLE_HUB_DURATIONUwyO8pc = FromLockscreenTransitionInteractor.Companion.m5999getTO_GLANCEABLE_HUB_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5999getTO_GLANCEABLE_HUB_DURATIONUwyO8pc, companion.create(keyguardState, Scenes.Communal)).setupWithoutSceneContainer(companion.create(keyguardState, KeyguardState.GLANCEABLE_HUB));
        this.transitionAnimation = flowBuilder;
        this.windowBlurRadius = factory.create(flowBuilder).getBlurProvider().getEnterBlurRadius();
        Duration.Companion companion2 = Duration.Companion;
        final int i = 0;
        Flow flowM6021sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(500, DurationUnit.MILLISECONDS), new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i) {
                    case 0:
                        return Float.valueOf(1.0f - f.floatValue());
                    default:
                        f.floatValue();
                        return f;
                }
            }
        }, 0L, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, "LOCKSCREEN->GLANCEABLE_HUB: keyguardAlpha", 76);
        this.keyguardAlpha = flowM6021sharedFlow74qcysc$default;
        LockscreenToGlanceableHubTransitionViewModel$special$$inlined$map$1 lockscreenToGlanceableHubTransitionViewModel$special$$inlined$map$1 = new LockscreenToGlanceableHubTransitionViewModel$special$$inlined$map$1(0);
        lockscreenToGlanceableHubTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowM6021sharedFlow74qcysc$default;
        VarHandle.storeStoreFence();
        this.showUmo = lockscreenToGlanceableHubTransitionViewModel$special$$inlined$map$1;
        Flow flowEmptyFlow = FlowKt.emptyFlow();
        this.keyguardTranslationX = flowEmptyFlow;
        this.notificationAlpha = flowM6021sharedFlow74qcysc$default;
        this.shortcutsAlpha = flowM6021sharedFlow74qcysc$default;
        this.statusBarAlpha = flowM6021sharedFlow74qcysc$default;
        final int i2 = 1;
        LockscreenToGlanceableHubTransitionViewModel$special$$inlined$map$1 lockscreenToGlanceableHubTransitionViewModel$special$$inlined$map$12 = new LockscreenToGlanceableHubTransitionViewModel$special$$inlined$map$1(1);
        lockscreenToGlanceableHubTransitionViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowEmptyFlow;
        VarHandle.storeStoreFence();
        this.notificationTranslationX = FlowKt.filterNotNull(lockscreenToGlanceableHubTransitionViewModel$special$$inlined$map$12);
        this.deviceEntryParentViewAlpha = flowM6021sharedFlow74qcysc$default;
        this.zoomOut = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, 0L, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i2) {
                    case 0:
                        return Float.valueOf(1.0f - f.floatValue());
                    default:
                        f.floatValue();
                        return f;
                }
            }
        }, 0L, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, "LOCKSCREEN->GLANCEABLE_HUB: zoomOut", 77);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getKeyguardAlpha() {
        return this.keyguardAlpha;
    }

    public final Flow getKeyguardTranslationX() {
        return this.keyguardTranslationX;
    }

    public final Flow getNotificationAlpha() {
        return this.notificationAlpha;
    }

    public final Flow getNotificationTranslationX() {
        return this.notificationTranslationX;
    }

    public final Flow getShortcutsAlpha() {
        return this.shortcutsAlpha;
    }

    public final Flow getShowUmo() {
        return this.showUmo;
    }

    public final Flow getStatusBarAlpha() {
        return this.statusBarAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public Flow getZoomOut() {
        return this.zoomOut;
    }
}
