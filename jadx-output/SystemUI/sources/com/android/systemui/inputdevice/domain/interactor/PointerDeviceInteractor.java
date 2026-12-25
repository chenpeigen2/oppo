package com.android.systemui.inputdevice.domain.interactor;

import com.android.systemui.inputdevice.data.repository.PointerDeviceRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PointerDeviceInteractor {
    private final PointerDeviceRepository pointerDeviceRepository;

    public PointerDeviceInteractor(PointerDeviceRepository pointerDeviceRepository) {
        this.pointerDeviceRepository = pointerDeviceRepository;
    }

    public final Flow isAnyPointerDeviceConnected() {
        return this.pointerDeviceRepository.isAnyPointerDeviceConnected();
    }
}
