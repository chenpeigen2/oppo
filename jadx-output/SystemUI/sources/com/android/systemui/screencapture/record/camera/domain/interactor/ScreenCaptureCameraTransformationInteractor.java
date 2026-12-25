package com.android.systemui.screencapture.record.camera.domain.interactor;

import com.android.systemui.screencapture.record.camera.data.repository.ScreenCaptureCameraTransformationRepository;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureCameraTransformationInteractor {
    private final ScreenCaptureCameraTransformationRepository repository;

    public ScreenCaptureCameraTransformationInteractor(ScreenCaptureCameraTransformationRepository screenCaptureCameraTransformationRepository) {
        this.repository = screenCaptureCameraTransformationRepository;
    }

    public final float getOffsetX() {
        return this.repository.getOffsetX();
    }

    public final float getOffsetY() {
        return this.repository.getOffsetY();
    }

    public final float getRotation() {
        return this.repository.getRotation();
    }

    public final float getScale() {
        return this.repository.getScale();
    }

    public final boolean isTransforming() {
        return this.repository.isTransforming();
    }

    public final void setOffsetX(float f) {
        this.repository.setOffsetX(f);
    }

    public final void setOffsetY(float f) {
        this.repository.setOffsetY(f);
    }

    public final void setRotation(float f) {
        this.repository.setRotation(f);
    }

    public final void setScale(float f) {
        this.repository.setScale(RangesKt___RangesKt.coerceIn(f, 0.3f, 3.0f));
    }

    public final void setTransforming(boolean z) {
        this.repository.setTransforming(z);
    }
}
