package com.android.systemui.deviceentry.shared.model;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FaceDetectionStatus {
    public final long createdAt;
    public final boolean isStrongBiometric;
    public final int sensorId;
    public final int userId;

    public FaceDetectionStatus(int i, int i2, boolean z, long j) {
        this.sensorId = i;
        this.userId = i2;
        this.isStrongBiometric = z;
        this.createdAt = j;
    }

    public final FaceDetectionStatus copy(int i, int i2, boolean z, long j) {
        return new FaceDetectionStatus(i, i2, z, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaceDetectionStatus)) {
            return false;
        }
        FaceDetectionStatus faceDetectionStatus = (FaceDetectionStatus) obj;
        return this.sensorId == faceDetectionStatus.sensorId && this.userId == faceDetectionStatus.userId && this.isStrongBiometric == faceDetectionStatus.isStrongBiometric && this.createdAt == faceDetectionStatus.createdAt;
    }

    public final int getSensorId() {
        return this.sensorId;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return Long.hashCode(this.createdAt) + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.userId, Integer.hashCode(this.sensorId) * 31, 31), 31, this.isStrongBiometric);
    }

    public String toString() {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("FaceDetectionStatus(sensorId=", this.sensorId, this.userId, ", userId=", ", isStrongBiometric=");
        sbM.append(this.isStrongBiometric);
        sbM.append(", createdAt=");
        sbM.append(this.createdAt);
        sbM.append(")");
        return sbM.toString();
    }
}
