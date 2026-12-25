package com.android.systemui.keyguard.ui.viewmodel;

import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardQuickAffordancesCombinedViewModel {
    public static final Companion Companion = new Companion();
    private final CoroutineScope applicationScope;
    private final Flow areQuickAffordancesFullyOpaque;
    private final Flow endButton;
    private final Flow fadeInAlpha;
    private final Flow fadeOutAlpha;
    private final KeyguardInteractor keyguardInteractor;
    private final MutableStateFlow previewAffordances;
    private final MutableStateFlow previewMode = StateFlowKt.MutableStateFlow(new PreviewMode(false, false));
    private final KeyguardQuickAffordanceInteractor quickAffordanceInteractor;
    private final MutableStateFlow selectedPreviewSlotId;
    private final Flow shadeExpansionAlpha;
    private final Flow showingLockscreen;
    private final Flow startButton;
    private final Flow transitionAlpha;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public static /* synthetic */ void getAFFORDANCE_FULLY_OPAQUE_ALPHA_THRESHOLD$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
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

    public static Unit $r8$lambda$u45vZfffFH1eiwEhK2FZZ0vcAd8(KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel, KeyguardQuickAffordanceViewModel.OnClickedParameters onClickedParameters) {
        keyguardQuickAffordancesCombinedViewModel.quickAffordanceInteractor.onQuickAffordanceTriggered(onClickedParameters.getConfigKey(), onClickedParameters.getExpandable(), onClickedParameters.getSlotId(), onClickedParameters.getAction());
        return Unit.INSTANCE;
    }

    public KeyguardQuickAffordancesCombinedViewModel(CoroutineScope coroutineScope, KeyguardQuickAffordanceInteractor keyguardQuickAffordanceInteractor, KeyguardInteractor keyguardInteractor, ShadeInteractor shadeInteractor, AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel, DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel, DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel, GoneToLockscreenTransitionViewModel goneToLockscreenTransitionViewModel, OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel, OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel, PrimaryBouncerToLockscreenTransitionViewModel primaryBouncerToLockscreenTransitionViewModel, GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel, LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel, LockscreenToDozingTransitionViewModel lockscreenToDozingTransitionViewModel, LockscreenToDreamingTransitionViewModel lockscreenToDreamingTransitionViewModel, LockscreenToGoneTransitionViewModel lockscreenToGoneTransitionViewModel, LockscreenToOccludedTransitionViewModel lockscreenToOccludedTransitionViewModel, LockscreenToPrimaryBouncerTransitionViewModel lockscreenToPrimaryBouncerTransitionViewModel, LockscreenToGlanceableHubTransitionViewModel lockscreenToGlanceableHubTransitionViewModel, ToLockscreenEndStateTransitionViewModel toLockscreenEndStateTransitionViewModel, ToAodEndStateTransitionViewModel toAodEndStateTransitionViewModel, ToDozingEndStateTransitionViewModel toDozingEndStateTransitionViewModel, KeyguardTransitionInteractor keyguardTransitionInteractor) {
        this.applicationScope = coroutineScope;
        this.quickAffordanceInteractor = keyguardQuickAffordanceInteractor;
        this.keyguardInteractor = keyguardInteractor;
        Flow flowIsFinishedIn = keyguardTransitionInteractor.isFinishedIn(KeyguardState.LOCKSCREEN);
        this.showingLockscreen = flowIsFinishedIn;
        Flow flowCombine = FlowKt.combine(flowIsFinishedIn, shadeInteractor.getAnyExpansion(), new KeyguardQuickAffordancesCombinedViewModel$shadeExpansionAlpha$2(3, null));
        this.shadeExpansionAlpha = flowCombine;
        this.selectedPreviewSlotId = StateFlowKt.MutableStateFlow("bottom_start");
        Flow flowMerge = FlowKt.merge(aodToLockscreenTransitionViewModel.getShortcutsAlpha(), dozingToLockscreenTransitionViewModel.getShortcutsAlpha(), dreamingToLockscreenTransitionViewModel.getShortcutsAlpha(), goneToLockscreenTransitionViewModel.getShortcutsAlpha(), occludedToLockscreenTransitionViewModel.getShortcutsAlpha(), offToLockscreenTransitionViewModel.getShortcutsAlpha(), primaryBouncerToLockscreenTransitionViewModel.getShortcutsAlpha(), glanceableHubToLockscreenTransitionViewModel.getShortcutsAlpha(), toLockscreenEndStateTransitionViewModel.getShortcutsAlpha());
        this.fadeInAlpha = flowMerge;
        Flow flowMerge2 = FlowKt.merge(lockscreenToAodTransitionViewModel.getShortcutsAlpha(), lockscreenToDozingTransitionViewModel.getShortcutsAlpha(), lockscreenToDreamingTransitionViewModel.getShortcutsAlpha(), lockscreenToGoneTransitionViewModel.getShortcutsAlpha(), lockscreenToOccludedTransitionViewModel.getShortcutsAlpha(), lockscreenToPrimaryBouncerTransitionViewModel.getShortcutsAlpha(), lockscreenToGlanceableHubTransitionViewModel.getShortcutsAlpha(), toAodEndStateTransitionViewModel.getShortcutsAlpha(), toDozingEndStateTransitionViewModel.getShortcutsAlpha(), flowCombine);
        this.fadeOutAlpha = flowMerge2;
        StateFlow stateFlowStateIn = FlowKt.stateIn(FlowExtKt.flowName(FlowKt.merge(flowMerge, flowMerge2), "transitionAlpha"), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Float.valueOf(0.0f));
        this.transitionAlpha = stateFlowStateIn;
        KeyguardQuickAffordancesCombinedViewModel$special$$inlined$map$1 keyguardQuickAffordancesCombinedViewModel$special$$inlined$map$1 = new KeyguardQuickAffordancesCombinedViewModel$special$$inlined$map$1();
        keyguardQuickAffordancesCombinedViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.areQuickAffordancesFullyOpaque = FlowKt.distinctUntilChanged(keyguardQuickAffordancesCombinedViewModel$special$$inlined$map$1);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(MapsKt__MapsKt.emptyMap());
        this.previewAffordances = MutableStateFlow;
        this.startButton = LatestConflatedKt.flatMapLatestConflated(MutableStateFlow, new KeyguardQuickAffordancesCombinedViewModel$startButton$1(this, null));
        this.endButton = LatestConflatedKt.flatMapLatestConflated(MutableStateFlow, new KeyguardQuickAffordancesCombinedViewModel$endButton$1(this, null));
    }

    public static final Flow access$button(KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel, KeyguardQuickAffordancePosition keyguardQuickAffordancePosition, String str) {
        keyguardQuickAffordancesCombinedViewModel.getClass();
        FlowTracing flowTracing = FlowTracing.INSTANCE;
        Flow flowTransformLatest = FlowKt.transformLatest(keyguardQuickAffordancesCombinedViewModel.previewMode, new KeyguardQuickAffordancesCombinedViewModel$button$$inlined$flatMapLatest$1(null, keyguardQuickAffordancesCombinedViewModel, keyguardQuickAffordancePosition, str));
        KeyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda0 keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda0 = new KeyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda0();
        keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda0.f$0 = keyguardQuickAffordancePosition;
        VarHandle.storeStoreFence();
        return flowTracing.traceEmissionCount(flowTransformLatest, (Function0) keyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda0, false);
    }

    public final void enablePreviewMode(String str, boolean z) {
        PreviewMode previewMode = new PreviewMode(true, z);
        if (str == null) {
            str = "bottom_start";
        }
        onPreviewSlotSelected(str);
        this.previewMode.setValue(previewMode);
    }

    public final Flow getEndButton() {
        return this.endButton;
    }

    public final Flow getStartButton() {
        return this.startButton;
    }

    public final Flow getTransitionAlpha() {
        return this.transitionAlpha;
    }

    public final Icon nonTintedIcon(Icon icon) {
        if (icon instanceof Icon.Loaded) {
            ((Icon.Loaded) icon).getDrawable().setTintList(null);
        }
        return icon;
    }

    public final void onClearPreviewQuickAffordances() {
        this.previewAffordances.setValue(MapsKt__MapsKt.emptyMap());
    }

    public final void onPreviewQuickAffordanceSelected(String str, String str2) {
        KeyguardQuickAffordancePosition keyguardQuickAffordancePosition = KeyguardQuickAffordancePosition.Companion.parseKeyguardQuickAffordancePosition(str);
        if (keyguardQuickAffordancePosition == null) {
            return;
        }
        MutableStateFlow mutableStateFlow = this.previewAffordances;
        Map mutableMap = MapsKt__MapsKt.toMutableMap((Map) mutableStateFlow.getValue());
        mutableMap.put(keyguardQuickAffordancePosition, str2);
        mutableStateFlow.setValue(new HashMap(mutableMap));
    }

    public final void onPreviewSlotSelected(String str) {
        this.selectedPreviewSlotId.setValue(str);
    }
}
