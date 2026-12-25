package com.android.systemui.screencapture.record.camera.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CameraDisplayParameters {
    public final int rotation;
    private final String uniqueId;

    public CameraDisplayParameters(String str, int i) {
        this.uniqueId = str;
        this.rotation = i;
    }

    public final String component1() {
        return this.uniqueId;
    }

    public final CameraDisplayParameters copy(String str, int i) {
        return new CameraDisplayParameters(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraDisplayParameters)) {
            return false;
        }
        CameraDisplayParameters cameraDisplayParameters = (CameraDisplayParameters) obj;
        return Intrinsics.areEqual(this.uniqueId, cameraDisplayParameters.uniqueId) && this.rotation == cameraDisplayParameters.rotation;
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final int hashCode() {
        String str = this.uniqueId;
        return Integer.hashCode(this.rotation) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return ConstraintSet$$ExternalSyntheticOutline0.m(this.rotation, "CameraDisplayParameters(uniqueId=", this.uniqueId, ", rotation=", ")");
    }
}
