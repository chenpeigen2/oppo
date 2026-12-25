package com.android.systemui.keyguard.ui.viewmodel;

import android.content.Context;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import dagger.Lazy;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryBackgroundViewModel {
    private final Flow alpha;
    private final Flow color;
    private final Context context;
    private final DeviceEntryIconViewModel deviceEntryIconViewModel;
    private final Lazy sceneInteractor;

    public DeviceEntryBackgroundViewModel(Context context, DeviceEntryIconViewModel deviceEntryIconViewModel, KeyguardTransitionInteractor keyguardTransitionInteractor, ConfigurationInteractor configurationInteractor, AlternateBouncerToAodTransitionViewModel alternateBouncerToAodTransitionViewModel, AlternateBouncerToDozingTransitionViewModel alternateBouncerToDozingTransitionViewModel, AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel, DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel, DreamingToAodTransitionViewModel dreamingToAodTransitionViewModel, DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel, GoneToAodTransitionViewModel goneToAodTransitionViewModel, GoneToDozingTransitionViewModel goneToDozingTransitionViewModel, GoneToLockscreenTransitionViewModel goneToLockscreenTransitionViewModel, LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel, OccludedToAodTransitionViewModel occludedToAodTransitionViewModel, OccludedToDozingTransitionViewModel occludedToDozingTransitionViewModel, OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel, OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel, PrimaryBouncerToAodTransitionViewModel primaryBouncerToAodTransitionViewModel, PrimaryBouncerToDozingTransitionViewModel primaryBouncerToDozingTransitionViewModel, PrimaryBouncerToLockscreenTransitionViewModel primaryBouncerToLockscreenTransitionViewModel, LockscreenToDozingTransitionViewModel lockscreenToDozingTransitionViewModel, GlanceableHubToAodTransitionViewModel glanceableHubToAodTransitionViewModel, GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel, ToLockscreenEndStateTransitionViewModel toLockscreenEndStateTransitionViewModel, ToAodEndStateTransitionViewModel toAodEndStateTransitionViewModel, ToDozingEndStateTransitionViewModel toDozingEndStateTransitionViewModel, WindowRootViewBlurInteractor windowRootViewBlurInteractor, Lazy lazy) {
        this.context = context;
        this.deviceEntryIconViewModel = deviceEntryIconViewModel;
        this.sceneInteractor = lazy;
        this.color = FlowKt.transformLatest(deviceEntryIconViewModel.getUseBackgroundProtection(), new DeviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$1(null, configurationInteractor, windowRootViewBlurInteractor, this));
        this.alpha = FlowKt.transformLatest(deviceEntryIconViewModel.getUseBackgroundProtection(), new DeviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$2(null, alternateBouncerToAodTransitionViewModel, alternateBouncerToDozingTransitionViewModel, aodToLockscreenTransitionViewModel, dozingToLockscreenTransitionViewModel, dreamingToAodTransitionViewModel, dreamingToLockscreenTransitionViewModel, goneToAodTransitionViewModel, goneToDozingTransitionViewModel, goneToLockscreenTransitionViewModel, lockscreenToAodTransitionViewModel, occludedToAodTransitionViewModel, occludedToDozingTransitionViewModel, occludedToLockscreenTransitionViewModel, offToLockscreenTransitionViewModel, primaryBouncerToAodTransitionViewModel, primaryBouncerToDozingTransitionViewModel, primaryBouncerToLockscreenTransitionViewModel, lockscreenToDozingTransitionViewModel, glanceableHubToAodTransitionViewModel, glanceableHubToLockscreenTransitionViewModel, toLockscreenEndStateTransitionViewModel, toAodEndStateTransitionViewModel, toDozingEndStateTransitionViewModel, this, keyguardTransitionInteractor));
    }

    public final Flow getAlpha() {
        return this.alpha;
    }

    public final Flow getColor() {
        return this.color;
    }

    public final Context getContext() {
        return this.context;
    }

    public final DeviceEntryIconViewModel getDeviceEntryIconViewModel() {
        return this.deviceEntryIconViewModel;
    }
}
