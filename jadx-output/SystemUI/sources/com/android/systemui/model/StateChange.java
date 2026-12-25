package com.android.systemui.model;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.android.systemui.shared.system.QuickStepContract;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StateChange {
    public static final Companion Companion = new Companion();
    public long flagsToClear;
    public long flagsToSet;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final StateChange from(Iterable<Pair<Long, Boolean>> iterable) {
            StateChange stateChange = new StateChange();
            for (Pair<Long, Boolean> pair : iterable) {
                stateChange.setFlag(((Number) pair.component1()).longValue(), ((Boolean) pair.component2()).booleanValue());
            }
            return stateChange;
        }
    }

    public final void applyTo(SysUiState sysUiState) {
        long j = this.flagsToSet | this.flagsToClear;
        while (j != 0) {
            long j2 = (-j) & j;
            sysUiState.setFlag(j2, (this.flagsToSet & j2) != 0);
            j -= j2;
        }
    }

    public final void clearFrom(SysUiState sysUiState) {
        long j = this.flagsToSet | this.flagsToClear;
        while (j != 0) {
            long j2 = (-j) & j;
            sysUiState.setFlag(j2, false);
            j -= j2;
        }
    }

    public final StateChange setFlag(long j, boolean z) {
        if (z) {
            this.flagsToSet |= j;
            this.flagsToClear = (~j) & this.flagsToClear;
            return this;
        }
        this.flagsToClear |= j;
        this.flagsToSet = (~j) & this.flagsToSet;
        return this;
    }

    public String toString() {
        return CarZone$$ExternalSyntheticOutline0.m("StateChange(flagsToSet=", QuickStepContract.getSystemUiStateString(this.flagsToSet), ", flagsToClear=", QuickStepContract.getSystemUiStateString(this.flagsToClear), ")");
    }
}
