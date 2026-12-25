package com.android.systemui.unfold;

import android.util.StatsEvent;
import android.util.StatsLog;
import com.android.systemui.unfold.DisplaySwitchLatencyTracker;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DisplaySwitchLatencyLogger {
    public final void log(DisplaySwitchLatencyTracker.DisplaySwitchLatencyEvent displaySwitchLatencyEvent) {
        int latencyMs = displaySwitchLatencyEvent.getLatencyMs();
        int fromFoldableDeviceState = displaySwitchLatencyEvent.getFromFoldableDeviceState();
        int fromState = displaySwitchLatencyEvent.getFromState();
        int fromFocusedAppUid = displaySwitchLatencyEvent.getFromFocusedAppUid();
        int fromPipAppUid = displaySwitchLatencyEvent.getFromPipAppUid();
        int[] intArray = CollectionsKt___CollectionsKt.toIntArray(displaySwitchLatencyEvent.getFromVisibleAppsUid());
        int fromDensityDpi = displaySwitchLatencyEvent.getFromDensityDpi();
        int toState = displaySwitchLatencyEvent.getToState();
        int toFoldableDeviceState = displaySwitchLatencyEvent.getToFoldableDeviceState();
        int toFocusedAppUid = displaySwitchLatencyEvent.getToFocusedAppUid();
        int toPipAppUid = displaySwitchLatencyEvent.getToPipAppUid();
        int[] intArray2 = CollectionsKt___CollectionsKt.toIntArray(displaySwitchLatencyEvent.getToVisibleAppsUid());
        int toDensityDpi = displaySwitchLatencyEvent.getToDensityDpi();
        int notificationCount = displaySwitchLatencyEvent.getNotificationCount();
        int externalDisplayCount = displaySwitchLatencyEvent.getExternalDisplayCount();
        int throttlingLevel = displaySwitchLatencyEvent.getThrottlingLevel();
        int vskinTemperatureC = displaySwitchLatencyEvent.getVskinTemperatureC();
        int hallSensorToFirstHingeAngleChangeMs = displaySwitchLatencyEvent.getHallSensorToFirstHingeAngleChangeMs();
        int hallSensorToDeviceStateChangeMs = displaySwitchLatencyEvent.getHallSensorToDeviceStateChangeMs();
        int onScreenTurningOnToOnDrawnMs = displaySwitchLatencyEvent.getOnScreenTurningOnToOnDrawnMs();
        int onDrawnToOnScreenTurnedOnMs = displaySwitchLatencyEvent.getOnDrawnToOnScreenTurnedOnMs();
        int trackingResult = displaySwitchLatencyEvent.getTrackingResult();
        int screenWakelockStatus = displaySwitchLatencyEvent.getScreenWakelockStatus();
        StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
        builderNewBuilder.setAtomId(753);
        builderNewBuilder.writeInt(latencyMs);
        builderNewBuilder.writeInt(fromFoldableDeviceState);
        builderNewBuilder.writeInt(fromState);
        builderNewBuilder.writeInt(fromFocusedAppUid);
        builderNewBuilder.addBooleanAnnotation((byte) 1, true);
        builderNewBuilder.writeInt(fromPipAppUid);
        builderNewBuilder.addBooleanAnnotation((byte) 1, true);
        builderNewBuilder.writeIntArray(intArray == null ? new int[0] : intArray);
        builderNewBuilder.addBooleanAnnotation((byte) 1, true);
        builderNewBuilder.writeInt(fromDensityDpi);
        builderNewBuilder.writeInt(toState);
        builderNewBuilder.writeInt(toFoldableDeviceState);
        builderNewBuilder.writeInt(toFocusedAppUid);
        builderNewBuilder.addBooleanAnnotation((byte) 1, true);
        builderNewBuilder.writeInt(toPipAppUid);
        builderNewBuilder.addBooleanAnnotation((byte) 1, true);
        builderNewBuilder.writeIntArray(intArray2 == null ? new int[0] : intArray2);
        builderNewBuilder.addBooleanAnnotation((byte) 1, true);
        builderNewBuilder.writeInt(toDensityDpi);
        builderNewBuilder.writeInt(notificationCount);
        builderNewBuilder.writeInt(externalDisplayCount);
        builderNewBuilder.writeInt(throttlingLevel);
        builderNewBuilder.writeInt(vskinTemperatureC);
        builderNewBuilder.writeInt(hallSensorToFirstHingeAngleChangeMs);
        builderNewBuilder.writeInt(hallSensorToDeviceStateChangeMs);
        builderNewBuilder.writeInt(onScreenTurningOnToOnDrawnMs);
        builderNewBuilder.writeInt(onDrawnToOnScreenTurnedOnMs);
        builderNewBuilder.writeInt(trackingResult);
        builderNewBuilder.writeInt(screenWakelockStatus);
        builderNewBuilder.usePooledBuffer();
        StatsLog.write(builderNewBuilder.build());
    }
}
