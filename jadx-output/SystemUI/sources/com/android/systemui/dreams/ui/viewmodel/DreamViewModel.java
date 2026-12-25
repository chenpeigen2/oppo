package com.android.systemui.dreams.ui.viewmodel;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.viewmodel.DreamingToGlanceableHubTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DreamingToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GoneToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.ToLockscreenEndStateTransitionViewModel;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DreamViewModel extends FlowDumperImpl {
    private final CommunalInteractor communalInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final Flow dreamAlpha;
    private final Flow dreamOverlayAlpha;
    private final Flow dreamOverlayTranslationX;
    private final Flow dreamOverlayTranslationY;
    private final FromDreamingTransitionInteractor fromDreamingTransitionInteractor;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Flow statusBarAlpha;
    private final ToLockscreenEndStateTransitionViewModel toLockscreenEndStateTransitionViewModel;
    private final DreamingToLockscreenTransitionViewModel toLockscreenTransitionViewModel;
    private final Flow transitionEnded;
    private final Flow transitioningFromOrToDream;
    private final UserTracker userTracker;

    public DreamViewModel(ConfigurationInteractor configurationInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, GlanceableHubToDreamingTransitionViewModel glanceableHubToDreamingTransitionViewModel, DreamingToGlanceableHubTransitionViewModel dreamingToGlanceableHubTransitionViewModel, LockscreenToDreamingTransitionViewModel lockscreenToDreamingTransitionViewModel, GoneToDreamingTransitionViewModel goneToDreamingTransitionViewModel, DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel, ToLockscreenEndStateTransitionViewModel toLockscreenEndStateTransitionViewModel, FromDreamingTransitionInteractor fromDreamingTransitionInteractor, CommunalInteractor communalInteractor, CommunalSettingsInteractor communalSettingsInteractor, KeyguardUpdateMonitor keyguardUpdateMonitor, UserTracker userTracker, DumpManager dumpManager) {
        super(dumpManager, null);
        this.toLockscreenTransitionViewModel = dreamingToLockscreenTransitionViewModel;
        this.toLockscreenEndStateTransitionViewModel = toLockscreenEndStateTransitionViewModel;
        this.fromDreamingTransitionInteractor = fromDreamingTransitionInteractor;
        this.communalInteractor = communalInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.userTracker = userTracker;
        this.dreamOverlayTranslationX = FlowKt.distinctUntilChanged(FlowKt.merge(dreamingToGlanceableHubTransitionViewModel.getDreamOverlayTranslationX(), glanceableHubToDreamingTransitionViewModel.getDreamOverlayTranslationX()));
        this.dreamOverlayTranslationY = FlowKt.transformLatest(configurationInteractor.dimensionPixelSize(R.dimen.dream_overlay_exit_y_offset), new DreamViewModel$special$$inlined$flatMapLatest$1(null, this));
        this.dreamAlpha = dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.merge(dreamingToLockscreenTransitionViewModel.getDreamOverlayAlpha(), toLockscreenEndStateTransitionViewModel.getDreamOverlayAlpha(), dreamingToGlanceableHubTransitionViewModel.getDreamAlpha())), "dreamAlpha");
        this.dreamOverlayAlpha = FlowKt.distinctUntilChanged(FlowKt.merge(dreamingToLockscreenTransitionViewModel.getDreamOverlayAlpha(), toLockscreenEndStateTransitionViewModel.getDreamOverlayAlpha(), dreamingToGlanceableHubTransitionViewModel.getDreamOverlayAlpha(), glanceableHubToDreamingTransitionViewModel.getDreamOverlayAlpha()));
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.DREAMING;
        Flow flowTransition = keyguardTransitionInteractor.transition(Edge.Companion.create$default(companion, keyguardState, null, 2));
        DreamViewModel$special$$inlined$map$1 dreamViewModel$special$$inlined$map$1 = new DreamViewModel$special$$inlined$map$1(1);
        dreamViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        this.transitionEnded = dreamViewModel$special$$inlined$map$1;
        StateFlow startedKeyguardTransitionStep = keyguardTransitionInteractor.getStartedKeyguardTransitionStep();
        DreamViewModel$special$$inlined$map$1 dreamViewModel$special$$inlined$map$12 = new DreamViewModel$special$$inlined$map$1(0);
        dreamViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = startedKeyguardTransitionStep;
        VarHandle.storeStoreFence();
        this.transitioningFromOrToDream = FlowKt.distinctUntilChanged(BooleanFlowOperators.anyOf(dreamViewModel$special$$inlined$map$12, keyguardTransitionInteractor.isInTransition(Edge.Companion.create$default(companion, keyguardState, null, 2), null)));
        Flow statusBarAlpha = dreamingToLockscreenTransitionViewModel.getStatusBarAlpha();
        Flow statusBarAlpha2 = toLockscreenEndStateTransitionViewModel.getStatusBarAlpha();
        Flow statusBarAlpha3 = lockscreenToDreamingTransitionViewModel.getStatusBarAlpha();
        Flow statusBarAlpha4 = goneToDreamingTransitionViewModel.getStatusBarAlpha();
        DreamViewModel$special$$inlined$map$1 dreamViewModel$special$$inlined$map$13 = new DreamViewModel$special$$inlined$map$1(2);
        dreamViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = dreamViewModel$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.statusBarAlpha = dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.merge(statusBarAlpha, statusBarAlpha2, statusBarAlpha3, statusBarAlpha4, dreamViewModel$special$$inlined$map$13)), "statusBarAlphaByDream");
    }

    public final Flow getDreamAlpha() {
        return this.dreamAlpha;
    }

    public final Flow getDreamOverlayAlpha() {
        return this.dreamOverlayAlpha;
    }

    public final Flow getDreamOverlayTranslationX() {
        return this.dreamOverlayTranslationX;
    }

    public final Flow getDreamOverlayTranslationY() {
        return this.dreamOverlayTranslationY;
    }

    public final Flow getStatusBarAlpha() {
        return this.statusBarAlpha;
    }

    public final Flow getTransitionEnded() {
        return this.transitionEnded;
    }

    public final Flow getTransitioningFromOrToDream() {
        return this.transitioningFromOrToDream;
    }

    public final void startTransitionFromDream() {
        this.fromDreamingTransitionInteractor.startTransitionFromDream(this.communalSettingsInteractor.isV2FlagEnabled() ? ((Boolean) this.communalSettingsInteractor.getAutoOpenEnabled().getValue()).booleanValue() : ((Boolean) this.communalInteractor.isCommunalEnabled().getValue()).booleanValue() && !this.keyguardUpdateMonitor.isEncryptedOrLockdown(this.userTracker.getUserId()));
    }
}
