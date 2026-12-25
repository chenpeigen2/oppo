package com.android.systemui.keyguard.ui.viewmodel;

import android.view.animation.Interpolator;
import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.app.animation.Interpolators;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.domain.interactor.FromGoneTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GoneToDreamingTransitionViewModel {
    private final Lazy shadeInteractor;
    private final Flow statusBarAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public static Unit $r8$lambda$LVE4EOK4XQpX9Dk5hjZyzcr85R8(Ref$BooleanRef ref$BooleanRef, GoneToDreamingTransitionViewModel goneToDreamingTransitionViewModel) {
        ref$BooleanRef.element = ((Boolean) ((ShadeInteractor) goneToDreamingTransitionViewModel.shadeInteractor.get()).isAnyExpanded().getValue()).booleanValue();
        return Unit.INSTANCE;
    }

    public GoneToDreamingTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, Lazy lazy) {
        this.shadeInteractor = lazy;
        long jM5991getTO_DREAMING_DURATIONUwyO8pc = FromGoneTransitionInteractor.Companion.m5991getTO_DREAMING_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Gone;
        KeyguardState keyguardState = KeyguardState.DREAMING;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5991getTO_DREAMING_DURATIONUwyO8pc, companion.create(sceneKey, keyguardState)).setupWithoutSceneContainer(companion.create(KeyguardState.GONE, keyguardState));
        this.transitionAnimation = flowBuilder;
        this.statusBarAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
    }

    public final Flow getStatusBarAlpha() {
        return this.statusBarAlpha;
    }

    public final Flow lockscreenAlpha() {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(250, DurationUnit.MILLISECONDS);
        GoneToDreamingTransitionViewModel$$ExternalSyntheticLambda0 goneToDreamingTransitionViewModel$$ExternalSyntheticLambda0 = new GoneToDreamingTransitionViewModel$$ExternalSyntheticLambda0();
        goneToDreamingTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        GoneToDreamingTransitionViewModel$$ExternalSyntheticLambda1 goneToDreamingTransitionViewModel$$ExternalSyntheticLambda1 = new GoneToDreamingTransitionViewModel$$ExternalSyntheticLambda1();
        goneToDreamingTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$BooleanRef;
        goneToDreamingTransitionViewModel$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, goneToDreamingTransitionViewModel$$ExternalSyntheticLambda0, 0L, goneToDreamingTransitionViewModel$$ExternalSyntheticLambda1, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, "GONE->DREAMING: lockscreenAlpha", 100);
    }

    public final Flow lockscreenTranslationY(int i) {
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
        Interpolator interpolator = Interpolators.EMPHASIZED_ACCELERATE;
        GoneToDreamingTransitionViewModel$$ExternalSyntheticLambda2 goneToDreamingTransitionViewModel$$ExternalSyntheticLambda2 = new GoneToDreamingTransitionViewModel$$ExternalSyntheticLambda2();
        goneToDreamingTransitionViewModel$$ExternalSyntheticLambda2.f$0 = i;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, goneToDreamingTransitionViewModel$$ExternalSyntheticLambda2, 0L, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), interpolator, null, ThemeUtilsKt.OPACITY_55);
    }
}
