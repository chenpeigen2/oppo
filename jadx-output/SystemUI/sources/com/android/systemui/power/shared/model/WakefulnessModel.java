package com.android.systemui.power.shared.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WakefulnessModel implements Diffable {
    public final boolean asleepOrWakingFromPreviouslyEnteredDevice;
    private final WakefulnessState internalWakefulnessState;
    private final WakeSleepReason lastSleepReason;
    private final WakeSleepReason lastWakeReason;
    public final boolean powerButtonLaunchGestureTriggered;

    public WakefulnessModel(WakefulnessState wakefulnessState, WakeSleepReason wakeSleepReason, WakeSleepReason wakeSleepReason2, boolean z, boolean z2) {
        this.internalWakefulnessState = wakefulnessState;
        this.lastWakeReason = wakeSleepReason;
        this.lastSleepReason = wakeSleepReason2;
        this.powerButtonLaunchGestureTriggered = z;
        this.asleepOrWakingFromPreviouslyEnteredDevice = z2;
    }

    public final WakefulnessState getInternalWakefulnessState() {
        return this.internalWakefulnessState;
    }

    public final WakeSleepReason getLastSleepReason() {
        return this.lastSleepReason;
    }

    public final WakeSleepReason getLastWakeReason() {
        return this.lastWakeReason;
    }

    public final boolean getPowerButtonLaunchGestureTriggered() {
        return this.powerButtonLaunchGestureTriggered;
    }

    public final boolean isAsleep() {
        return !isAwake();
    }

    public final boolean isAsleepFrom(WakeSleepReason wakeSleepReason) {
        return isAsleep() && this.lastSleepReason == wakeSleepReason;
    }

    public final boolean isAwake() {
        WakefulnessState wakefulnessState = this.internalWakefulnessState;
        return wakefulnessState == WakefulnessState.AWAKE || wakefulnessState == WakefulnessState.STARTING_TO_WAKE;
    }

    public final boolean isAwakeFrom(WakeSleepReason wakeSleepReason) {
        return isAwake() && this.lastWakeReason == wakeSleepReason;
    }

    public final boolean isAwakeFromMotionOrLift() {
        if (!isAwake()) {
            return false;
        }
        WakeSleepReason wakeSleepReason = this.lastWakeReason;
        return wakeSleepReason == WakeSleepReason.MOTION || wakeSleepReason == WakeSleepReason.LIFT;
    }

    public final boolean isAwakeFromTapOrGesture() {
        if (!isAwake()) {
            return false;
        }
        WakeSleepReason wakeSleepReason = this.lastWakeReason;
        return wakeSleepReason == WakeSleepReason.TAP || wakeSleepReason == WakeSleepReason.GESTURE;
    }

    public final boolean isAwakeOrAsleepFrom(WakeSleepReason wakeSleepReason) {
        return isAsleepFrom(wakeSleepReason) || isAwakeFrom(wakeSleepReason);
    }

    public final boolean isFinishedWakingUP() {
        return this.internalWakefulnessState == WakefulnessState.AWAKE;
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logDiffs(WakefulnessModel wakefulnessModel, TableRowLogger tableRowLogger) {
        tableRowLogger.logChange("wakefulness", toString());
    }

    @Override // com.android.systemui.log.table.Diffable
    public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
        super.logFull(tableRowLogger);
    }

    public String toString() {
        WakefulnessState wakefulnessState = this.internalWakefulnessState;
        WakeSleepReason wakeSleepReason = this.lastWakeReason;
        WakeSleepReason wakeSleepReason2 = this.lastSleepReason;
        StringBuilder sb = new StringBuilder("WakefulnessModel(internalWakefulnessState=");
        sb.append(wakefulnessState);
        sb.append(", lastWakeReason=");
        sb.append(wakeSleepReason);
        sb.append(", lastSleepReason=");
        sb.append(wakeSleepReason2);
        sb.append(", powerGesture=");
        sb.append(this.powerButtonLaunchGestureTriggered);
        sb.append(", asleepOrWakingFromPreviouslyEnteredDevice=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.asleepOrWakingFromPreviouslyEnteredDevice);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WakefulnessModel() {
        WakefulnessState wakefulnessState = WakefulnessState.AWAKE;
        WakeSleepReason wakeSleepReason = WakeSleepReason.OTHER;
        this(wakefulnessState, wakeSleepReason, wakeSleepReason, false, false);
    }
}
