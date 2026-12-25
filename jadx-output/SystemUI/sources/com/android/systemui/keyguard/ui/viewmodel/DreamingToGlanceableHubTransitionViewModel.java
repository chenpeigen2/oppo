package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.dagger.GlanceableHubBlurComponent;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DreamingToGlanceableHubTransitionViewModel implements DeviceEntryIconTransition, GlanceableHubTransition {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Companion Companion = new Companion();
    public static final long TO_GLANCEABLE_HUB_DURATION;
    private final GlanceableHubBlurComponent.Factory blurFactory;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final Flow deviceEntryParentViewAlpha;
    private final Lazy dreamAlpha$delegate;
    private final Flow dreamOverlayAlpha;
    private final Flow dreamOverlayTranslationX;
    private final Flow showUmo;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getTO_GLANCEABLE_HUB_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6043getTO_GLANCEABLE_HUB_DURATIONUwyO8pc() {
            return DreamingToGlanceableHubTransitionViewModel.TO_GLANCEABLE_HUB_DURATION;
        }
    }

    /* renamed from: $r8$lambda$DuHThqOrGXtRVtVPxSHtU-wLX5I, reason: not valid java name */
    public static Flow m6042$r8$lambda$DuHThqOrGXtRVtVPxSHtUwLX5I(DreamingToGlanceableHubTransitionViewModel dreamingToGlanceableHubTransitionViewModel) {
        boolean zIsV2FlagEnabled = dreamingToGlanceableHubTransitionViewModel.communalSettingsInteractor.isV2FlagEnabled();
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = dreamingToGlanceableHubTransitionViewModel.transitionAnimation;
        if (!zIsV2FlagEnabled) {
            return flowBuilder.immediatelyTransitionTo(1.0f);
        }
        Duration.Companion companion = Duration.Companion;
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(250, DurationUnit.MILLISECONDS), new DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1(3), 0L, null, null, null, null, "DREAMING->GLANCEABLE_HUB: dreamAlpha", 124);
    }

    static {
        Duration.Companion companion = Duration.Companion;
        TO_GLANCEABLE_HUB_DURATION = DurationKt.toDuration(1, DurationUnit.SECONDS);
    }

    public DreamingToGlanceableHubTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, ConfigurationInteractor configurationInteractor, GlanceableHubBlurComponent.Factory factory, CommunalSettingsInteractor communalSettingsInteractor) {
        this.blurFactory = factory;
        this.communalSettingsInteractor = communalSettingsInteractor;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.DREAMING;
        Edge.StateToContent stateToContentCreate = companion.create(keyguardState, Scenes.Communal);
        long j = TO_GLANCEABLE_HUB_DURATION;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(j, stateToContentCreate).setupWithoutSceneContainer(companion.create(keyguardState, KeyguardState.GLANCEABLE_HUB));
        this.transitionAnimation = flowBuilder;
        final int i = 0;
        this.dreamOverlayTranslationX = FlowKt.transformLatest(configurationInteractor.directionalDimensionPixelSize(0, R.dimen.dreaming_to_hub_transition_dream_overlay_translation_x), new DreamingToGlanceableHubTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
        DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0 dreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0 = new DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0();
        dreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.dreamAlpha$delegate = LazyKt__LazyJVMKt.lazy(dreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0);
        Duration.Companion companion2 = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        this.dreamOverlayAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(167, durationUnit), new DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1(0), 0L, null, null, null, null, "DREAMING->GLANCEABLE_HUB: dreamOverlayAlpha", 124);
        final int i2 = 1;
        Flow flowM6021sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, j, new DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1(1), 0L, null, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i) {
                    case 0:
                        int i3 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i4 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i2) {
                    case 0:
                        int i3 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i4 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, null, null, 204);
        DreamingToGlanceableHubTransitionViewModel$special$$inlined$map$1 dreamingToGlanceableHubTransitionViewModel$special$$inlined$map$1 = new DreamingToGlanceableHubTransitionViewModel$special$$inlined$map$1();
        dreamingToGlanceableHubTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowM6021sharedFlow74qcysc$default;
        VarHandle.storeStoreFence();
        this.showUmo = dreamingToGlanceableHubTransitionViewModel$special$$inlined$map$1;
        this.deviceEntryParentViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(167, durationUnit), new DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1(2), DurationKt.toDuration(167, durationUnit), null, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i2) {
                    case 0:
                        int i3 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i4 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i2) {
                    case 0:
                        int i3 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i4 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, null, null, 200);
        this.windowBlurRadius = factory.create(flowBuilder).getBlurProvider().getEnterBlurRadius();
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getDreamAlpha() {
        return (Flow) this.dreamAlpha$delegate.getValue();
    }

    public final Flow getDreamOverlayAlpha() {
        return this.dreamOverlayAlpha;
    }

    public final Flow getDreamOverlayTranslationX() {
        return this.dreamOverlayTranslationX;
    }

    public final Flow getShowUmo() {
        return this.showUmo;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public /* bridge */ /* synthetic */ Flow getZoomOut() {
        return super.getZoomOut();
    }
}
