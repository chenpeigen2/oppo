package com.android.systemui.keyguard.shared.model;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CameraLaunchSourceModel {
    public final long detectedTime;
    public final boolean isSecureCamera;
    private final CameraLaunchType type;

    public /* synthetic */ CameraLaunchSourceModel(CameraLaunchType cameraLaunchType, boolean z, int i) {
        this((i & 1) != 0 ? CameraLaunchType.IGNORE : cameraLaunchType, (i & 2) != 0 ? false : z, System.currentTimeMillis());
    }

    public final CameraLaunchType component1() {
        return this.type;
    }

    public final CameraLaunchSourceModel copy(CameraLaunchType cameraLaunchType, boolean z, long j) {
        return new CameraLaunchSourceModel(cameraLaunchType, z, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraLaunchSourceModel)) {
            return false;
        }
        CameraLaunchSourceModel cameraLaunchSourceModel = (CameraLaunchSourceModel) obj;
        return this.type == cameraLaunchSourceModel.type && this.isSecureCamera == cameraLaunchSourceModel.isSecureCamera && this.detectedTime == cameraLaunchSourceModel.detectedTime;
    }

    public final long getDetectedTime() {
        return this.detectedTime;
    }

    public final CameraLaunchType getType() {
        return this.type;
    }

    public final int hashCode() {
        return Long.hashCode(this.detectedTime) + ChangeSize$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.isSecureCamera);
    }

    public String toString() {
        CameraLaunchType cameraLaunchType = this.type;
        StringBuilder sb = new StringBuilder("CameraLaunchSourceModel(type=");
        sb.append(cameraLaunchType);
        sb.append(", isSecureCamera=");
        sb.append(this.isSecureCamera);
        sb.append(", detectedTime=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.detectedTime, ")", sb);
    }

    public CameraLaunchSourceModel(CameraLaunchType cameraLaunchType, boolean z, long j) {
        this.type = cameraLaunchType;
        this.isSecureCamera = z;
        this.detectedTime = j;
    }
}
