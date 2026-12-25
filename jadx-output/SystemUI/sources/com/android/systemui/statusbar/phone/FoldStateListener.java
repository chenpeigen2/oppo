package com.android.systemui.statusbar.phone;

import android.R;
import android.content.Context;
import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FoldStateListener implements DeviceStateManager.DeviceStateCallback {
    private final int[] foldedDeviceStates;
    private final int[] goToSleepDeviceStates;
    private final OnFoldStateChangeListener listener;
    private Boolean wasFolded;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnFoldStateChangeListener {
        void onFoldStateChanged(boolean z);
    }

    public FoldStateListener(Context context, OnFoldStateChangeListener onFoldStateChangeListener) {
        this.listener = onFoldStateChangeListener;
        this.foldedDeviceStates = context.getResources().getIntArray(R.array.config_longPressVibePattern);
        this.goToSleepDeviceStates = context.getResources().getIntArray(R.array.config_displayWhiteBalanceDisplaySteps);
    }

    public void onDeviceStateChanged(DeviceState deviceState) {
        boolean zHasProperty = deviceState.hasProperty(11);
        boolean zHasProperty2 = deviceState.hasProperty(13);
        if (Intrinsics.areEqual(this.wasFolded, Boolean.valueOf(zHasProperty))) {
            return;
        }
        this.wasFolded = Boolean.valueOf(zHasProperty);
        this.listener.onFoldStateChanged(zHasProperty2);
    }
}
