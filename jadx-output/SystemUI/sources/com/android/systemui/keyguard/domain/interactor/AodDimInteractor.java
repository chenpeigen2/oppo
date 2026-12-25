package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.repository.AodDimRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AodDimInteractor {
    private final AodDimRepository repository;

    public AodDimInteractor(AodDimRepository aodDimRepository) {
        this.repository = aodDimRepository;
    }

    public final float getDimAmount() {
        return this.repository.getDimAmount();
    }

    public final float getWallpaperDimAmount() {
        return this.repository.getWallpaperDimAmount();
    }

    public final void setDimAmount(float f) {
        this.repository.setDimAmount(f);
    }

    public final void setWallpaperDimAmount(float f) {
        this.repository.setWallpaperDimAmount(f);
    }
}
