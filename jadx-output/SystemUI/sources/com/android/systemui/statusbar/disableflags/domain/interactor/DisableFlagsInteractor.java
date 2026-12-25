package com.android.systemui.statusbar.disableflags.domain.interactor;

import com.android.systemui.statusbar.disableflags.data.repository.DisableFlagsRepository;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisableFlagsInteractor {
    private final StateFlow disableFlags;

    public DisableFlagsInteractor(DisableFlagsRepository disableFlagsRepository) {
        this.disableFlags = disableFlagsRepository.getDisableFlags();
    }

    public final StateFlow getDisableFlags() {
        return this.disableFlags;
    }
}
