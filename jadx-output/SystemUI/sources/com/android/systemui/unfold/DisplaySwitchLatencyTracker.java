package com.android.systemui.unfold;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import android.os.Trace;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.data.repository.DeviceStateRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.unfold.data.repository.ScreenTimeoutPolicyRepository;
import com.android.systemui.unfold.domain.interactor.DisplaySwitchState;
import com.android.systemui.unfold.domain.interactor.DisplaySwitchTrackingInteractor;
import com.android.systemui.util.Utils;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DisplaySwitchLatencyTracker implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DisplaySwitchLatency";
    private final ActiveNotificationsInteractor activeNotificationsInteractor;
    private final Context context;
    private final DeviceStateManager deviceStateManager;
    private final DisplaySwitchTrackingInteractor displaySwitchInteractor;
    private final DisplaySwitchLatencyLogger displaySwitchLatencyLogger;
    private final KeyguardInteractor keyguardInteractor;
    private final LatencyTracker latencyTracker;
    private final PowerInteractor powerInteractor;
    private final CoroutineScope scope;
    private final ScreenTimeoutPolicyRepository screenTimeoutPolicyRepository;
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class DisplaySwitchLatencyEvent {
        public final int externalDisplayCount;
        public final int fromDensityDpi;
        public final int fromFocusedAppUid;
        public final int fromFoldableDeviceState;
        public final int fromPipAppUid;
        public final int fromState;
        private final Set<Integer> fromVisibleAppsUid;
        public final int hallSensorToDeviceStateChangeMs;
        public final int hallSensorToFirstHingeAngleChangeMs;
        public final int latencyMs;
        public final int notificationCount;
        public final int onDrawnToOnScreenTurnedOnMs;
        public final int onScreenTurningOnToOnDrawnMs;
        public final int screenWakelockStatus;
        public final int throttlingLevel;
        public final int toDensityDpi;
        public final int toFocusedAppUid;
        public final int toFoldableDeviceState;
        public final int toPipAppUid;
        public final int toState;
        private final Set<Integer> toVisibleAppsUid;
        public final int trackingResult;
        public final int vskinTemperatureC;

        public DisplaySwitchLatencyEvent(int i, int i2, int i3, int i4, int i5, Set<Integer> set, int i6, int i7, int i8, int i9, int i10, Set<Integer> set2, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21) {
            this.latencyMs = i;
            this.fromFoldableDeviceState = i2;
            this.fromState = i3;
            this.fromFocusedAppUid = i4;
            this.fromPipAppUid = i5;
            this.fromVisibleAppsUid = set;
            this.fromDensityDpi = i6;
            this.toFoldableDeviceState = i7;
            this.toState = i8;
            this.toFocusedAppUid = i9;
            this.toPipAppUid = i10;
            this.toVisibleAppsUid = set2;
            this.toDensityDpi = i11;
            this.notificationCount = i12;
            this.externalDisplayCount = i13;
            this.throttlingLevel = i14;
            this.vskinTemperatureC = i15;
            this.hallSensorToFirstHingeAngleChangeMs = i16;
            this.hallSensorToDeviceStateChangeMs = i17;
            this.onScreenTurningOnToOnDrawnMs = i18;
            this.onDrawnToOnScreenTurnedOnMs = i19;
            this.trackingResult = i20;
            this.screenWakelockStatus = i21;
        }

        public static /* synthetic */ DisplaySwitchLatencyEvent copy$default(DisplaySwitchLatencyEvent displaySwitchLatencyEvent, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            int i10;
            int i11;
            int i12 = (i9 & 1) != 0 ? displaySwitchLatencyEvent.latencyMs : i;
            int i13 = (i9 & 2) != 0 ? displaySwitchLatencyEvent.fromFoldableDeviceState : i2;
            int i14 = (i9 & 4) != 0 ? displaySwitchLatencyEvent.fromState : i3;
            int i15 = displaySwitchLatencyEvent.fromFocusedAppUid;
            int i16 = displaySwitchLatencyEvent.fromPipAppUid;
            Set<Integer> set = displaySwitchLatencyEvent.fromVisibleAppsUid;
            int i17 = displaySwitchLatencyEvent.fromDensityDpi;
            int i18 = (i9 & 128) != 0 ? displaySwitchLatencyEvent.toFoldableDeviceState : i4;
            int i19 = (i9 & 256) != 0 ? displaySwitchLatencyEvent.toState : i5;
            int i20 = displaySwitchLatencyEvent.toFocusedAppUid;
            int i21 = displaySwitchLatencyEvent.toPipAppUid;
            Set<Integer> set2 = displaySwitchLatencyEvent.toVisibleAppsUid;
            int i22 = displaySwitchLatencyEvent.toDensityDpi;
            int i23 = (i9 & 8192) != 0 ? displaySwitchLatencyEvent.notificationCount : i6;
            int i24 = displaySwitchLatencyEvent.externalDisplayCount;
            int i25 = displaySwitchLatencyEvent.throttlingLevel;
            int i26 = displaySwitchLatencyEvent.vskinTemperatureC;
            int i27 = displaySwitchLatencyEvent.hallSensorToFirstHingeAngleChangeMs;
            int i28 = displaySwitchLatencyEvent.hallSensorToDeviceStateChangeMs;
            int i29 = displaySwitchLatencyEvent.onScreenTurningOnToOnDrawnMs;
            int i30 = displaySwitchLatencyEvent.onDrawnToOnScreenTurnedOnMs;
            if ((i9 & 2097152) != 0) {
                i10 = i30;
                i11 = displaySwitchLatencyEvent.trackingResult;
            } else {
                i10 = i30;
                i11 = i7;
            }
            return displaySwitchLatencyEvent.copy(i12, i13, i14, i15, i16, set, i17, i18, i19, i20, i21, set2, i22, i23, i24, i25, i26, i27, i28, i29, i10, i11, (i9 & 4194304) != 0 ? displaySwitchLatencyEvent.screenWakelockStatus : i8);
        }

        public final Set<Integer> component12() {
            return this.toVisibleAppsUid;
        }

        public final Set<Integer> component6() {
            return this.fromVisibleAppsUid;
        }

        public final DisplaySwitchLatencyEvent copy(int i, int i2, int i3, int i4, int i5, Set<Integer> set, int i6, int i7, int i8, int i9, int i10, Set<Integer> set2, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21) {
            return new DisplaySwitchLatencyEvent(i, i2, i3, i4, i5, set, i6, i7, i8, i9, i10, set2, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DisplaySwitchLatencyEvent)) {
                return false;
            }
            DisplaySwitchLatencyEvent displaySwitchLatencyEvent = (DisplaySwitchLatencyEvent) obj;
            return this.latencyMs == displaySwitchLatencyEvent.latencyMs && this.fromFoldableDeviceState == displaySwitchLatencyEvent.fromFoldableDeviceState && this.fromState == displaySwitchLatencyEvent.fromState && this.fromFocusedAppUid == displaySwitchLatencyEvent.fromFocusedAppUid && this.fromPipAppUid == displaySwitchLatencyEvent.fromPipAppUid && Intrinsics.areEqual(this.fromVisibleAppsUid, displaySwitchLatencyEvent.fromVisibleAppsUid) && this.fromDensityDpi == displaySwitchLatencyEvent.fromDensityDpi && this.toFoldableDeviceState == displaySwitchLatencyEvent.toFoldableDeviceState && this.toState == displaySwitchLatencyEvent.toState && this.toFocusedAppUid == displaySwitchLatencyEvent.toFocusedAppUid && this.toPipAppUid == displaySwitchLatencyEvent.toPipAppUid && Intrinsics.areEqual(this.toVisibleAppsUid, displaySwitchLatencyEvent.toVisibleAppsUid) && this.toDensityDpi == displaySwitchLatencyEvent.toDensityDpi && this.notificationCount == displaySwitchLatencyEvent.notificationCount && this.externalDisplayCount == displaySwitchLatencyEvent.externalDisplayCount && this.throttlingLevel == displaySwitchLatencyEvent.throttlingLevel && this.vskinTemperatureC == displaySwitchLatencyEvent.vskinTemperatureC && this.hallSensorToFirstHingeAngleChangeMs == displaySwitchLatencyEvent.hallSensorToFirstHingeAngleChangeMs && this.hallSensorToDeviceStateChangeMs == displaySwitchLatencyEvent.hallSensorToDeviceStateChangeMs && this.onScreenTurningOnToOnDrawnMs == displaySwitchLatencyEvent.onScreenTurningOnToOnDrawnMs && this.onDrawnToOnScreenTurnedOnMs == displaySwitchLatencyEvent.onDrawnToOnScreenTurnedOnMs && this.trackingResult == displaySwitchLatencyEvent.trackingResult && this.screenWakelockStatus == displaySwitchLatencyEvent.screenWakelockStatus;
        }

        public final int getExternalDisplayCount() {
            return this.externalDisplayCount;
        }

        public final int getFromDensityDpi() {
            return this.fromDensityDpi;
        }

        public final int getFromFocusedAppUid() {
            return this.fromFocusedAppUid;
        }

        public final int getFromFoldableDeviceState() {
            return this.fromFoldableDeviceState;
        }

        public final int getFromPipAppUid() {
            return this.fromPipAppUid;
        }

        public final int getFromState() {
            return this.fromState;
        }

        public final Set<Integer> getFromVisibleAppsUid() {
            return this.fromVisibleAppsUid;
        }

        public final int getHallSensorToDeviceStateChangeMs() {
            return this.hallSensorToDeviceStateChangeMs;
        }

        public final int getHallSensorToFirstHingeAngleChangeMs() {
            return this.hallSensorToFirstHingeAngleChangeMs;
        }

        public final int getLatencyMs() {
            return this.latencyMs;
        }

        public final int getNotificationCount() {
            return this.notificationCount;
        }

        public final int getOnDrawnToOnScreenTurnedOnMs() {
            return this.onDrawnToOnScreenTurnedOnMs;
        }

        public final int getOnScreenTurningOnToOnDrawnMs() {
            return this.onScreenTurningOnToOnDrawnMs;
        }

        public final int getScreenWakelockStatus() {
            return this.screenWakelockStatus;
        }

        public final int getThrottlingLevel() {
            return this.throttlingLevel;
        }

        public final int getToDensityDpi() {
            return this.toDensityDpi;
        }

        public final int getToFocusedAppUid() {
            return this.toFocusedAppUid;
        }

        public final int getToFoldableDeviceState() {
            return this.toFoldableDeviceState;
        }

        public final int getToPipAppUid() {
            return this.toPipAppUid;
        }

        public final int getToState() {
            return this.toState;
        }

        public final Set<Integer> getToVisibleAppsUid() {
            return this.toVisibleAppsUid;
        }

        public final int getTrackingResult() {
            return this.trackingResult;
        }

        public final int getVskinTemperatureC() {
            return this.vskinTemperatureC;
        }

        public final int hashCode() {
            return Integer.hashCode(this.screenWakelockStatus) + MonoSpline$$ExternalSyntheticOutline0.m(this.trackingResult, MonoSpline$$ExternalSyntheticOutline0.m(this.onDrawnToOnScreenTurnedOnMs, MonoSpline$$ExternalSyntheticOutline0.m(this.onScreenTurningOnToOnDrawnMs, MonoSpline$$ExternalSyntheticOutline0.m(this.hallSensorToDeviceStateChangeMs, MonoSpline$$ExternalSyntheticOutline0.m(this.hallSensorToFirstHingeAngleChangeMs, MonoSpline$$ExternalSyntheticOutline0.m(this.vskinTemperatureC, MonoSpline$$ExternalSyntheticOutline0.m(this.throttlingLevel, MonoSpline$$ExternalSyntheticOutline0.m(this.externalDisplayCount, MonoSpline$$ExternalSyntheticOutline0.m(this.notificationCount, MonoSpline$$ExternalSyntheticOutline0.m(this.toDensityDpi, (this.toVisibleAppsUid.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.toPipAppUid, MonoSpline$$ExternalSyntheticOutline0.m(this.toFocusedAppUid, MonoSpline$$ExternalSyntheticOutline0.m(this.toState, MonoSpline$$ExternalSyntheticOutline0.m(this.toFoldableDeviceState, MonoSpline$$ExternalSyntheticOutline0.m(this.fromDensityDpi, (this.fromVisibleAppsUid.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.fromPipAppUid, MonoSpline$$ExternalSyntheticOutline0.m(this.fromFocusedAppUid, MonoSpline$$ExternalSyntheticOutline0.m(this.fromState, MonoSpline$$ExternalSyntheticOutline0.m(this.fromFoldableDeviceState, Integer.hashCode(this.latencyMs) * 31, 31), 31), 31), 31)) * 31, 31), 31), 31), 31), 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        }

        public String toString() {
            Set<Integer> set = this.fromVisibleAppsUid;
            Set<Integer> set2 = this.toVisibleAppsUid;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("DisplaySwitchLatencyEvent(latencyMs=", this.latencyMs, this.fromFoldableDeviceState, ", fromFoldableDeviceState=", ", fromState=");
            RectList$$ExternalSyntheticOutline0.m(this.fromState, this.fromFocusedAppUid, ", fromFocusedAppUid=", ", fromPipAppUid=", sbM);
            sbM.append(this.fromPipAppUid);
            sbM.append(", fromVisibleAppsUid=");
            sbM.append(set);
            sbM.append(", fromDensityDpi=");
            RectList$$ExternalSyntheticOutline0.m(this.fromDensityDpi, this.toFoldableDeviceState, ", toFoldableDeviceState=", ", toState=", sbM);
            RectList$$ExternalSyntheticOutline0.m(this.toState, this.toFocusedAppUid, ", toFocusedAppUid=", ", toPipAppUid=", sbM);
            sbM.append(this.toPipAppUid);
            sbM.append(", toVisibleAppsUid=");
            sbM.append(set2);
            sbM.append(", toDensityDpi=");
            RectList$$ExternalSyntheticOutline0.m(this.toDensityDpi, this.notificationCount, ", notificationCount=", ", externalDisplayCount=", sbM);
            RectList$$ExternalSyntheticOutline0.m(this.externalDisplayCount, this.throttlingLevel, ", throttlingLevel=", ", vskinTemperatureC=", sbM);
            RectList$$ExternalSyntheticOutline0.m(this.vskinTemperatureC, this.hallSensorToFirstHingeAngleChangeMs, ", hallSensorToFirstHingeAngleChangeMs=", ", hallSensorToDeviceStateChangeMs=", sbM);
            RectList$$ExternalSyntheticOutline0.m(this.hallSensorToDeviceStateChangeMs, this.onScreenTurningOnToOnDrawnMs, ", onScreenTurningOnToOnDrawnMs=", ", onDrawnToOnScreenTurnedOnMs=", sbM);
            RectList$$ExternalSyntheticOutline0.m(this.onDrawnToOnScreenTurnedOnMs, this.trackingResult, ", trackingResult=", ", screenWakelockStatus=", sbM);
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.screenWakelockStatus, ")", sbM);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class DisplaySwitchUpdate {
        public final long elapsedTime;
        private final DisplaySwitchLatencyEvent event;
        private final DisplaySwitchState switchState;

        public DisplaySwitchUpdate(DisplaySwitchState displaySwitchState, long j, DisplaySwitchLatencyEvent displaySwitchLatencyEvent) {
            this.switchState = displaySwitchState;
            this.elapsedTime = j;
            this.event = displaySwitchLatencyEvent;
        }

        public final DisplaySwitchState component1() {
            return this.switchState;
        }

        public final DisplaySwitchLatencyEvent component3() {
            return this.event;
        }

        public final DisplaySwitchUpdate copy(DisplaySwitchState displaySwitchState, long j, DisplaySwitchLatencyEvent displaySwitchLatencyEvent) {
            return new DisplaySwitchUpdate(displaySwitchState, j, displaySwitchLatencyEvent);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DisplaySwitchUpdate)) {
                return false;
            }
            DisplaySwitchUpdate displaySwitchUpdate = (DisplaySwitchUpdate) obj;
            return Intrinsics.areEqual(this.switchState, displaySwitchUpdate.switchState) && this.elapsedTime == displaySwitchUpdate.elapsedTime && Intrinsics.areEqual(this.event, displaySwitchUpdate.event);
        }

        public final long getElapsedTime() {
            return this.elapsedTime;
        }

        public final DisplaySwitchLatencyEvent getEvent() {
            return this.event;
        }

        public final DisplaySwitchState getSwitchState() {
            return this.switchState;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.switchState.hashCode() * 31, 31, this.elapsedTime);
            DisplaySwitchLatencyEvent displaySwitchLatencyEvent = this.event;
            return iM + (displaySwitchLatencyEvent == null ? 0 : displaySwitchLatencyEvent.hashCode());
        }

        public String toString() {
            return "DisplaySwitchUpdate(switchState=" + this.switchState + ", elapsedTime=" + this.elapsedTime + ", event=" + this.event + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class TrackingResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TrackingResult[] $VALUES;
        public static final TrackingResult CORRUPTED;
        public static final TrackingResult SUCCESS;
        public static final TrackingResult TIMED_OUT;

        static {
            TrackingResult trackingResult = new TrackingResult("SUCCESS", 0);
            SUCCESS = trackingResult;
            TrackingResult trackingResult2 = new TrackingResult("CORRUPTED", 1);
            CORRUPTED = trackingResult2;
            TrackingResult trackingResult3 = new TrackingResult("TIMED_OUT", 2);
            TIMED_OUT = trackingResult3;
            TrackingResult[] trackingResultArr = {trackingResult, trackingResult2, trackingResult3};
            $VALUES = trackingResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(trackingResultArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static TrackingResult valueOf(String str) {
            return (TrackingResult) Enum.valueOf(TrackingResult.class, str);
        }

        public static TrackingResult[] values() {
            return (TrackingResult[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class UpdatesChain {
        private final DisplaySwitchUpdate finalUpdate;
        private final DisplaySwitchUpdate lastSwitchingUpdate;
        private final DisplaySwitchUpdate startIdleState;
        public final boolean timedOut;
        public final boolean wasCorrupted;

        public UpdatesChain(DisplaySwitchUpdate displaySwitchUpdate, DisplaySwitchUpdate displaySwitchUpdate2, boolean z, DisplaySwitchUpdate displaySwitchUpdate3, boolean z2) {
            this.startIdleState = displaySwitchUpdate;
            this.lastSwitchingUpdate = displaySwitchUpdate2;
            this.wasCorrupted = z;
            this.finalUpdate = displaySwitchUpdate3;
            this.timedOut = z2;
        }

        public final DisplaySwitchUpdate component1() {
            return this.startIdleState;
        }

        public final DisplaySwitchUpdate component2() {
            return this.lastSwitchingUpdate;
        }

        public final DisplaySwitchUpdate component4() {
            return this.finalUpdate;
        }

        public final UpdatesChain copy(DisplaySwitchUpdate displaySwitchUpdate, DisplaySwitchUpdate displaySwitchUpdate2, boolean z, DisplaySwitchUpdate displaySwitchUpdate3, boolean z2) {
            return new UpdatesChain(displaySwitchUpdate, displaySwitchUpdate2, z, displaySwitchUpdate3, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdatesChain)) {
                return false;
            }
            UpdatesChain updatesChain = (UpdatesChain) obj;
            return Intrinsics.areEqual(this.startIdleState, updatesChain.startIdleState) && Intrinsics.areEqual(this.lastSwitchingUpdate, updatesChain.lastSwitchingUpdate) && this.wasCorrupted == updatesChain.wasCorrupted && Intrinsics.areEqual(this.finalUpdate, updatesChain.finalUpdate) && this.timedOut == updatesChain.timedOut;
        }

        public final DisplaySwitchUpdate getFinalUpdate() {
            return this.finalUpdate;
        }

        public final DisplaySwitchUpdate getLastSwitchingUpdate() {
            return this.lastSwitchingUpdate;
        }

        public final DisplaySwitchUpdate getStartIdleState() {
            return this.startIdleState;
        }

        public final boolean getTimedOut() {
            return this.timedOut;
        }

        public final boolean getWasCorrupted() {
            return this.wasCorrupted;
        }

        public final int hashCode() {
            DisplaySwitchUpdate displaySwitchUpdate = this.startIdleState;
            int iHashCode = (displaySwitchUpdate == null ? 0 : displaySwitchUpdate.hashCode()) * 31;
            DisplaySwitchUpdate displaySwitchUpdate2 = this.lastSwitchingUpdate;
            return Boolean.hashCode(this.timedOut) + ((this.finalUpdate.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (displaySwitchUpdate2 != null ? displaySwitchUpdate2.hashCode() : 0)) * 31, 31, this.wasCorrupted)) * 31);
        }

        public String toString() {
            DisplaySwitchUpdate displaySwitchUpdate = this.startIdleState;
            DisplaySwitchUpdate displaySwitchUpdate2 = this.lastSwitchingUpdate;
            DisplaySwitchUpdate displaySwitchUpdate3 = this.finalUpdate;
            StringBuilder sb = new StringBuilder("UpdatesChain(startIdleState=");
            sb.append(displaySwitchUpdate);
            sb.append(", lastSwitchingUpdate=");
            sb.append(displaySwitchUpdate2);
            sb.append(", wasCorrupted=");
            sb.append(this.wasCorrupted);
            sb.append(", finalUpdate=");
            sb.append(displaySwitchUpdate3);
            sb.append(", timedOut=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.timedOut);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.DisplaySwitchLatencyTracker$start$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.unfold.DisplaySwitchLatencyTracker$start$1$2, reason: invalid class name */
        final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2 {
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                DisplaySwitchLatencyTracker.access$startLatencyTracking((DisplaySwitchLatencyTracker) this.receiver, (DisplaySwitchState) obj);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.unfold.DisplaySwitchLatencyTracker$start$1$6, reason: invalid class name */
        public final class AnonymousClass6 implements FlowCollector {
            public /* synthetic */ DisplaySwitchLatencyTracker this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                UpdatesChain updatesChain = (UpdatesChain) obj;
                DisplaySwitchLatencyTracker displaySwitchLatencyTracker = this.this$0;
                if (Trace.isEnabled()) {
                    Trace.instantForTrack(4096L, DisplaySwitchLatencyTracker.TAG, "new states: " + updatesChain + " ");
                }
                if (updatesChain.getWasCorrupted() || updatesChain.getTimedOut()) {
                    displaySwitchLatencyTracker.latencyTracker.onActionCancel(13);
                    displaySwitchLatencyTracker.latencyTracker.onActionCancel(34);
                } else {
                    displaySwitchLatencyTracker.latencyTracker.onActionEnd(13);
                    if (displaySwitchLatencyTracker.getToState() != 9) {
                        displaySwitchLatencyTracker.latencyTracker.onActionEnd(34);
                    } else {
                        displaySwitchLatencyTracker.latencyTracker.onActionCancel(34);
                    }
                }
                DisplaySwitchLatencyTracker.access$logDisplaySwitchEvent(displaySwitchLatencyTracker, updatesChain);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DisplaySwitchLatencyTracker.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow displaySwitchState = DisplaySwitchLatencyTracker.this.displaySwitchInteractor.getDisplaySwitchState();
                DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$1 displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$1 = new DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$1();
                displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = displaySwitchState;
                VarHandle.storeStoreFence();
                Flow flowOnEach = FlowKt.onEach(displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$1, new AnonymousClass2(2, DisplaySwitchLatencyTracker.this, DisplaySwitchLatencyTracker.class, "startLatencyTracking", "startLatencyTracking(Lcom/android/systemui/unfold/domain/interactor/DisplaySwitchState;)V", 4));
                DisplaySwitchLatencyTracker displaySwitchLatencyTracker = DisplaySwitchLatencyTracker.this;
                DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$1 displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$1 = new DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$1();
                displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowOnEach;
                displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$1.receiver$inlined = displaySwitchLatencyTracker;
                VarHandle.storeStoreFence();
                Flow flow = FlowKt.flow(new DisplaySwitchLatencyTracker$windowed$2(4, displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$1, null));
                DisplaySwitchLatencyTracker displaySwitchLatencyTracker2 = DisplaySwitchLatencyTracker.this;
                AnonymousClass6 anonymousClass6 = new AnonymousClass6();
                anonymousClass6.this$0 = displaySwitchLatencyTracker2;
                VarHandle.storeStoreFence();
                this.label = 1;
                DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$2$2 displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$2$2 = new DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$2$2();
                displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$2$2.$this_unsafeFlow = anonymousClass6;
                displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$2$2.receiver$inlined = displaySwitchLatencyTracker2;
                VarHandle.storeStoreFence();
                DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$2$2 displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$2$2 = new DisplaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$2$2();
                displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$2$2.$this_unsafeFlow = displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$map$2$2;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(displaySwitchLatencyTracker$start$1$invokeSuspend$$inlined$filter$2$2, this);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public DisplaySwitchLatencyTracker(Context context, PowerInteractor powerInteractor, ScreenTimeoutPolicyRepository screenTimeoutPolicyRepository, KeyguardInteractor keyguardInteractor, ActiveNotificationsInteractor activeNotificationsInteractor, CoroutineScope coroutineScope, DisplaySwitchLatencyLogger displaySwitchLatencyLogger, SystemClock systemClock, DeviceStateManager deviceStateManager, DisplaySwitchTrackingInteractor displaySwitchTrackingInteractor, LatencyTracker latencyTracker) {
        this.context = context;
        this.powerInteractor = powerInteractor;
        this.screenTimeoutPolicyRepository = screenTimeoutPolicyRepository;
        this.keyguardInteractor = keyguardInteractor;
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        this.scope = coroutineScope;
        this.displaySwitchLatencyLogger = displaySwitchLatencyLogger;
        this.systemClock = systemClock;
        this.deviceStateManager = deviceStateManager;
        this.displaySwitchInteractor = displaySwitchTrackingInteractor;
        this.latencyTracker = latencyTracker;
    }

    public static final void access$logDisplaySwitchEvent(DisplaySwitchLatencyTracker displaySwitchLatencyTracker, UpdatesChain updatesChain) {
        int i;
        displaySwitchLatencyTracker.getClass();
        DisplaySwitchUpdate lastSwitchingUpdate = updatesChain.getLastSwitchingUpdate();
        DisplaySwitchUpdate startIdleState = updatesChain.getStartIdleState();
        if (lastSwitchingUpdate == null || startIdleState == null) {
            return;
        }
        TrackingResult trackingResult = updatesChain.getWasCorrupted() ? TrackingResult.CORRUPTED : updatesChain.getTimedOut() ? TrackingResult.TIMED_OUT : TrackingResult.SUCCESS;
        DisplaySwitchLatencyEvent event = lastSwitchingUpdate.getEvent();
        if (event == null) {
            return;
        }
        int toState = displaySwitchLatencyTracker.getToState();
        Number numberValueOf = (!((WakefulnessModel) displaySwitchLatencyTracker.powerInteractor.getDetailedWakefulness().getValue()).isAsleep() || ((Boolean) displaySwitchLatencyTracker.keyguardInteractor.isAodAvailable().getValue()).booleanValue()) ? Long.valueOf(updatesChain.getFinalUpdate().getElapsedTime() - lastSwitchingUpdate.getElapsedTime()) : -1;
        if (Trace.isEnabled()) {
            Trace.instantForTrack(4096L, TAG, "toFoldableDeviceState=" + updatesChain.getFinalUpdate().getSwitchState().getNewDeviceState() + ", toState=" + toState);
        }
        DisplaySwitchLatencyLogger displaySwitchLatencyLogger = displaySwitchLatencyTracker.displaySwitchLatencyLogger;
        int iOrdinal = startIdleState.getSwitchState().getNewDeviceState().ordinal();
        int i2 = 4;
        int i3 = 0;
        int i4 = 2;
        if (iOrdinal == 0) {
            i = 0;
            i3 = 1;
        } else if (iOrdinal == 1) {
            i = 0;
            i3 = 2;
        } else if (iOrdinal == 2) {
            i = 0;
            i3 = 3;
        } else if (iOrdinal != 5) {
            i = 0;
        } else {
            i = 0;
            i3 = 4;
        }
        int iOrdinal2 = updatesChain.getFinalUpdate().getSwitchState().getNewDeviceState().ordinal();
        if (iOrdinal2 == 0) {
            i2 = 1;
        } else if (iOrdinal2 == 1) {
            i2 = 2;
        } else if (iOrdinal2 == 2) {
            i2 = 3;
        } else if (iOrdinal2 != 5) {
            i2 = i;
        }
        int iIntValue = numberValueOf.intValue();
        int iOrdinal3 = trackingResult.ordinal();
        if (iOrdinal3 == 0) {
            i4 = 1;
        } else if (iOrdinal3 != 1) {
            if (iOrdinal3 != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            i4 = 3;
        }
        displaySwitchLatencyLogger.log(DisplaySwitchLatencyEvent.copy$default(event, iIntValue, i3, 0, i2, toState, 0, i4, 0, 6291068));
    }

    public static final void access$startLatencyTracking(DisplaySwitchLatencyTracker displaySwitchLatencyTracker, DisplaySwitchState displaySwitchState) {
        displaySwitchLatencyTracker.getClass();
        if (displaySwitchState instanceof DisplaySwitchState.Switching) {
            DeviceStateRepository.DeviceState newDeviceState = ((DisplaySwitchState.Switching) displaySwitchState).getNewDeviceState();
            DeviceStateRepository.DeviceState deviceState = DeviceStateRepository.DeviceState.FOLDED;
            LatencyTracker latencyTracker = displaySwitchLatencyTracker.latencyTracker;
            if (newDeviceState != deviceState) {
                latencyTracker.onActionStart(13);
            } else {
                latencyTracker.onActionStart(34);
            }
        }
    }

    public static final DisplaySwitchUpdate access$toDisplaySwitchUpdate(DisplaySwitchLatencyTracker displaySwitchLatencyTracker, DisplaySwitchState displaySwitchState) {
        ((SystemClockImpl) displaySwitchLatencyTracker.systemClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        DisplaySwitchLatencyEvent displaySwitchLatencyEventCopy$default = null;
        if ((displaySwitchState instanceof DisplaySwitchState.Switching ? (DisplaySwitchState.Switching) displaySwitchState : null) != null) {
            displaySwitchLatencyEventCopy$default = DisplaySwitchLatencyEvent.copy$default(new DisplaySwitchLatencyEvent(-1, 0, 0, -1, -1, SetsKt__SetsKt.emptySet(), -1, 0, 0, -1, -1, SetsKt__SetsKt.emptySet(), -1, -1, -1, 0, -1, -1, -1, -1, -1, 0, 0), 0, 0, displaySwitchLatencyTracker.getFromState(), 0, 0, displaySwitchLatencyTracker.activeNotificationsInteractor.getAllNotificationsCountValue(), 0, ((Boolean) displaySwitchLatencyTracker.screenTimeoutPolicyRepository.getScreenTimeoutActive().getValue()).booleanValue() ? 1 : 2, 4186107);
        }
        return new DisplaySwitchUpdate(displaySwitchState, jElapsedRealtime, displaySwitchLatencyEventCopy$default);
    }

    private final int getFromState() {
        if (((WakefulnessModel) this.powerInteractor.getDetailedWakefulness().getValue()).isAsleep() && ((Boolean) this.keyguardInteractor.isAodAvailable().getValue()).booleanValue()) {
            return 1;
        }
        return (!((WakefulnessModel) this.powerInteractor.getDetailedWakefulness().getValue()).isAsleep() || ((Boolean) this.keyguardInteractor.isAodAvailable().getValue()).booleanValue()) ? 0 : 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getToState() {
        if (((WakefulnessModel) this.powerInteractor.getDetailedWakefulness().getValue()).isAsleep() && ((Boolean) this.keyguardInteractor.isAodAvailable().getValue()).booleanValue()) {
            return 1;
        }
        return (!((WakefulnessModel) this.powerInteractor.getDetailedWakefulness().getValue()).isAsleep() || ((Boolean) this.keyguardInteractor.isAodAvailable().getValue()).booleanValue()) ? 0 : 9;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.context.getResources();
        if (Utils.isDeviceFoldable(this.deviceStateManager)) {
            BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
        }
    }
}
