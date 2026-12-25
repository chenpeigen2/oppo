package com.oplus.splitscreen.observer;

import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import android.util.Log;
import com.android.internal.util.ArrayUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DisplayFoldObserver {
    public static volatile DisplayFoldObserver sInstance;
    public boolean mDisplayFolded;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class FoldStateListener implements DeviceStateManager.DeviceStateCallback {
        public Boolean lastResult;
        public DisplayFoldObserver$$ExternalSyntheticLambda0 mDelegate;
        public int[] mFoldedDeviceStates;

        public final void onDeviceStateChanged(DeviceState deviceState) {
            Log.d("DisplayFoldObserver", "onStateChanged: state = " + deviceState);
            if (deviceState == null) {
                return;
            }
            boolean zContains = ArrayUtils.contains(this.mFoldedDeviceStates, deviceState.getIdentifier());
            Boolean bool = this.lastResult;
            if (bool == null || !bool.equals(Boolean.valueOf(zContains))) {
                this.lastResult = Boolean.valueOf(zContains);
                this.mDelegate.accept(Boolean.valueOf(zContains));
            }
        }
    }

    public static DisplayFoldObserver getInstance() {
        if (sInstance == null) {
            synchronized (DisplayFoldObserver.class) {
                try {
                    if (sInstance == null) {
                        DisplayFoldObserver displayFoldObserver = new DisplayFoldObserver();
                        displayFoldObserver.mDisplayFolded = false;
                        sInstance = displayFoldObserver;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }
}
