package com.oplus.systemui.keyguard.data.personalise;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.keyguard.config.Config;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PersonalityData extends Config {
    public static final Companion Companion = new Companion();
    public static final String NONE_LIVE_CLOCK = "none";
    public static final String ORBUCULUM_LIVE_CLOCK = "orbuculum";
    public static final String WEATHER_LIVE_CLOCK = "weather";
    public final int curScreenState;
    public final int deepSceneryState;
    private final String horizontalWallpaperColorInfo;
    public final boolean isBlurOrFiltered;
    public final boolean isDefaultConfig;
    public final boolean isHorizontalShowDepth;
    public final boolean isMaterialNeedScalable;
    public final boolean isVerticalShowDepth;
    public int landMaterialState;
    public final long lastModifyTime;
    private final String liveClockType;
    private final String lockWallpaperMatrix;
    public int materialState;
    private final String otherLockWallpaperMatrix;
    private final String styleData;
    private final String verticalWallpaperColorInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public /* synthetic */ PersonalityData(String str, int i, long j, boolean z, boolean z2, boolean z3, int i2, String str2, String str3, String str4, int i3) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i, 4, 4, (i3 & 16) != 0 ? 0L : j, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? true : z2, (i3 & 128) != 0 ? false : z3, (i3 & 256) != 0 ? 1 : i2, (i3 & 512) != 0 ? "" : str2, (i3 & 1024) != 0 ? "" : str3, "", "", false, true, (i3 & 32768) != 0 ? NONE_LIVE_CLOCK : str4);
    }

    public final String component1() {
        return this.styleData;
    }

    public final String component10() {
        return this.lockWallpaperMatrix;
    }

    public final String component11() {
        return this.otherLockWallpaperMatrix;
    }

    public final String component12() {
        return this.verticalWallpaperColorInfo;
    }

    public final String component13() {
        return this.horizontalWallpaperColorInfo;
    }

    public final String component16() {
        return this.liveClockType;
    }

    public final PersonalityData copy(String str, int i, int i2, int i3, long j, boolean z, boolean z2, boolean z3, int i4, String str2, String str3, String str4, String str5, boolean z4, boolean z5, String str6) {
        return new PersonalityData(str, i, i2, i3, j, z, z2, z3, i4, str2, str3, str4, str5, z4, z5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonalityData)) {
            return false;
        }
        PersonalityData personalityData = (PersonalityData) obj;
        return Intrinsics.areEqual(this.styleData, personalityData.styleData) && this.deepSceneryState == personalityData.deepSceneryState && this.materialState == personalityData.materialState && this.landMaterialState == personalityData.landMaterialState && this.lastModifyTime == personalityData.lastModifyTime && this.isDefaultConfig == personalityData.isDefaultConfig && this.isVerticalShowDepth == personalityData.isVerticalShowDepth && this.isHorizontalShowDepth == personalityData.isHorizontalShowDepth && this.curScreenState == personalityData.curScreenState && Intrinsics.areEqual(this.lockWallpaperMatrix, personalityData.lockWallpaperMatrix) && Intrinsics.areEqual(this.otherLockWallpaperMatrix, personalityData.otherLockWallpaperMatrix) && Intrinsics.areEqual(this.verticalWallpaperColorInfo, personalityData.verticalWallpaperColorInfo) && Intrinsics.areEqual(this.horizontalWallpaperColorInfo, personalityData.horizontalWallpaperColorInfo) && this.isBlurOrFiltered == personalityData.isBlurOrFiltered && this.isMaterialNeedScalable == personalityData.isMaterialNeedScalable && Intrinsics.areEqual(this.liveClockType, personalityData.liveClockType);
    }

    public final int getCurScreenState() {
        return this.curScreenState;
    }

    public final int getDeepSceneryState() {
        return this.deepSceneryState;
    }

    public final String getHorizontalWallpaperColorInfo() {
        return this.horizontalWallpaperColorInfo;
    }

    public final int getLandMaterialState() {
        return this.landMaterialState;
    }

    public final long getLastModifyTime() {
        return this.lastModifyTime;
    }

    public final String getLiveClockType() {
        return this.liveClockType;
    }

    public final String getLockWallpaperMatrix() {
        return this.lockWallpaperMatrix;
    }

    public final int getMaterialState() {
        return this.materialState;
    }

    public final String getOtherLockWallpaperMatrix() {
        return this.otherLockWallpaperMatrix;
    }

    public final String getStyleData() {
        return this.styleData;
    }

    public final String getVerticalWallpaperColorInfo() {
        return this.verticalWallpaperColorInfo;
    }

    public final int hashCode() {
        String str = this.styleData;
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.curScreenState, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.landMaterialState, MonoSpline$$ExternalSyntheticOutline0.m(this.materialState, MonoSpline$$ExternalSyntheticOutline0.m(this.deepSceneryState, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31), 31, this.lastModifyTime), 31, this.isDefaultConfig), 31, this.isVerticalShowDepth), 31, this.isHorizontalShowDepth), 31);
        String str2 = this.lockWallpaperMatrix;
        int iHashCode = (iM + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.otherLockWallpaperMatrix;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.verticalWallpaperColorInfo;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.horizontalWallpaperColorInfo;
        return this.liveClockType.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode3 + (str5 != null ? str5.hashCode() : 0)) * 31, 31, this.isBlurOrFiltered), 31, this.isMaterialNeedScalable);
    }

    public final void setLandMaterialState(int i) {
        this.landMaterialState = i;
    }

    public final void setMaterialState(int i) {
        this.materialState = i;
    }

    public String toString() {
        String str = this.styleData;
        int i = this.materialState;
        int i2 = this.landMaterialState;
        String str2 = this.lockWallpaperMatrix;
        String str3 = this.otherLockWallpaperMatrix;
        String str4 = this.verticalWallpaperColorInfo;
        String str5 = this.horizontalWallpaperColorInfo;
        String str6 = this.liveClockType;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.deepSceneryState, "PersonalityData(styleData=", str, ", deepSceneryState=", ", materialState=");
        RectList$$ExternalSyntheticOutline0.m(i, i2, ", landMaterialState=", ", lastModifyTime=", sbM4621m);
        sbM4621m.append(this.lastModifyTime);
        sbM4621m.append(", isDefaultConfig=");
        sbM4621m.append(this.isDefaultConfig);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", isVerticalShowDepth=", ", isHorizontalShowDepth=", sbM4621m, this.isVerticalShowDepth, this.isHorizontalShowDepth);
        sbM4621m.append(", curScreenState=");
        sbM4621m.append(this.curScreenState);
        sbM4621m.append(", lockWallpaperMatrix=");
        sbM4621m.append(str2);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM4621m, ", otherLockWallpaperMatrix=", str3, ", verticalWallpaperColorInfo=", str4);
        sbM4621m.append(", horizontalWallpaperColorInfo=");
        sbM4621m.append(str5);
        sbM4621m.append(", isBlurOrFiltered=");
        sbM4621m.append(this.isBlurOrFiltered);
        sbM4621m.append(", isMaterialNeedScalable=");
        sbM4621m.append(this.isMaterialNeedScalable);
        sbM4621m.append(", liveClockType=");
        sbM4621m.append(str6);
        sbM4621m.append(")");
        return sbM4621m.toString();
    }

    public PersonalityData(String str, int i, int i2, int i3, long j, boolean z, boolean z2, boolean z3, int i4, String str2, String str3, String str4, String str5, boolean z4, boolean z5, String str6) {
        this.styleData = str;
        this.deepSceneryState = i;
        this.materialState = i2;
        this.landMaterialState = i3;
        this.lastModifyTime = j;
        this.isDefaultConfig = z;
        this.isVerticalShowDepth = z2;
        this.isHorizontalShowDepth = z3;
        this.curScreenState = i4;
        this.lockWallpaperMatrix = str2;
        this.otherLockWallpaperMatrix = str3;
        this.verticalWallpaperColorInfo = str4;
        this.horizontalWallpaperColorInfo = str5;
        this.isBlurOrFiltered = z4;
        this.isMaterialNeedScalable = z5;
        this.liveClockType = str6;
    }
}
