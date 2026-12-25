package com.android.systemui;

import android.graphics.Path;
import android.graphics.Rect;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CameraProtectionInfo {
    private final Rect bounds;
    private final Path cutoutProtectionPath;
    private final String displayUniqueId;
    private final String logicalCameraId;
    private final String physicalCameraId;

    public CameraProtectionInfo(String str, String str2, Path path, Rect rect, String str3) {
        this.logicalCameraId = str;
        this.physicalCameraId = str2;
        this.cutoutProtectionPath = path;
        this.bounds = rect;
        this.displayUniqueId = str3;
    }

    public final String component1() {
        return this.logicalCameraId;
    }

    public final String component2() {
        return this.physicalCameraId;
    }

    public final Path component3() {
        return this.cutoutProtectionPath;
    }

    public final Rect component4() {
        return this.bounds;
    }

    public final String component5() {
        return this.displayUniqueId;
    }

    public final CameraProtectionInfo copy(String str, String str2, Path path, Rect rect, String str3) {
        return new CameraProtectionInfo(str, str2, path, rect, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraProtectionInfo)) {
            return false;
        }
        CameraProtectionInfo cameraProtectionInfo = (CameraProtectionInfo) obj;
        return Intrinsics.areEqual(this.logicalCameraId, cameraProtectionInfo.logicalCameraId) && Intrinsics.areEqual(this.physicalCameraId, cameraProtectionInfo.physicalCameraId) && Intrinsics.areEqual(this.cutoutProtectionPath, cameraProtectionInfo.cutoutProtectionPath) && Intrinsics.areEqual(this.bounds, cameraProtectionInfo.bounds) && Intrinsics.areEqual(this.displayUniqueId, cameraProtectionInfo.displayUniqueId);
    }

    public final Rect getBounds() {
        return this.bounds;
    }

    public final Path getCutoutProtectionPath() {
        return this.cutoutProtectionPath;
    }

    public final String getDisplayUniqueId() {
        return this.displayUniqueId;
    }

    public final String getLogicalCameraId() {
        return this.logicalCameraId;
    }

    public final String getPhysicalCameraId() {
        return this.physicalCameraId;
    }

    public final int hashCode() {
        int iHashCode = this.logicalCameraId.hashCode() * 31;
        String str = this.physicalCameraId;
        int iM = EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.bounds, (this.cutoutProtectionPath.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31);
        String str2 = this.displayUniqueId;
        return iM + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.logicalCameraId;
        String str2 = this.physicalCameraId;
        Path path = this.cutoutProtectionPath;
        Rect rect = this.bounds;
        String str3 = this.displayUniqueId;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("CameraProtectionInfo(logicalCameraId=", str, ", physicalCameraId=", str2, ", cutoutProtectionPath=");
        sbM.append(path);
        sbM.append(", bounds=");
        sbM.append(rect);
        sbM.append(", displayUniqueId=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sbM, str3, ")");
    }
}
