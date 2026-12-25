package com.oplus.vfxsdk.common.perf;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ImgStat {
    public final int fileSize;
    public final int loadTime;
    private final String mediaType;
    private final String name;

    public ImgStat(String str, int i, String str2, int i2) {
        this.name = str;
        this.fileSize = i;
        this.mediaType = str2;
        this.loadTime = i2;
    }

    public final String component1() {
        return this.name;
    }

    public final String component3() {
        return this.mediaType;
    }

    public final ImgStat copy(String str, int i, String str2, int i2) {
        return new ImgStat(str, i, str2, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImgStat)) {
            return false;
        }
        ImgStat imgStat = (ImgStat) obj;
        return Intrinsics.areEqual(this.name, imgStat.name) && this.fileSize == imgStat.fileSize && Intrinsics.areEqual(this.mediaType, imgStat.mediaType) && this.loadTime == imgStat.loadTime;
    }

    public final int getFileSize() {
        return this.fileSize;
    }

    public final int getLoadTime() {
        return this.loadTime;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        return Integer.hashCode(this.loadTime) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.fileSize, this.name.hashCode() * 31, 31), 31, this.mediaType);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.mediaType;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.fileSize, "ImgStat(name=", str, ", fileSize=", ", mediaType=");
        sbM4621m.append(str2);
        sbM4621m.append(", loadTime=");
        sbM4621m.append(this.loadTime);
        sbM4621m.append(")");
        return sbM4621m.toString();
    }
}
