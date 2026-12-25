package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CallbackEvent;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TelephonyCallbackState {
    private final Set<Integer> addedCallbackModes;
    private final CallbackEvent.OnCarrierNetworkChange onCarrierNetworkChange;
    private final CallbackEvent.OnCarrierRoamingNtnModeChanged onCarrierRoamingNtnModeChanged;
    private final CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged onCarrierRoamingNtnSignalStrengthChanged;
    private final CallbackEvent.OnDataActivity onDataActivity;
    private final CallbackEvent.OnDataConnectionStateChanged onDataConnectionStateChanged;
    private final CallbackEvent.OnDataEnabledChanged onDataEnabledChanged;
    private final CallbackEvent.OnDisplayInfoChanged onDisplayInfoChanged;
    private final CallbackEvent.OnServiceStateChanged onServiceStateChanged;
    private final CallbackEvent.OnSignalStrengthChanged onSignalStrengthChanged;
    private final Set<Integer> removedCallbackModes;

    public TelephonyCallbackState(CallbackEvent.OnDataActivity onDataActivity, CallbackEvent.OnCarrierNetworkChange onCarrierNetworkChange, CallbackEvent.OnCarrierRoamingNtnModeChanged onCarrierRoamingNtnModeChanged, CallbackEvent.OnDataConnectionStateChanged onDataConnectionStateChanged, CallbackEvent.OnDataEnabledChanged onDataEnabledChanged, CallbackEvent.OnDisplayInfoChanged onDisplayInfoChanged, CallbackEvent.OnServiceStateChanged onServiceStateChanged, CallbackEvent.OnSignalStrengthChanged onSignalStrengthChanged, CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged onCarrierRoamingNtnSignalStrengthChanged, Set<Integer> set, Set<Integer> set2) {
        this.onDataActivity = onDataActivity;
        this.onCarrierNetworkChange = onCarrierNetworkChange;
        this.onCarrierRoamingNtnModeChanged = onCarrierRoamingNtnModeChanged;
        this.onDataConnectionStateChanged = onDataConnectionStateChanged;
        this.onDataEnabledChanged = onDataEnabledChanged;
        this.onDisplayInfoChanged = onDisplayInfoChanged;
        this.onServiceStateChanged = onServiceStateChanged;
        this.onSignalStrengthChanged = onSignalStrengthChanged;
        this.onCarrierRoamingNtnSignalStrengthChanged = onCarrierRoamingNtnSignalStrengthChanged;
        this.addedCallbackModes = set;
        this.removedCallbackModes = set2;
    }

    public static /* synthetic */ TelephonyCallbackState copy$default(TelephonyCallbackState telephonyCallbackState, CallbackEvent.OnDataActivity onDataActivity, CallbackEvent.OnCarrierNetworkChange onCarrierNetworkChange, CallbackEvent.OnCarrierRoamingNtnModeChanged onCarrierRoamingNtnModeChanged, CallbackEvent.OnDataConnectionStateChanged onDataConnectionStateChanged, CallbackEvent.OnDataEnabledChanged onDataEnabledChanged, CallbackEvent.OnDisplayInfoChanged onDisplayInfoChanged, CallbackEvent.OnServiceStateChanged onServiceStateChanged, CallbackEvent.OnSignalStrengthChanged onSignalStrengthChanged, CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged onCarrierRoamingNtnSignalStrengthChanged, Set set, Set set2, int i) {
        if ((i & 1) != 0) {
            onDataActivity = telephonyCallbackState.onDataActivity;
        }
        CallbackEvent.OnDataActivity onDataActivity2 = onDataActivity;
        if ((i & 2) != 0) {
            onCarrierNetworkChange = telephonyCallbackState.onCarrierNetworkChange;
        }
        CallbackEvent.OnCarrierNetworkChange onCarrierNetworkChange2 = onCarrierNetworkChange;
        if ((i & 4) != 0) {
            onCarrierRoamingNtnModeChanged = telephonyCallbackState.onCarrierRoamingNtnModeChanged;
        }
        return telephonyCallbackState.copy(onDataActivity2, onCarrierNetworkChange2, onCarrierRoamingNtnModeChanged, (i & 8) != 0 ? telephonyCallbackState.onDataConnectionStateChanged : onDataConnectionStateChanged, (i & 16) != 0 ? telephonyCallbackState.onDataEnabledChanged : onDataEnabledChanged, (i & 32) != 0 ? telephonyCallbackState.onDisplayInfoChanged : onDisplayInfoChanged, (i & 64) != 0 ? telephonyCallbackState.onServiceStateChanged : onServiceStateChanged, (i & 128) != 0 ? telephonyCallbackState.onSignalStrengthChanged : onSignalStrengthChanged, (i & 256) != 0 ? telephonyCallbackState.onCarrierRoamingNtnSignalStrengthChanged : onCarrierRoamingNtnSignalStrengthChanged, (i & 512) != 0 ? telephonyCallbackState.addedCallbackModes : set, (i & 1024) != 0 ? telephonyCallbackState.removedCallbackModes : set2);
    }

    public final TelephonyCallbackState applyEvent(CallbackEvent callbackEvent) {
        if (callbackEvent instanceof CallbackEvent.OnCarrierNetworkChange) {
            return copy$default(this, null, (CallbackEvent.OnCarrierNetworkChange) callbackEvent, null, null, null, null, null, null, null, null, null, 2045);
        }
        if (callbackEvent instanceof CallbackEvent.OnCarrierRoamingNtnModeChanged) {
            return copy$default(this, null, null, (CallbackEvent.OnCarrierRoamingNtnModeChanged) callbackEvent, null, null, null, null, null, null, null, null, 2043);
        }
        if (callbackEvent instanceof CallbackEvent.OnDataActivity) {
            return copy$default(this, (CallbackEvent.OnDataActivity) callbackEvent, null, null, null, null, null, null, null, null, null, null, 2046);
        }
        if (callbackEvent instanceof CallbackEvent.OnDataConnectionStateChanged) {
            return copy$default(this, null, null, null, (CallbackEvent.OnDataConnectionStateChanged) callbackEvent, null, null, null, null, null, null, null, 2039);
        }
        if (callbackEvent instanceof CallbackEvent.OnDataEnabledChanged) {
            return copy$default(this, null, null, null, null, (CallbackEvent.OnDataEnabledChanged) callbackEvent, null, null, null, null, null, null, 2031);
        }
        if (callbackEvent instanceof CallbackEvent.OnDisplayInfoChanged) {
            return copy$default(this, null, null, null, null, null, (CallbackEvent.OnDisplayInfoChanged) callbackEvent, null, null, null, null, null, FlexibleUtils.FLEXIBLE_TASK_FULLSCREEN_TO_FLEXIBLE_CLICK_EVENT);
        }
        if (callbackEvent instanceof CallbackEvent.OnServiceStateChanged) {
            return copy$default(this, null, null, null, null, null, null, (CallbackEvent.OnServiceStateChanged) callbackEvent, null, null, null, null, 1983);
        }
        if (callbackEvent instanceof CallbackEvent.OnSignalStrengthChanged) {
            return copy$default(this, null, null, null, null, null, null, null, (CallbackEvent.OnSignalStrengthChanged) callbackEvent, null, null, null, 1919);
        }
        if (callbackEvent instanceof CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged) {
            return copy$default(this, null, null, null, null, null, null, null, null, (CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged) callbackEvent, null, null, 1791);
        }
        if (callbackEvent instanceof CallbackEvent.OnCallBackModeStarted) {
            CallbackEvent.OnCallBackModeStarted onCallBackModeStarted = (CallbackEvent.OnCallBackModeStarted) callbackEvent;
            boolean zContains = this.removedCallbackModes.contains(Integer.valueOf(onCallBackModeStarted.getType()));
            Set<Integer> setPlus = this.addedCallbackModes;
            if (!zContains) {
                setPlus = SetsKt___SetsKt.plus(setPlus, Integer.valueOf(onCallBackModeStarted.getType()));
            }
            Set<Integer> set = setPlus;
            boolean zContains2 = this.addedCallbackModes.contains(Integer.valueOf(onCallBackModeStarted.getType()));
            Set<Integer> setMinus = this.removedCallbackModes;
            if (!zContains2) {
                setMinus = SetsKt___SetsKt.minus(setMinus, Integer.valueOf(onCallBackModeStarted.getType()));
            }
            return copy$default(this, null, null, null, null, null, null, null, null, null, set, setMinus, 511);
        }
        if (!(callbackEvent instanceof CallbackEvent.OnCallBackModeStopped)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        CallbackEvent.OnCallBackModeStopped onCallBackModeStopped = (CallbackEvent.OnCallBackModeStopped) callbackEvent;
        boolean zContains3 = this.removedCallbackModes.contains(Integer.valueOf(onCallBackModeStopped.getType()));
        Set<Integer> setMinus2 = this.addedCallbackModes;
        if (!zContains3) {
            setMinus2 = SetsKt___SetsKt.minus(setMinus2, Integer.valueOf(onCallBackModeStopped.getType()));
        }
        Set<Integer> set2 = setMinus2;
        boolean zContains4 = this.addedCallbackModes.contains(Integer.valueOf(onCallBackModeStopped.getType()));
        Set<Integer> setPlus2 = this.removedCallbackModes;
        if (!zContains4) {
            setPlus2 = SetsKt___SetsKt.plus(setPlus2, Integer.valueOf(onCallBackModeStopped.getType()));
        }
        return copy$default(this, null, null, null, null, null, null, null, null, null, set2, setPlus2, 511);
    }

    public final CallbackEvent.OnDataActivity component1() {
        return this.onDataActivity;
    }

    public final Set<Integer> component10() {
        return this.addedCallbackModes;
    }

    public final Set<Integer> component11() {
        return this.removedCallbackModes;
    }

    public final CallbackEvent.OnCarrierNetworkChange component2() {
        return this.onCarrierNetworkChange;
    }

    public final CallbackEvent.OnCarrierRoamingNtnModeChanged component3() {
        return this.onCarrierRoamingNtnModeChanged;
    }

    public final CallbackEvent.OnDataConnectionStateChanged component4() {
        return this.onDataConnectionStateChanged;
    }

    public final CallbackEvent.OnDataEnabledChanged component5() {
        return this.onDataEnabledChanged;
    }

    public final CallbackEvent.OnDisplayInfoChanged component6() {
        return this.onDisplayInfoChanged;
    }

    public final CallbackEvent.OnServiceStateChanged component7() {
        return this.onServiceStateChanged;
    }

    public final CallbackEvent.OnSignalStrengthChanged component8() {
        return this.onSignalStrengthChanged;
    }

    public final CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged component9() {
        return this.onCarrierRoamingNtnSignalStrengthChanged;
    }

    public final TelephonyCallbackState copy(CallbackEvent.OnDataActivity onDataActivity, CallbackEvent.OnCarrierNetworkChange onCarrierNetworkChange, CallbackEvent.OnCarrierRoamingNtnModeChanged onCarrierRoamingNtnModeChanged, CallbackEvent.OnDataConnectionStateChanged onDataConnectionStateChanged, CallbackEvent.OnDataEnabledChanged onDataEnabledChanged, CallbackEvent.OnDisplayInfoChanged onDisplayInfoChanged, CallbackEvent.OnServiceStateChanged onServiceStateChanged, CallbackEvent.OnSignalStrengthChanged onSignalStrengthChanged, CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged onCarrierRoamingNtnSignalStrengthChanged, Set<Integer> set, Set<Integer> set2) {
        return new TelephonyCallbackState(onDataActivity, onCarrierNetworkChange, onCarrierRoamingNtnModeChanged, onDataConnectionStateChanged, onDataEnabledChanged, onDisplayInfoChanged, onServiceStateChanged, onSignalStrengthChanged, onCarrierRoamingNtnSignalStrengthChanged, set, set2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TelephonyCallbackState)) {
            return false;
        }
        TelephonyCallbackState telephonyCallbackState = (TelephonyCallbackState) obj;
        return Intrinsics.areEqual(this.onDataActivity, telephonyCallbackState.onDataActivity) && Intrinsics.areEqual(this.onCarrierNetworkChange, telephonyCallbackState.onCarrierNetworkChange) && Intrinsics.areEqual(this.onCarrierRoamingNtnModeChanged, telephonyCallbackState.onCarrierRoamingNtnModeChanged) && Intrinsics.areEqual(this.onDataConnectionStateChanged, telephonyCallbackState.onDataConnectionStateChanged) && Intrinsics.areEqual(this.onDataEnabledChanged, telephonyCallbackState.onDataEnabledChanged) && Intrinsics.areEqual(this.onDisplayInfoChanged, telephonyCallbackState.onDisplayInfoChanged) && Intrinsics.areEqual(this.onServiceStateChanged, telephonyCallbackState.onServiceStateChanged) && Intrinsics.areEqual(this.onSignalStrengthChanged, telephonyCallbackState.onSignalStrengthChanged) && Intrinsics.areEqual(this.onCarrierRoamingNtnSignalStrengthChanged, telephonyCallbackState.onCarrierRoamingNtnSignalStrengthChanged) && Intrinsics.areEqual(this.addedCallbackModes, telephonyCallbackState.addedCallbackModes) && Intrinsics.areEqual(this.removedCallbackModes, telephonyCallbackState.removedCallbackModes);
    }

    public final Set<Integer> getAddedCallbackModes() {
        return this.addedCallbackModes;
    }

    public final CallbackEvent.OnCarrierNetworkChange getOnCarrierNetworkChange() {
        return this.onCarrierNetworkChange;
    }

    public final CallbackEvent.OnCarrierRoamingNtnModeChanged getOnCarrierRoamingNtnModeChanged() {
        return this.onCarrierRoamingNtnModeChanged;
    }

    public final CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged getOnCarrierRoamingNtnSignalStrengthChanged() {
        return this.onCarrierRoamingNtnSignalStrengthChanged;
    }

    public final CallbackEvent.OnDataActivity getOnDataActivity() {
        return this.onDataActivity;
    }

    public final CallbackEvent.OnDataConnectionStateChanged getOnDataConnectionStateChanged() {
        return this.onDataConnectionStateChanged;
    }

    public final CallbackEvent.OnDataEnabledChanged getOnDataEnabledChanged() {
        return this.onDataEnabledChanged;
    }

    public final CallbackEvent.OnDisplayInfoChanged getOnDisplayInfoChanged() {
        return this.onDisplayInfoChanged;
    }

    public final CallbackEvent.OnServiceStateChanged getOnServiceStateChanged() {
        return this.onServiceStateChanged;
    }

    public final CallbackEvent.OnSignalStrengthChanged getOnSignalStrengthChanged() {
        return this.onSignalStrengthChanged;
    }

    public final Set<Integer> getRemovedCallbackModes() {
        return this.removedCallbackModes;
    }

    public final int hashCode() {
        CallbackEvent.OnDataActivity onDataActivity = this.onDataActivity;
        int iHashCode = (onDataActivity == null ? 0 : Integer.hashCode(onDataActivity.direction)) * 31;
        CallbackEvent.OnCarrierNetworkChange onCarrierNetworkChange = this.onCarrierNetworkChange;
        int iHashCode2 = (iHashCode + (onCarrierNetworkChange == null ? 0 : Boolean.hashCode(onCarrierNetworkChange.active))) * 31;
        CallbackEvent.OnCarrierRoamingNtnModeChanged onCarrierRoamingNtnModeChanged = this.onCarrierRoamingNtnModeChanged;
        int iHashCode3 = (iHashCode2 + (onCarrierRoamingNtnModeChanged == null ? 0 : Boolean.hashCode(onCarrierRoamingNtnModeChanged.active))) * 31;
        CallbackEvent.OnDataConnectionStateChanged onDataConnectionStateChanged = this.onDataConnectionStateChanged;
        int iHashCode4 = (iHashCode3 + (onDataConnectionStateChanged == null ? 0 : Integer.hashCode(onDataConnectionStateChanged.dataState))) * 31;
        CallbackEvent.OnDataEnabledChanged onDataEnabledChanged = this.onDataEnabledChanged;
        int iHashCode5 = (iHashCode4 + (onDataEnabledChanged == null ? 0 : Boolean.hashCode(onDataEnabledChanged.enabled))) * 31;
        CallbackEvent.OnDisplayInfoChanged onDisplayInfoChanged = this.onDisplayInfoChanged;
        int iHashCode6 = (iHashCode5 + (onDisplayInfoChanged == null ? 0 : onDisplayInfoChanged.hashCode())) * 31;
        CallbackEvent.OnServiceStateChanged onServiceStateChanged = this.onServiceStateChanged;
        int iHashCode7 = (iHashCode6 + (onServiceStateChanged == null ? 0 : onServiceStateChanged.hashCode())) * 31;
        CallbackEvent.OnSignalStrengthChanged onSignalStrengthChanged = this.onSignalStrengthChanged;
        int iHashCode8 = (iHashCode7 + (onSignalStrengthChanged == null ? 0 : onSignalStrengthChanged.hashCode())) * 31;
        CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged onCarrierRoamingNtnSignalStrengthChanged = this.onCarrierRoamingNtnSignalStrengthChanged;
        return this.removedCallbackModes.hashCode() + ((this.addedCallbackModes.hashCode() + ((iHashCode8 + (onCarrierRoamingNtnSignalStrengthChanged != null ? onCarrierRoamingNtnSignalStrengthChanged.hashCode() : 0)) * 31)) * 31);
    }

    public String toString() {
        return "TelephonyCallbackState(onDataActivity=" + this.onDataActivity + ", onCarrierNetworkChange=" + this.onCarrierNetworkChange + ", onCarrierRoamingNtnModeChanged=" + this.onCarrierRoamingNtnModeChanged + ", onDataConnectionStateChanged=" + this.onDataConnectionStateChanged + ", onDataEnabledChanged=" + this.onDataEnabledChanged + ", onDisplayInfoChanged=" + this.onDisplayInfoChanged + ", onServiceStateChanged=" + this.onServiceStateChanged + ", onSignalStrengthChanged=" + this.onSignalStrengthChanged + ", onCarrierRoamingNtnSignalStrengthChanged=" + this.onCarrierRoamingNtnSignalStrengthChanged + ", addedCallbackModes=" + this.addedCallbackModes + ", removedCallbackModes=" + this.removedCallbackModes + ")";
    }

    public /* synthetic */ TelephonyCallbackState() {
        this(null, null, null, null, null, null, null, null, null, SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet());
    }
}
