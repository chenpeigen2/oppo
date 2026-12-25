package com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import java.time.LocalTime;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class UiModeNightTileModel {
    private final LocalTime customNightModeEnd;
    private final LocalTime customNightModeStart;
    public final boolean is24HourFormat;
    public final boolean isLocationEnabled;
    public final boolean isNightMode;
    public final boolean isPowerSave;
    public final int nightModeCustomType;
    public final int uiMode;

    public UiModeNightTileModel(int i, boolean z, boolean z2, boolean z3, int i2, boolean z4, LocalTime localTime, LocalTime localTime2) {
        this.uiMode = i;
        this.isNightMode = z;
        this.isPowerSave = z2;
        this.isLocationEnabled = z3;
        this.nightModeCustomType = i2;
        this.is24HourFormat = z4;
        this.customNightModeEnd = localTime;
        this.customNightModeStart = localTime2;
    }

    public final LocalTime component7() {
        return this.customNightModeEnd;
    }

    public final LocalTime component8() {
        return this.customNightModeStart;
    }

    public final UiModeNightTileModel copy(int i, boolean z, boolean z2, boolean z3, int i2, boolean z4, LocalTime localTime, LocalTime localTime2) {
        return new UiModeNightTileModel(i, z, z2, z3, i2, z4, localTime, localTime2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UiModeNightTileModel)) {
            return false;
        }
        UiModeNightTileModel uiModeNightTileModel = (UiModeNightTileModel) obj;
        return this.uiMode == uiModeNightTileModel.uiMode && this.isNightMode == uiModeNightTileModel.isNightMode && this.isPowerSave == uiModeNightTileModel.isPowerSave && this.isLocationEnabled == uiModeNightTileModel.isLocationEnabled && this.nightModeCustomType == uiModeNightTileModel.nightModeCustomType && this.is24HourFormat == uiModeNightTileModel.is24HourFormat && Intrinsics.areEqual(this.customNightModeEnd, uiModeNightTileModel.customNightModeEnd) && Intrinsics.areEqual(this.customNightModeStart, uiModeNightTileModel.customNightModeStart);
    }

    public final LocalTime getCustomNightModeEnd() {
        return this.customNightModeEnd;
    }

    public final LocalTime getCustomNightModeStart() {
        return this.customNightModeStart;
    }

    public final int getNightModeCustomType() {
        return this.nightModeCustomType;
    }

    public final int getUiMode() {
        return this.uiMode;
    }

    public final int hashCode() {
        return this.customNightModeStart.hashCode() + ((this.customNightModeEnd.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.nightModeCustomType, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.uiMode) * 31, 31, this.isNightMode), 31, this.isPowerSave), 31, this.isLocationEnabled), 31), 31, this.is24HourFormat)) * 31);
    }

    public String toString() {
        LocalTime localTime = this.customNightModeEnd;
        LocalTime localTime2 = this.customNightModeStart;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("UiModeNightTileModel(uiMode=", this.uiMode, ", isNightMode=", ", isPowerSave=", this.isNightMode);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isLocationEnabled=", ", nightModeCustomType=", sbM, this.isPowerSave, this.isLocationEnabled);
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(this.nightModeCustomType, ", is24HourFormat=", ", customNightModeEnd=", sbM, this.is24HourFormat);
        sbM.append(localTime);
        sbM.append(", customNightModeStart=");
        sbM.append(localTime2);
        sbM.append(")");
        return sbM.toString();
    }
}
