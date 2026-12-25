package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.R;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.keyguard.dagger.GlanceableHubBlurComponent;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlanceableHubToDreamingTransitionViewModel implements DeviceEntryIconTransition, GlanceableHubTransition {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Companion Companion = new Companion();
    public static final long FROM_GLANCEABLE_HUB_DURATION;
    private final GlanceableHubBlurComponent.Factory blurFactory;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow dreamOverlayAlpha;
    private final Flow dreamOverlayTranslationX;
    private final Flow showUmo;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getFROM_GLANCEABLE_HUB_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6044getFROM_GLANCEABLE_HUB_DURATIONUwyO8pc() {
            return GlanceableHubToDreamingTransitionViewModel.FROM_GLANCEABLE_HUB_DURATION;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        FROM_GLANCEABLE_HUB_DURATION = DurationKt.toDuration(1, DurationUnit.SECONDS);
    }

    public GlanceableHubToDreamingTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, ConfigurationInteractor configurationInteractor, GlanceableHubBlurComponent.Factory factory) {
        this.blurFactory = factory;
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Communal;
        KeyguardState keyguardState = KeyguardState.DREAMING;
        Edge.ContentToState contentToStateCreate = companion.create(sceneKey, keyguardState);
        long j = FROM_GLANCEABLE_HUB_DURATION;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(j, contentToStateCreate).setupWithoutSceneContainer(companion.create(KeyguardState.GLANCEABLE_HUB, keyguardState));
        this.transitionAnimation = flowBuilder;
        Duration.Companion companion2 = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        final int i = 0;
        this.dreamOverlayAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(167, durationUnit), new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i) {
                    case 0:
                    case 1:
                        f.floatValue();
                        int i2 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        return f;
                    default:
                        float fFloatValue = f.floatValue();
                        int i3 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        return Float.valueOf(1.0f - fFloatValue);
                }
            }
        }, DurationKt.toDuration(167, durationUnit), null, null, null, null, "GLANCEABLE_HUB->DREAMING: dreamOverlayAlpha", 120);
        this.dreamOverlayTranslationX = FlowKt.transformLatest(configurationInteractor.directionalDimensionPixelSize(0, R.dimen.hub_to_dreaming_transition_dream_overlay_translation_x), new GlanceableHubToDreamingTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
        final int i2 = 1;
        Flow flowM6021sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, j, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i2) {
                    case 0:
                    case 1:
                        f.floatValue();
                        int i22 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        return f;
                    default:
                        float fFloatValue = f.floatValue();
                        int i3 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        return Float.valueOf(1.0f - fFloatValue);
                }
            }
        }, 0L, null, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i) {
                    case 0:
                        int i3 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i4 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i2) {
                    case 0:
                        int i3 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i4 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, null, null, 204);
        GlanceableHubToDreamingTransitionViewModel$special$$inlined$map$1 glanceableHubToDreamingTransitionViewModel$special$$inlined$map$1 = new GlanceableHubToDreamingTransitionViewModel$special$$inlined$map$1();
        glanceableHubToDreamingTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowM6021sharedFlow74qcysc$default;
        VarHandle.storeStoreFence();
        this.showUmo = glanceableHubToDreamingTransitionViewModel$special$$inlined$map$1;
        long duration = DurationKt.toDuration(167, durationUnit);
        final int i3 = 2;
        this.deviceEntryParentViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i3) {
                    case 0:
                    case 1:
                        f.floatValue();
                        int i22 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        return f;
                    default:
                        float fFloatValue = f.floatValue();
                        int i32 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        return Float.valueOf(1.0f - fFloatValue);
                }
            }
        }, 0L, null, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i) {
                    case 0:
                        int i32 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i4 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, new Function0() { // from class: com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                switch (i) {
                    case 0:
                        int i32 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 0.0f;
                        break;
                    default:
                        int i4 = GlanceableHubToDreamingTransitionViewModel.$r8$clinit;
                        f = 1.0f;
                        break;
                }
                return Float.valueOf(f);
            }
        }, null, null, 204);
        this.windowBlurRadius = factory.create(flowBuilder).getBlurProvider().getExitBlurRadius();
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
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
