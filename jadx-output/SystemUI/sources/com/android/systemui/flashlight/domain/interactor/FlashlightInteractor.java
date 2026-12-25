package com.android.systemui.flashlight.domain.interactor;

import com.android.systemui.flashlight.data.repository.FlashlightRepository;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashlightInteractor {
    private final FlashlightRepository repository;
    private final StateFlow state;

    public FlashlightInteractor(FlashlightRepository flashlightRepository) {
        this.repository = flashlightRepository;
        this.state = flashlightRepository.getState();
    }

    public final boolean getDeviceSupportsFlashlight() {
        return this.repository.getDeviceSupportsFlashlight();
    }

    public final StateFlow getState() {
        return this.state;
    }

    public final void setEnabled(boolean z) {
        this.repository.setEnabled(z);
    }

    public final void setLevel(int i) {
        this.repository.setLevel(i);
    }

    public final void setTemporaryLevel(int i) {
        this.repository.setTemporaryLevel(i);
    }
}
