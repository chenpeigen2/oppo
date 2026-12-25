package com.android.systemui.accessibility.data.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import java.time.LocalTime;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NightDisplayState {
    public final int autoMode;
    private final LocalTime endTime;
    public final boolean isActivated;
    public final boolean locationEnabled;
    public final boolean shouldForceAutoMode;
    private final LocalTime startTime;

    public NightDisplayState(int i, boolean z, LocalTime localTime, LocalTime localTime2, boolean z2, boolean z3) {
        this.autoMode = i;
        this.isActivated = z;
        this.startTime = localTime;
        this.endTime = localTime2;
        this.shouldForceAutoMode = z2;
        this.locationEnabled = z3;
    }

    public static /* synthetic */ NightDisplayState copy$default(NightDisplayState nightDisplayState, int i, boolean z, LocalTime localTime, LocalTime localTime2, boolean z2, boolean z3, int i2) {
        if ((i2 & 1) != 0) {
            i = nightDisplayState.autoMode;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            z = nightDisplayState.isActivated;
        }
        boolean z4 = z;
        if ((i2 & 4) != 0) {
            localTime = nightDisplayState.startTime;
        }
        LocalTime localTime3 = localTime;
        if ((i2 & 8) != 0) {
            localTime2 = nightDisplayState.endTime;
        }
        LocalTime localTime4 = localTime2;
        if ((i2 & 16) != 0) {
            z2 = nightDisplayState.shouldForceAutoMode;
        }
        boolean z5 = z2;
        if ((i2 & 32) != 0) {
            z3 = nightDisplayState.locationEnabled;
        }
        return nightDisplayState.copy(i3, z4, localTime3, localTime4, z5, z3);
    }

    public final LocalTime component3() {
        return this.startTime;
    }

    public final LocalTime component4() {
        return this.endTime;
    }

    public final NightDisplayState copy(int i, boolean z, LocalTime localTime, LocalTime localTime2, boolean z2, boolean z3) {
        return new NightDisplayState(i, z, localTime, localTime2, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NightDisplayState)) {
            return false;
        }
        NightDisplayState nightDisplayState = (NightDisplayState) obj;
        return this.autoMode == nightDisplayState.autoMode && this.isActivated == nightDisplayState.isActivated && Intrinsics.areEqual(this.startTime, nightDisplayState.startTime) && Intrinsics.areEqual(this.endTime, nightDisplayState.endTime) && this.shouldForceAutoMode == nightDisplayState.shouldForceAutoMode && this.locationEnabled == nightDisplayState.locationEnabled;
    }

    public final int getAutoMode() {
        return this.autoMode;
    }

    public final LocalTime getEndTime() {
        return this.endTime;
    }

    public final boolean getLocationEnabled() {
        return this.locationEnabled;
    }

    public final boolean getShouldForceAutoMode() {
        return this.shouldForceAutoMode;
    }

    public final LocalTime getStartTime() {
        return this.startTime;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.autoMode) * 31, 31, this.isActivated);
        LocalTime localTime = this.startTime;
        int iHashCode = (iM + (localTime == null ? 0 : localTime.hashCode())) * 31;
        LocalTime localTime2 = this.endTime;
        return Boolean.hashCode(this.locationEnabled) + ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (localTime2 != null ? localTime2.hashCode() : 0)) * 31, 31, this.shouldForceAutoMode);
    }

    public String toString() {
        LocalTime localTime = this.startTime;
        LocalTime localTime2 = this.endTime;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("NightDisplayState(autoMode=", this.autoMode, ", isActivated=", ", startTime=", this.isActivated);
        sbM.append(localTime);
        sbM.append(", endTime=");
        sbM.append(localTime2);
        sbM.append(", shouldForceAutoMode=");
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", locationEnabled=", ")", sbM, this.shouldForceAutoMode, this.locationEnabled);
    }
}
