package com.oplus.systemui.palmunlock.data;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SysStateModel {
    public final boolean screenTurnedOn;
    public final boolean sysUnlocked;

    public SysStateModel(boolean z, boolean z2) {
        this.screenTurnedOn = z;
        this.sysUnlocked = z2;
    }

    public final SysStateModel copy(boolean z, boolean z2) {
        return new SysStateModel(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SysStateModel)) {
            return false;
        }
        SysStateModel sysStateModel = (SysStateModel) obj;
        return this.screenTurnedOn == sysStateModel.screenTurnedOn && this.sysUnlocked == sysStateModel.sysUnlocked;
    }

    public final boolean getScreenTurnedOn() {
        return this.screenTurnedOn;
    }

    public final boolean getSysUnlocked() {
        return this.sysUnlocked;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.sysUnlocked) + (Boolean.hashCode(this.screenTurnedOn) * 31);
    }

    public String toString() {
        return IconProvider$$ExternalSyntheticOutline0.m("SysStateModel(screenTurnedOn=", ", sysUnlocked=", ")", this.screenTurnedOn, this.sysUnlocked);
    }
}
