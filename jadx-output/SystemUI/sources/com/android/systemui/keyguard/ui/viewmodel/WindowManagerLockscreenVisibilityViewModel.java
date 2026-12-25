package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowManagerLockscreenVisibilityViewModel {
    private final Flow aodVisibility;
    private final StateFlow lockscreenVisibility;
    private final Flow surfaceBehindAnimating;
    private final Flow surfaceBehindVisibility;

    public WindowManagerLockscreenVisibilityViewModel(WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor) {
        this.surfaceBehindVisibility = windowManagerLockscreenVisibilityInteractor.getSurfaceBehindVisibility();
        this.surfaceBehindAnimating = windowManagerLockscreenVisibilityInteractor.getUsingKeyguardGoingAwayAnimation();
        this.lockscreenVisibility = windowManagerLockscreenVisibilityInteractor.getLockscreenVisibility();
        this.aodVisibility = windowManagerLockscreenVisibilityInteractor.getAodVisibility();
    }

    public final Flow getAodVisibility() {
        return this.aodVisibility;
    }

    public final StateFlow getLockscreenVisibility() {
        return this.lockscreenVisibility;
    }

    public final Flow getSurfaceBehindAnimating() {
        return this.surfaceBehindAnimating;
    }

    public final Flow getSurfaceBehindVisibility() {
        return this.surfaceBehindVisibility;
    }
}
