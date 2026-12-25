package com.android.systemui.biometrics.data.repository;

import android.graphics.Point;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CameraInfo {
    private final String cameraId;
    private final Point cameraLocation;
    private final String cameraPhysicalId;

    public CameraInfo(String str, String str2, Point point) {
        this.cameraId = str;
        this.cameraPhysicalId = str2;
        this.cameraLocation = point;
    }

    public final String component1() {
        return this.cameraId;
    }

    public final String component2() {
        return this.cameraPhysicalId;
    }

    public final Point component3() {
        return this.cameraLocation;
    }

    public final CameraInfo copy(String str, String str2, Point point) {
        return new CameraInfo(str, str2, point);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraInfo)) {
            return false;
        }
        CameraInfo cameraInfo = (CameraInfo) obj;
        return Intrinsics.areEqual(this.cameraId, cameraInfo.cameraId) && Intrinsics.areEqual(this.cameraPhysicalId, cameraInfo.cameraPhysicalId) && Intrinsics.areEqual(this.cameraLocation, cameraInfo.cameraLocation);
    }

    public final String getCameraId() {
        return this.cameraId;
    }

    public final Point getCameraLocation() {
        return this.cameraLocation;
    }

    public final String getCameraPhysicalId() {
        return this.cameraPhysicalId;
    }

    public final int hashCode() {
        int iHashCode = this.cameraId.hashCode() * 31;
        String str = this.cameraPhysicalId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Point point = this.cameraLocation;
        return iHashCode2 + (point != null ? point.hashCode() : 0);
    }

    public String toString() {
        String str = this.cameraId;
        String str2 = this.cameraPhysicalId;
        Point point = this.cameraLocation;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("CameraInfo(cameraId=", str, ", cameraPhysicalId=", str2, ", cameraLocation=");
        sbM.append(point);
        sbM.append(")");
        return sbM.toString();
    }
}
