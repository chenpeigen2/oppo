package com.android.systemui.statusbar.policy.profile.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.policy.profile.data.repository.ManagedProfileRepository;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ManagedProfileInteractor {
    private final Flow currentProfileInfo;
    private final Flow shouldShowProfileInfo;

    public ManagedProfileInteractor(ManagedProfileRepository managedProfileRepository, KeyguardTransitionInteractor keyguardTransitionInteractor, DeviceEntryInteractor deviceEntryInteractor) {
        Flow flowCombine = FlowKt.combine(deviceEntryInteractor.isDeviceEntered(), keyguardTransitionInteractor.isFinishedIn(Scenes.Occluded, KeyguardState.OCCLUDED), new ManagedProfileInteractor$shouldShowProfileInfo$1(3, null));
        this.shouldShowProfileInfo = flowCombine;
        this.currentProfileInfo = FlowKt.combine(managedProfileRepository.getCurrentProfileInfo(), flowCombine, new ManagedProfileInteractor$currentProfileInfo$1(3, null));
    }

    public final Flow getCurrentProfileInfo() {
        return this.currentProfileInfo;
    }
}
