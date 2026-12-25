package com.android.systemui.flashlight.data.repository;

import com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully implements FlashlightRepositoryImpl.FlashlightInfo {
    private final String cameraId;
    private final Integer defaultLevel;
    public final boolean hasAdjustableLevels;
    private final Integer maxLevel;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully(java.lang.String r1, java.lang.Integer r2, java.lang.Integer r3) {
        /*
            r0 = this;
            r0.<init>()
            r0.cameraId = r1
            r0.defaultLevel = r2
            r0.maxLevel = r3
            if (r2 == 0) goto L15
            if (r3 == 0) goto L15
            int r1 = r3.intValue()
            r2 = 1
            if (r1 <= r2) goto L15
            goto L16
        L15:
            r2 = 0
        L16:
            r0.hasAdjustableLevels = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.<init>(java.lang.String, java.lang.Integer, java.lang.Integer):void");
    }

    public final String component1() {
        return this.cameraId;
    }

    public final Integer component2() {
        return this.defaultLevel;
    }

    public final Integer component3() {
        return this.maxLevel;
    }

    public final FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully copy(String str, Integer num, Integer num2) {
        return new FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully(str, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully)) {
            return false;
        }
        FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully = (FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) obj;
        return Intrinsics.areEqual(this.cameraId, flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.cameraId) && Intrinsics.areEqual(this.defaultLevel, flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.defaultLevel) && Intrinsics.areEqual(this.maxLevel, flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.maxLevel);
    }

    public final String getCameraId() {
        return this.cameraId;
    }

    public final Integer getDefaultLevel() {
        return this.defaultLevel;
    }

    public final boolean getHasAdjustableLevels() {
        return this.hasAdjustableLevels;
    }

    public final Integer getMaxLevel() {
        return this.maxLevel;
    }

    public final int hashCode() {
        int iHashCode = this.cameraId.hashCode() * 31;
        Integer num = this.defaultLevel;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxLevel;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "LoadedSuccessfully(cameraId=" + this.cameraId + ", defaultLevel=" + this.defaultLevel + ", maxLevel=" + this.maxLevel + ")";
    }
}
