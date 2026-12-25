package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InWindowLauncherAnimationViewModel {
    private final StateFlow shouldPrepareForInWindowAnimation;
    private final StateFlow shouldStartInWindowAnimation;

    public InWindowLauncherAnimationViewModel(InWindowLauncherUnlockAnimationInteractor inWindowLauncherUnlockAnimationInteractor) {
        this.shouldPrepareForInWindowAnimation = inWindowLauncherUnlockAnimationInteractor.getTransitioningToGoneWithInWindowAnimation();
        this.shouldStartInWindowAnimation = inWindowLauncherUnlockAnimationInteractor.getShouldStartInWindowAnimation();
    }

    public final StateFlow getShouldPrepareForInWindowAnimation() {
        return this.shouldPrepareForInWindowAnimation;
    }

    public final StateFlow getShouldStartInWindowAnimation() {
        return this.shouldStartInWindowAnimation;
    }
}
