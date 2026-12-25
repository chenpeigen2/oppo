package com.oplus.systemui.keyguard.ui.viewmodel;

import android.content.Context;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.data.repository.KeyguardClockRepository;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimState;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardClockViewModel {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusKeyguardClockViewModel";
    private final MutableStateFlow _suppressSmallSizeDeliverFlow;
    private final Flow clockAlpha;
    private final Flow clockAlphaFromPanel;
    private final Flow clockScale;
    private final Flow clockScaleFromPanel;
    private final Flow clockScaleFromPanelAnim;
    private final StateFlow clockSizeStateFlow;
    private final Context context;
    private final Lazy keyguardBottomAreaColorHelper;
    private final KeyguardClockRepository keyguardClockRepository;
    private final Lazy keyguardStateControllerLazy;
    private final LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager;
    private final Lazy oneShotAnimControllerLazy;
    private final Lazy oneShotAnimStateLazy;
    private final Flow oneshotClockScale;
    private final Flow oneshotClockScaleFromPanel;
    private final StateFlow oneshotClockScaleFromPanelAnim;
    private final CoroutineScope scope;
    private final OplusSeparateNotificationAndQSState separateStateManager;
    private final Flow transformShadeExpansion;
    private final Flow widgetAlpha;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class ClockSizeState {
        private final ClockSize clockSize;
        private final ILockScreenExtStateController.ExtStateEvent extStateEvent;
        public final boolean isStable;
        public final boolean suppressSmallSizeDeliver;

        public ClockSizeState(ClockSize clockSize, boolean z, ILockScreenExtStateController.ExtStateEvent extStateEvent, boolean z2) {
            this.clockSize = clockSize;
            this.isStable = z;
            this.extStateEvent = extStateEvent;
            this.suppressSmallSizeDeliver = z2;
        }

        public final ClockSize component1() {
            return this.clockSize;
        }

        public final ILockScreenExtStateController.ExtStateEvent component3() {
            return this.extStateEvent;
        }

        public final ClockSizeState copy(ClockSize clockSize, boolean z, ILockScreenExtStateController.ExtStateEvent extStateEvent, boolean z2) {
            return new ClockSizeState(clockSize, z, extStateEvent, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClockSizeState)) {
                return false;
            }
            ClockSizeState clockSizeState = (ClockSizeState) obj;
            return this.clockSize == clockSizeState.clockSize && this.isStable == clockSizeState.isStable && Intrinsics.areEqual(this.extStateEvent, clockSizeState.extStateEvent) && this.suppressSmallSizeDeliver == clockSizeState.suppressSmallSizeDeliver;
        }

        public final ClockSize getClockSize() {
            return this.clockSize;
        }

        public final ILockScreenExtStateController.ExtStateEvent getExtStateEvent() {
            return this.extStateEvent;
        }

        public final boolean getSuppressSmallSizeDeliver() {
            return this.suppressSmallSizeDeliver;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.suppressSmallSizeDeliver) + ((this.extStateEvent.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.clockSize.hashCode() * 31, 31, this.isStable)) * 31);
        }

        public String toString() {
            return "ClockSizeState(clockSize=" + this.clockSize + ", isStable=" + this.isStable + ", extStateEvent=" + this.extStateEvent + ", suppressSmallSizeDeliver=" + this.suppressSmallSizeDeliver + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusKeyguardClockViewModel(Context context, CoroutineScope coroutineScope, ShadeInteractor shadeInteractor, ShadeRepository shadeRepository, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, Lazy lazy, Lazy lazy2, Lazy lazy3, KeyguardClockRepository keyguardClockRepository, LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager, Lazy lazy4, Lazy lazy5, Lazy lazy6) {
        this.context = context;
        this.scope = coroutineScope;
        this.separateStateManager = oplusSeparateNotificationAndQSState;
        this.keyguardBottomAreaColorHelper = lazy3;
        this.keyguardClockRepository = keyguardClockRepository;
        this.lockScreenNotificationExtStateManager = lockScreenNotificationExtStateManager;
        this.oneShotAnimControllerLazy = lazy4;
        this.oneShotAnimStateLazy = lazy5;
        this.keyguardStateControllerLazy = lazy6;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._suppressSmallSizeDeliverFlow = MutableStateFlow;
        this.clockSizeStateFlow = FlowKt.stateIn(FlowKt.flow(new OplusKeyguardClockViewModel$clockSizeStateFlow$2$1(this, FlowKt.combine(keyguardClockRepository.mo5958getClockSize(), lockScreenNotificationExtStateManager.getExtStateEvent(), MutableStateFlow, new OplusKeyguardClockViewModel$clockSizeStateFlow$1(4, null)), null)), coroutineScope, SharingStarted.Companion.getEagerly(), new ClockSizeState((ClockSize) keyguardClockRepository.mo5958getClockSize().getValue(), false, (ILockScreenExtStateController.ExtStateEvent) lockScreenNotificationExtStateManager.getExtStateEvent().getValue(), false));
        StateFlow legacyShadeExpansion = shadeRepository.getLegacyShadeExpansion();
        OplusKeyguardClockViewModel$special$$inlined$map$1 oplusKeyguardClockViewModel$special$$inlined$map$1 = new OplusKeyguardClockViewModel$special$$inlined$map$1();
        oplusKeyguardClockViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = legacyShadeExpansion;
        oplusKeyguardClockViewModel$special$$inlined$map$1.$lockscreenShadeTransitionControllerEx$inlined = lazy;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(oplusKeyguardClockViewModel$special$$inlined$map$1);
        this.transformShadeExpansion = flowDistinctUntilChanged;
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowKt.combine(shadeInteractor.getQsExpansion(), flowDistinctUntilChanged, new OplusKeyguardClockViewModel$clockAlphaFromPanel$1(this, null)));
        this.clockAlphaFromPanel = flowDistinctUntilChanged2;
        this.clockAlpha = FlowKt.combine(flowDistinctUntilChanged2, ((OplusPanelKeyguardAnimControllerImpl) lazy2.get()).getClockAnimAlpha(), ((OplusLockscreenShadeTransitionControllerEx) lazy.get()).getLockscreenAnimFraction(), ((OneShotAnimState) lazy5.get()).getOneShotStateFlow(), new OplusKeyguardClockViewModel$clockAlpha$1(5, null));
        this.widgetAlpha = FlowKt.combine(flowDistinctUntilChanged2, ((OplusPanelKeyguardAnimControllerImpl) lazy2.get()).getClockAnimAlpha(), ((OplusLockscreenShadeTransitionControllerEx) lazy.get()).getLockscreenAnimFraction(), new OplusKeyguardClockViewModel$widgetAlpha$1(this, null));
        Flow clockAnimScale = ((OplusPanelKeyguardAnimControllerImpl) lazy2.get()).getClockAnimScale();
        this.clockScaleFromPanelAnim = clockAnimScale;
        StateFlow oneshotClockAnimScale = ((OplusPanelKeyguardAnimControllerImpl) lazy2.get()).getOneshotClockAnimScale();
        this.oneshotClockScaleFromPanelAnim = oneshotClockAnimScale;
        OplusKeyguardClockViewModel$special$$inlined$map$2 oplusKeyguardClockViewModel$special$$inlined$map$2 = new OplusKeyguardClockViewModel$special$$inlined$map$2(0);
        oplusKeyguardClockViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged3 = FlowKt.distinctUntilChanged(oplusKeyguardClockViewModel$special$$inlined$map$2);
        this.clockScaleFromPanel = flowDistinctUntilChanged3;
        OplusKeyguardClockViewModel$special$$inlined$map$2 oplusKeyguardClockViewModel$special$$inlined$map$22 = new OplusKeyguardClockViewModel$special$$inlined$map$2(1);
        oplusKeyguardClockViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged4 = FlowKt.distinctUntilChanged(oplusKeyguardClockViewModel$special$$inlined$map$22);
        this.oneshotClockScaleFromPanel = flowDistinctUntilChanged4;
        this.clockScale = FlowKt.combine(flowDistinctUntilChanged3, clockAnimScale, new OplusKeyguardClockViewModel$clockScale$1(3, null));
        this.oneshotClockScale = FlowKt.distinctUntilChanged(FlowKt.combine(flowDistinctUntilChanged4, oneshotClockAnimScale, new OplusKeyguardClockViewModel$oneshotClockScale$1(this, lazy2, null)));
    }

    public static final boolean access$shouldUseAnimScaleForWorkshopAod(OplusKeyguardClockViewModel oplusKeyguardClockViewModel, boolean z) {
        oplusKeyguardClockViewModel.getClass();
        SmoothTransitionController companion = SmoothTransitionController.Companion.getInstance(oplusKeyguardClockViewModel.context);
        SmoothTransitionController.SmoothTransitionUiState currentUiState = companion.getCurrentUiState();
        SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState = SmoothTransitionController.SmoothTransitionUiState.WORKSHOP_AOD;
        if (currentUiState == smoothTransitionUiState) {
            return true;
        }
        return z && currentUiState == SmoothTransitionController.SmoothTransitionUiState.UNLOCK && companion.getLastUiState() == smoothTransitionUiState;
    }

    public final Flow getClockAlpha() {
        return this.clockAlpha;
    }

    public final Flow getClockAlphaFromPanel() {
        return this.clockAlphaFromPanel;
    }

    public final Flow getClockScale() {
        return this.clockScale;
    }

    public final StateFlow getClockSizeStateFlow() {
        return this.clockSizeStateFlow;
    }

    public final Flow getOneshotClockScale() {
        return this.oneshotClockScale;
    }

    public final Flow getWidgetAlpha() {
        return this.widgetAlpha;
    }

    public final void setSuppressSmallSizeDeliver(boolean z) {
        if (ScrimUtil.isLowGaussianLevel(this.context, false)) {
            return;
        }
        this._suppressSmallSizeDeliverFlow.setValue(Boolean.valueOf(z));
    }
}
