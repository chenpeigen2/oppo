package com.android.systemui.keyguard.data.repository;

import com.android.systemui.shared.system.smartspace.SmartspaceState;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class InWindowLauncherUnlockAnimationRepository {
    private final MutableStateFlow isLauncherUnderneath;
    private final MutableStateFlow launcherActivityClass;
    private final MutableStateFlow launcherSmartspaceState;
    private final MutableStateFlow manualUnlockAmount;
    private final MutableStateFlow startedUnlockAnimation;

    public InWindowLauncherUnlockAnimationRepository() {
        Boolean bool = Boolean.FALSE;
        this.startedUnlockAnimation = StateFlowKt.MutableStateFlow(bool);
        this.manualUnlockAmount = StateFlowKt.MutableStateFlow(null);
        this.launcherActivityClass = StateFlowKt.MutableStateFlow(null);
        this.launcherSmartspaceState = StateFlowKt.MutableStateFlow(null);
        this.isLauncherUnderneath = StateFlowKt.MutableStateFlow(bool);
    }

    public final MutableStateFlow getLauncherActivityClass() {
        return this.launcherActivityClass;
    }

    public final MutableStateFlow getLauncherSmartspaceState() {
        return this.launcherSmartspaceState;
    }

    public final MutableStateFlow getManualUnlockAmount() {
        return this.manualUnlockAmount;
    }

    public final MutableStateFlow getStartedUnlockAnimation() {
        return this.startedUnlockAnimation;
    }

    public final MutableStateFlow isLauncherUnderneath() {
        return this.isLauncherUnderneath;
    }

    public final void setIsLauncherUnderneath(boolean z) {
        this.isLauncherUnderneath.setValue(Boolean.valueOf(z));
    }

    public final void setLauncherActivityClass(String str) {
        this.launcherActivityClass.setValue(str);
    }

    public final void setLauncherSmartspaceState(SmartspaceState smartspaceState) {
        this.launcherSmartspaceState.setValue(smartspaceState);
    }

    public final void setManualUnlockAmount(Float f) {
        this.manualUnlockAmount.setValue(f);
    }

    public final void setStartedUnlockAnimation(boolean z) {
        this.startedUnlockAnimation.setValue(Boolean.valueOf(z));
    }
}
