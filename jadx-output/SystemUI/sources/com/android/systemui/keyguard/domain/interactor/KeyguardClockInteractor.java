package com.android.systemui.keyguard.domain.interactor;

import com.android.keyguard.ClockEventController;
import com.android.systemui.keyguard.data.repository.KeyguardClockRepository;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.AODPromotedNotificationInteractor;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import com.android.systemui.wallpapers.domain.interactor.WallpaperFocalAreaInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardClockInteractor {
    private final CoroutineScope applicationScope;
    private final Flow areAnyNotificationsPresent;
    private final ClockEventController clock$receiver;
    private final ClockEventController clockEventController;
    private final Flow clockShouldBeCentered;
    private final StateFlow clockSize;
    private final StateFlow currentClock;
    private final Flow currentClockId;
    private final Flow dynamicClockSize;
    private final Flow forcedClockSize;
    private final Flow isAodPromotedNotificationPresent;
    private final Flow isOnAod;
    private final KeyguardClockRepository keyguardClockRepository;
    private final StateFlow selectedClockSize;
    private final WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor;

    public KeyguardClockInteractor(MediaCarouselInteractor mediaCarouselInteractor, ActiveNotificationsInteractor activeNotificationsInteractor, AODPromotedNotificationInteractor aODPromotedNotificationInteractor, ShadeModeInteractor shadeModeInteractor, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, HeadsUpNotificationInteractor headsUpNotificationInteractor, CoroutineScope coroutineScope, KeyguardClockRepository keyguardClockRepository, WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor) {
        this.applicationScope = coroutineScope;
        this.keyguardClockRepository = keyguardClockRepository;
        this.wallpaperFocalAreaInteractor = wallpaperFocalAreaInteractor;
        StateFlow currentKeyguardState = keyguardTransitionInteractor.getCurrentKeyguardState();
        KeyguardClockInteractor$special$$inlined$map$1 keyguardClockInteractor$special$$inlined$map$1 = new KeyguardClockInteractor$special$$inlined$map$1(0);
        keyguardClockInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = currentKeyguardState;
        VarHandle.storeStoreFence();
        this.isOnAod = keyguardClockInteractor$special$$inlined$map$1;
        StateFlow selectedClockSize = keyguardClockRepository.getSelectedClockSize();
        this.selectedClockSize = selectedClockSize;
        this.forcedClockSize = keyguardClockRepository.getForcedClockSize();
        this.currentClockId = keyguardClockRepository.getCurrentClockId();
        this.currentClock = keyguardClockRepository.getCurrentClock();
        this.clockEventController = keyguardClockRepository.getClockEventController();
        this.clock$receiver = keyguardClockRepository.getClockEventController();
        Flow flowIsPresent = aODPromotedNotificationInteractor.isPresent();
        this.isAodPromotedNotificationPresent = flowIsPresent;
        Flow flowCombine = FlowKt.combine(activeNotificationsInteractor.getAreAnyNotificationsPresent(), flowIsPresent, new KeyguardClockInteractor$areAnyNotificationsPresent$1(3, null));
        this.areAnyNotificationsPresent = flowCombine;
        this.dynamicClockSize = keyguardClockRepository.mo5958getClockSize();
        this.clockSize = FlowKt.stateIn(LatestConflatedKt.flatMapLatestConflated(selectedClockSize, new KeyguardClockInteractor$clockSize$1(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), ClockSize.LARGE);
        StateFlow stateFlowIsFullWidthShade = shadeModeInteractor.isFullWidthShade();
        StateFlow dozeTransitionModel = keyguardInteractor.getDozeTransitionModel();
        StateFlow startedKeyguardTransitionStep = keyguardTransitionInteractor.getStartedKeyguardTransitionStep();
        KeyguardClockInteractor$special$$inlined$map$1 keyguardClockInteractor$special$$inlined$map$12 = new KeyguardClockInteractor$special$$inlined$map$1(1);
        keyguardClockInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = startedKeyguardTransitionStep;
        VarHandle.storeStoreFence();
        Flow[] flowArr = {stateFlowIsFullWidthShade, flowCombine, flowIsPresent, dozeTransitionModel, keyguardClockInteractor$special$$inlined$map$12, keyguardInteractor.isPulsing()};
        KeyguardClockInteractor$special$$inlined$map$1 keyguardClockInteractor$special$$inlined$map$13 = new KeyguardClockInteractor$special$$inlined$map$1(2);
        keyguardClockInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        this.clockShouldBeCentered = FlowKt.filterNotNull(keyguardClockInteractor$special$$inlined$map$13);
    }

    public final ClockController getClock() {
        return this.clock$receiver.getClock();
    }

    public final ClockEventController getClockEventController() {
        return this.clockEventController;
    }

    public final Flow getClockShouldBeCentered() {
        return this.clockShouldBeCentered;
    }

    public final StateFlow getClockSize() {
        return this.clockSize;
    }

    public final StateFlow getCurrentClock() {
        return this.currentClock;
    }

    public final Float getCurrentClockFontAxesWidth() {
        return this.keyguardClockRepository.getCurrentClockFontAxesWidth();
    }

    public final Flow getCurrentClockId() {
        return this.currentClockId;
    }

    public final Flow getForcedClockSize() {
        return this.forcedClockSize;
    }

    public final KeyguardClockRepository getKeyguardClockRepository() {
        return this.keyguardClockRepository;
    }

    public final String getRenderedClockId() {
        ClockConfig config;
        String id;
        ClockController clock = getClock();
        return (clock == null || (config = clock.getConfig()) == null || (id = config.getId()) == null) ? "MISSING_CLOCK_ID" : id;
    }

    public final StateFlow getSelectedClockSize() {
        return this.selectedClockSize;
    }

    public final void handleFidgetTap(float f, float f2) {
        ClockController clock;
        if (((Boolean) this.wallpaperFocalAreaInteractor.getHasFocalArea().getValue()).booleanValue()) {
            this.wallpaperFocalAreaInteractor.sendTapPosition(f, f2);
            return;
        }
        ClockEventController clockEventController = this.clockEventController;
        if (clockEventController.isPreview || (clock = clockEventController.getClock()) == null) {
            return;
        }
        clock.getSmallClock().getAnimations().onFidgetTap(f, f2);
        clock.getLargeClock().getAnimations().onFidgetTap(f, f2);
    }

    public final Flow isAodPromotedNotificationPresent() {
        return this.isAodPromotedNotificationPresent;
    }

    public final void setClock(ClockController clockController) {
        this.clock$receiver.setClock(clockController);
    }

    public final void setClockSize(ClockSize clockSize) {
        this.keyguardClockRepository.setClockSize(clockSize);
    }

    public final void setNotificationStackDefaultTop(float f) {
        this.wallpaperFocalAreaInteractor.setNotificationDefaultTop(f);
    }
}
