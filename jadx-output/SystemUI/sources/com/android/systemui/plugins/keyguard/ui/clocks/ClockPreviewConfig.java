package com.android.systemui.plugins.keyguard.ui.clocks;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ClockPreviewConfig {
    public static final int $stable = 0;
    private final int clockTopMargin;
    private final boolean isFullWidthShade;
    private final boolean isSceneContainerFlagEnabled;
    private final Integer lockViewId;
    private final int splitShadeTopMargin;
    private final int statusBarHeight;
    private final int statusViewMarginHorizontal;
    private final Float udfpsTop;

    public ClockPreviewConfig(boolean z, boolean z2, int i, int i2, int i3, int i4, Integer num, Float f) {
        this.isFullWidthShade = z;
        this.isSceneContainerFlagEnabled = z2;
        this.statusBarHeight = i;
        this.splitShadeTopMargin = i2;
        this.clockTopMargin = i3;
        this.statusViewMarginHorizontal = i4;
        this.lockViewId = num;
        this.udfpsTop = f;
    }

    public static /* synthetic */ ClockPreviewConfig copy$default(ClockPreviewConfig clockPreviewConfig, boolean z, boolean z2, int i, int i2, int i3, int i4, Integer num, Float f, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z = clockPreviewConfig.isFullWidthShade;
        }
        if ((i5 & 2) != 0) {
            z2 = clockPreviewConfig.isSceneContainerFlagEnabled;
        }
        if ((i5 & 4) != 0) {
            i = clockPreviewConfig.statusBarHeight;
        }
        if ((i5 & 8) != 0) {
            i2 = clockPreviewConfig.splitShadeTopMargin;
        }
        if ((i5 & 16) != 0) {
            i3 = clockPreviewConfig.clockTopMargin;
        }
        if ((i5 & 32) != 0) {
            i4 = clockPreviewConfig.statusViewMarginHorizontal;
        }
        if ((i5 & 64) != 0) {
            num = clockPreviewConfig.lockViewId;
        }
        if ((i5 & 128) != 0) {
            f = clockPreviewConfig.udfpsTop;
        }
        Integer num2 = num;
        Float f2 = f;
        int i6 = i3;
        int i7 = i4;
        return clockPreviewConfig.copy(z, z2, i, i2, i6, i7, num2, f2);
    }

    public static /* synthetic */ int getSmallClockTopPadding$default(ClockPreviewConfig clockPreviewConfig, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = clockPreviewConfig.statusBarHeight;
        }
        return clockPreviewConfig.getSmallClockTopPadding(i);
    }

    public final boolean component1() {
        return this.isFullWidthShade;
    }

    public final boolean component2() {
        return this.isSceneContainerFlagEnabled;
    }

    public final int component3() {
        return this.statusBarHeight;
    }

    public final int component4() {
        return this.splitShadeTopMargin;
    }

    public final int component5() {
        return this.clockTopMargin;
    }

    public final int component6() {
        return this.statusViewMarginHorizontal;
    }

    public final Integer component7() {
        return this.lockViewId;
    }

    public final Float component8() {
        return this.udfpsTop;
    }

    public final ClockPreviewConfig copy(boolean z, boolean z2, int i, int i2, int i3, int i4, Integer num, Float f) {
        return new ClockPreviewConfig(z, z2, i, i2, i3, i4, num, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClockPreviewConfig)) {
            return false;
        }
        ClockPreviewConfig clockPreviewConfig = (ClockPreviewConfig) obj;
        return this.isFullWidthShade == clockPreviewConfig.isFullWidthShade && this.isSceneContainerFlagEnabled == clockPreviewConfig.isSceneContainerFlagEnabled && this.statusBarHeight == clockPreviewConfig.statusBarHeight && this.splitShadeTopMargin == clockPreviewConfig.splitShadeTopMargin && this.clockTopMargin == clockPreviewConfig.clockTopMargin && this.statusViewMarginHorizontal == clockPreviewConfig.statusViewMarginHorizontal && Intrinsics.areEqual(this.lockViewId, clockPreviewConfig.lockViewId) && Intrinsics.areEqual((Object) this.udfpsTop, (Object) clockPreviewConfig.udfpsTop);
    }

    public final int getClockTopMargin() {
        return this.clockTopMargin;
    }

    public final Integer getLockViewId() {
        return this.lockViewId;
    }

    public final int getSmallClockTopPadding(int i) {
        if (this.isFullWidthShade) {
            int i2 = this.clockTopMargin;
            if (this.isSceneContainerFlagEnabled) {
                i = 0;
            }
            return i2 + i;
        }
        int i3 = this.splitShadeTopMargin;
        if (!this.isSceneContainerFlagEnabled) {
            i = 0;
        }
        return i3 - i;
    }

    public final int getSplitShadeTopMargin() {
        return this.splitShadeTopMargin;
    }

    public final int getStatusBarHeight() {
        return this.statusBarHeight;
    }

    public final int getStatusViewMarginHorizontal() {
        return this.statusViewMarginHorizontal;
    }

    public final Float getUdfpsTop() {
        return this.udfpsTop;
    }

    public int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.statusViewMarginHorizontal, MonoSpline$$ExternalSyntheticOutline0.m(this.clockTopMargin, MonoSpline$$ExternalSyntheticOutline0.m(this.splitShadeTopMargin, MonoSpline$$ExternalSyntheticOutline0.m(this.statusBarHeight, ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isFullWidthShade) * 31, 31, this.isSceneContainerFlagEnabled), 31), 31), 31), 31);
        Integer num = this.lockViewId;
        int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.udfpsTop;
        return iHashCode + (f != null ? f.hashCode() : 0);
    }

    public final boolean isFullWidthShade() {
        return this.isFullWidthShade;
    }

    public final boolean isSceneContainerFlagEnabled() {
        return this.isSceneContainerFlagEnabled;
    }

    public String toString() {
        boolean z = this.isFullWidthShade;
        boolean z2 = this.isSceneContainerFlagEnabled;
        int i = this.statusBarHeight;
        int i2 = this.splitShadeTopMargin;
        int i3 = this.clockTopMargin;
        int i4 = this.statusViewMarginHorizontal;
        Integer num = this.lockViewId;
        Float f = this.udfpsTop;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("ClockPreviewConfig(isFullWidthShade=", ", isSceneContainerFlagEnabled=", ", statusBarHeight=", z, z2);
        RectList$$ExternalSyntheticOutline0.m(i, i2, ", splitShadeTopMargin=", ", clockTopMargin=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i3, i4, ", statusViewMarginHorizontal=", ", lockViewId=", sbM);
        sbM.append(num);
        sbM.append(", udfpsTop=");
        sbM.append(f);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ ClockPreviewConfig(boolean z, boolean z2, int i, int i2, int i3, int i4, Integer num, Float f, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, i, i2, i3, i4, (i5 & 64) != 0 ? null : num, (i5 & 128) != 0 ? null : f);
    }
}
