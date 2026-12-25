package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.AodDimInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenFrontScrimViewModel {
    private final AodDimInteractor aodDimInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        LockscreenFrontScrimViewModel create();
    }

    public LockscreenFrontScrimViewModel(AodDimInteractor aodDimInteractor) {
        this.aodDimInteractor = aodDimInteractor;
    }

    public final float getAlpha() {
        return this.aodDimInteractor.getDimAmount();
    }
}
