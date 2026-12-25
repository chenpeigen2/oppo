package com.oplus.systemui.keyguard.ui.viewmodel;

import android.content.Context;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.animation.view.LaunchableImageView;
import com.android.systemui.doze.util.BurnInHelperWrapper;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.systemui.shade.NotificationPanelViewControllerExImp;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExtImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardBottomAreaViewModel {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardBottomAreaViewModel";
    private final Flow alpha;
    private final Flow bottomAreaScale;
    private final Flow bottomAreaScaleFromPanel;
    private final BurnInHelperWrapper burnInHelperWrapper;
    private final Flow buttonAlpha;
    private final Flow buttonAlphaFromPanelAnim;
    private final Context context;
    private final Flow endButton;
    private final Flow isOverlayContainerVisible;
    private final Lazy keyguardBottomAreaColorHelper;
    private final KeyguardInteractor keyguardInteractor;
    private final Lazy lockscreenShadeTransitionControllerEx;
    private final Lazy notificationPanelViewControllerExImp;
    private final Lazy notificationStackScrollLayoutControllerExtImpl;
    private final Lazy oplusPanelKeyguardAnimControllerImpl;
    private final MutableStateFlow orientationAlpha;
    private final MutableStateFlow previewMode;
    private final KeyguardQuickAffordanceInteractor quickAffordanceInteractor;
    private final MutableStateFlow selectedPreviewSlotId;
    private final OplusSeparateNotificationAndQSState separateStateManager;
    private final ShadeInteractor shadeInteractor;
    private final ShadeRepository shadeRepository;
    private final Flow startButton;
    private final Flow transitionAlpha;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class PreviewMode {
        public final boolean isInPreviewMode;
        public final boolean shouldHighlightSelectedAffordance;

        public PreviewMode(boolean z, boolean z2) {
            this.isInPreviewMode = z;
            this.shouldHighlightSelectedAffordance = z2;
        }

        public final PreviewMode copy(boolean z, boolean z2) {
            return new PreviewMode(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreviewMode)) {
                return false;
            }
            PreviewMode previewMode = (PreviewMode) obj;
            return this.isInPreviewMode == previewMode.isInPreviewMode && this.shouldHighlightSelectedAffordance == previewMode.shouldHighlightSelectedAffordance;
        }

        public final boolean getShouldHighlightSelectedAffordance() {
            return this.shouldHighlightSelectedAffordance;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.shouldHighlightSelectedAffordance) + (Boolean.hashCode(this.isInPreviewMode) * 31);
        }

        public String toString() {
            return IconProvider$$ExternalSyntheticOutline0.m("PreviewMode(isInPreviewMode=", ", shouldHighlightSelectedAffordance=", ")", this.isInPreviewMode, this.shouldHighlightSelectedAffordance);
        }
    }

    /* renamed from: $r8$lambda$OXgSf2fw7wyuVLozhJdDP-9Tgc4, reason: not valid java name */
    public static Unit m10252$r8$lambda$OXgSf2fw7wyuVLozhJdDP9Tgc4(OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel, KeyguardQuickAffordanceViewModel.OnClickedParameters onClickedParameters) {
        oplusKeyguardBottomAreaViewModel.quickAffordanceInteractor.onQuickAffordanceTriggered(onClickedParameters.getConfigKey(), onClickedParameters.getExpandable(), onClickedParameters.getSlotId(), onClickedParameters.getAction());
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$rMN3VccS7cpaRH7rWjW5IAchkW4(OplusKeyguardBottomAreaViewModel oplusKeyguardBottomAreaViewModel, String str, LaunchableImageView launchableImageView) {
        oplusKeyguardBottomAreaViewModel.quickAffordanceInteractor.setPreview(str, launchableImageView);
        return Unit.INSTANCE;
    }

    public OplusKeyguardBottomAreaViewModel(Context context, KeyguardInteractor keyguardInteractor, KeyguardQuickAffordanceInteractor keyguardQuickAffordanceInteractor, BurnInHelperWrapper burnInHelperWrapper, ShadeInteractor shadeInteractor, ShadeRepository shadeRepository, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5) {
        this.context = context;
        this.keyguardInteractor = keyguardInteractor;
        this.quickAffordanceInteractor = keyguardQuickAffordanceInteractor;
        this.burnInHelperWrapper = burnInHelperWrapper;
        this.shadeInteractor = shadeInteractor;
        this.shadeRepository = shadeRepository;
        this.separateStateManager = oplusSeparateNotificationAndQSState;
        this.lockscreenShadeTransitionControllerEx = lazy;
        this.notificationPanelViewControllerExImp = lazy2;
        this.oplusPanelKeyguardAnimControllerImpl = lazy3;
        this.keyguardBottomAreaColorHelper = lazy4;
        this.notificationStackScrollLayoutControllerExtImpl = lazy5;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new PreviewMode(false, false));
        this.previewMode = MutableStateFlow;
        this.selectedPreviewSlotId = StateFlowKt.MutableStateFlow("bottom_start");
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(Float.valueOf(1.0f));
        this.orientationAlpha = MutableStateFlow2;
        this.startButton = FlowKt.transformLatest(MutableStateFlow, new OplusKeyguardBottomAreaViewModel$button$$inlined$flatMapLatest$1(null, this, KeyguardQuickAffordancePosition.BOTTOM_START));
        this.endButton = FlowKt.transformLatest(MutableStateFlow, new OplusKeyguardBottomAreaViewModel$button$$inlined$flatMapLatest$1(null, this, KeyguardQuickAffordancePosition.BOTTOM_END));
        StateFlow stateFlowIsDozing = keyguardInteractor.isDozing();
        OplusKeyguardBottomAreaViewModel$special$$inlined$map$1 oplusKeyguardBottomAreaViewModel$special$$inlined$map$1 = new OplusKeyguardBottomAreaViewModel$special$$inlined$map$1(0);
        oplusKeyguardBottomAreaViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsDozing;
        VarHandle.storeStoreFence();
        this.isOverlayContainerVisible = FlowKt.distinctUntilChanged(oplusKeyguardBottomAreaViewModel$special$$inlined$map$1);
        Flow flowTransformLatest = FlowKt.transformLatest(MutableStateFlow, new OplusKeyguardBottomAreaViewModel$special$$inlined$flatMapLatest$1(this, null));
        this.alpha = flowTransformLatest;
        this.transitionAlpha = FlowKt.distinctUntilChanged(FlowKt.combine(shadeInteractor.getQsExpansion(), shadeRepository.getLegacyShadeExpansion(), ((OplusLockscreenShadeTransitionControllerEx) lazy.get()).getLockscreenAnimFraction(), new OplusKeyguardBottomAreaViewModel$transitionAlpha$1(this, null)));
        this.bottomAreaScale = FlowKt.distinctUntilChanged(FlowKt.combine(((OplusPanelKeyguardAnimControllerImpl) lazy3.get()).getBottomAreaAnimScale(), ((NotificationStackScrollLayoutControllerExtImpl) lazy5.get()).getViewScaleFromPanelFlow(), new OplusKeyguardBottomAreaViewModel$bottomAreaScale$1(3, null)));
        Flow bottomButtonAnimAlpha = ((OplusPanelKeyguardAnimControllerImpl) lazy3.get()).getBottomButtonAnimAlpha();
        this.buttonAlphaFromPanelAnim = bottomButtonAnimAlpha;
        this.buttonAlpha = FlowKt.combine(flowTransformLatest, bottomButtonAnimAlpha, MutableStateFlow2, new OplusKeyguardBottomAreaViewModel$buttonAlpha$1(4, null));
        StateFlow legacyShadeExpansion = shadeRepository.getLegacyShadeExpansion();
        OplusKeyguardBottomAreaViewModel$special$$inlined$map$1 oplusKeyguardBottomAreaViewModel$special$$inlined$map$12 = new OplusKeyguardBottomAreaViewModel$special$$inlined$map$1(1);
        oplusKeyguardBottomAreaViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = legacyShadeExpansion;
        VarHandle.storeStoreFence();
        this.bottomAreaScaleFromPanel = FlowKt.distinctUntilChanged(oplusKeyguardBottomAreaViewModel$special$$inlined$map$12);
    }

    public final void enablePreviewMode(String str, boolean z) {
        this.previewMode.setValue(new PreviewMode(true, z));
        if (str == null) {
            str = "bottom_start";
        }
        onPreviewSlotSelected(str);
    }

    public final Flow getAlpha() {
        return this.alpha;
    }

    public final Flow getBottomAreaScale() {
        return this.bottomAreaScale;
    }

    public final Flow getBottomAreaScaleFromPanel() {
        return this.bottomAreaScaleFromPanel;
    }

    public final Flow getButtonAlpha() {
        return this.buttonAlpha;
    }

    public final Flow getButtonAlphaFromPanelAnim() {
        return this.buttonAlphaFromPanelAnim;
    }

    public final Flow getEndButton() {
        return this.endButton;
    }

    public final MutableStateFlow getPreviewMode() {
        return this.previewMode;
    }

    public final Flow getStartButton() {
        return this.startButton;
    }

    public final Pair<Float, Float> getTargetScaleFadePivot() {
        return ((NotificationPanelViewControllerExImp) this.notificationPanelViewControllerExImp.get()).getTargetScaleFadePivot();
    }

    public final Flow getTransitionAlpha() {
        return this.transitionAlpha;
    }

    public final Flow indicationAreaTranslationY(int i) {
        Flow dozeAmount = this.keyguardInteractor.getDozeAmount();
        OplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1 oplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1 = new OplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1();
        oplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1.$this_unsafeTransform$inlined = dozeAmount;
        oplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1.this$0 = this;
        oplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1.$defaultBurnInOffset$inlined = i;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(oplusKeyguardBottomAreaViewModel$indicationAreaTranslationY$$inlined$map$1);
    }

    public final Flow isOverlayContainerVisible() {
        return this.isOverlayContainerVisible;
    }

    public final void onPreviewSlotSelected(String str) {
        this.selectedPreviewSlotId.setValue(str);
    }

    public final void updateOrientationAlpha(float f) {
        this.orientationAlpha.setValue(Float.valueOf(RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f)));
    }
}
