package com.android.systemui.qs.tiles.impl.night.domain.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import java.time.LocalTime;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface NightDisplayTileModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AutoModeCustom implements NightDisplayTileModel {
        private final LocalTime endTime;
        public final boolean is24HourFormat;
        public final boolean isActivated;
        public final boolean isEnrolledInForcedNightDisplayAutoMode;
        private final LocalTime startTime;

        public AutoModeCustom(boolean z, boolean z2, LocalTime localTime, LocalTime localTime2, boolean z3) {
            this.isActivated = z;
            this.isEnrolledInForcedNightDisplayAutoMode = z2;
            this.startTime = localTime;
            this.endTime = localTime2;
            this.is24HourFormat = z3;
        }

        public final LocalTime component3() {
            return this.startTime;
        }

        public final LocalTime component4() {
            return this.endTime;
        }

        public final AutoModeCustom copy(boolean z, boolean z2, LocalTime localTime, LocalTime localTime2, boolean z3) {
            return new AutoModeCustom(z, z2, localTime, localTime2, z3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AutoModeCustom)) {
                return false;
            }
            AutoModeCustom autoModeCustom = (AutoModeCustom) obj;
            return this.isActivated == autoModeCustom.isActivated && this.isEnrolledInForcedNightDisplayAutoMode == autoModeCustom.isEnrolledInForcedNightDisplayAutoMode && Intrinsics.areEqual(this.startTime, autoModeCustom.startTime) && Intrinsics.areEqual(this.endTime, autoModeCustom.endTime) && this.is24HourFormat == autoModeCustom.is24HourFormat;
        }

        public final LocalTime getEndTime() {
            return this.endTime;
        }

        public final LocalTime getStartTime() {
            return this.startTime;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isActivated) * 31, 31, this.isEnrolledInForcedNightDisplayAutoMode);
            LocalTime localTime = this.startTime;
            int iHashCode = (iM + (localTime == null ? 0 : localTime.hashCode())) * 31;
            LocalTime localTime2 = this.endTime;
            return Boolean.hashCode(this.is24HourFormat) + ((iHashCode + (localTime2 != null ? localTime2.hashCode() : 0)) * 31);
        }

        @Override // com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel
        public final boolean isActivated() {
            return this.isActivated;
        }

        @Override // com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel
        public final boolean isEnrolledInForcedNightDisplayAutoMode() {
            return this.isEnrolledInForcedNightDisplayAutoMode;
        }

        public String toString() {
            LocalTime localTime = this.startTime;
            LocalTime localTime2 = this.endTime;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("AutoModeCustom(isActivated=", ", isEnrolledInForcedNightDisplayAutoMode=", ", startTime=", this.isActivated, this.isEnrolledInForcedNightDisplayAutoMode);
            sbM.append(localTime);
            sbM.append(", endTime=");
            sbM.append(localTime2);
            sbM.append(", is24HourFormat=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, this.is24HourFormat);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AutoModeOff implements NightDisplayTileModel {
        public final boolean isActivated;
        public final boolean isEnrolledInForcedNightDisplayAutoMode;

        public AutoModeOff(boolean z, boolean z2) {
            this.isActivated = z;
            this.isEnrolledInForcedNightDisplayAutoMode = z2;
        }

        public final AutoModeOff copy(boolean z, boolean z2) {
            return new AutoModeOff(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AutoModeOff)) {
                return false;
            }
            AutoModeOff autoModeOff = (AutoModeOff) obj;
            return this.isActivated == autoModeOff.isActivated && this.isEnrolledInForcedNightDisplayAutoMode == autoModeOff.isEnrolledInForcedNightDisplayAutoMode;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isEnrolledInForcedNightDisplayAutoMode) + (Boolean.hashCode(this.isActivated) * 31);
        }

        @Override // com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel
        public final boolean isActivated() {
            return this.isActivated;
        }

        @Override // com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel
        public final boolean isEnrolledInForcedNightDisplayAutoMode() {
            return this.isEnrolledInForcedNightDisplayAutoMode;
        }

        public String toString() {
            return IconProvider$$ExternalSyntheticOutline0.m("AutoModeOff(isActivated=", ", isEnrolledInForcedNightDisplayAutoMode=", ")", this.isActivated, this.isEnrolledInForcedNightDisplayAutoMode);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AutoModeTwilight implements NightDisplayTileModel {
        public final boolean isActivated;
        public final boolean isEnrolledInForcedNightDisplayAutoMode;
        public final boolean isLocationEnabled;

        public AutoModeTwilight(boolean z, boolean z2, boolean z3) {
            this.isActivated = z;
            this.isEnrolledInForcedNightDisplayAutoMode = z2;
            this.isLocationEnabled = z3;
        }

        public final AutoModeTwilight copy(boolean z, boolean z2, boolean z3) {
            return new AutoModeTwilight(z, z2, z3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AutoModeTwilight)) {
                return false;
            }
            AutoModeTwilight autoModeTwilight = (AutoModeTwilight) obj;
            return this.isActivated == autoModeTwilight.isActivated && this.isEnrolledInForcedNightDisplayAutoMode == autoModeTwilight.isEnrolledInForcedNightDisplayAutoMode && this.isLocationEnabled == autoModeTwilight.isLocationEnabled;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isLocationEnabled) + ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isActivated) * 31, 31, this.isEnrolledInForcedNightDisplayAutoMode);
        }

        @Override // com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel
        public final boolean isActivated() {
            return this.isActivated;
        }

        @Override // com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel
        public final boolean isEnrolledInForcedNightDisplayAutoMode() {
            return this.isEnrolledInForcedNightDisplayAutoMode;
        }

        public String toString() {
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", TextFieldImplKt$$ExternalSyntheticOutline0.m("AutoModeTwilight(isActivated=", ", isEnrolledInForcedNightDisplayAutoMode=", ", isLocationEnabled=", this.isActivated, this.isEnrolledInForcedNightDisplayAutoMode), this.isLocationEnabled);
        }
    }

    boolean isActivated();

    boolean isEnrolledInForcedNightDisplayAutoMode();
}
