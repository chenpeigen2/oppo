package com.android.systemui.screencapture.record.camera.domain.interactor;

import android.util.Size;
import android.view.Surface;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CameraSurfaceParameters {
    private final Size size;
    private final Surface surface;

    public CameraSurfaceParameters(Surface surface, Size size) {
        this.surface = surface;
        this.size = size;
    }

    public final Surface component1() {
        return this.surface;
    }

    public final Size component2() {
        return this.size;
    }

    public final CameraSurfaceParameters copy(Surface surface, Size size) {
        return new CameraSurfaceParameters(surface, size);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraSurfaceParameters)) {
            return false;
        }
        CameraSurfaceParameters cameraSurfaceParameters = (CameraSurfaceParameters) obj;
        return Intrinsics.areEqual(this.surface, cameraSurfaceParameters.surface) && Intrinsics.areEqual(this.size, cameraSurfaceParameters.size);
    }

    public final Size getSize() {
        return this.size;
    }

    public final Surface getSurface() {
        return this.surface;
    }

    public final int hashCode() {
        Surface surface = this.surface;
        int iHashCode = (surface == null ? 0 : surface.hashCode()) * 31;
        Size size = this.size;
        return iHashCode + (size != null ? size.hashCode() : 0);
    }

    public String toString() {
        return "CameraSurfaceParameters(surface=" + this.surface + ", size=" + this.size + ")";
    }
}
