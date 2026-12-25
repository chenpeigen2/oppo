package com.vfxvulkan.chargingeffects;

import android.os.Trace;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ChargingEngine {
    private static final String TAG = "VFXPTSChargingEngine";
    private static IChargingEngineControl chargingEngineControl;

    static {
        System.loadLibrary("ChargingEffectsEngine");
        chargingEngineControl = null;
    }

    public ChargingEngine() {
        chargingEngineControl = null;
        Log.d(TAG, "ChargingEngine Created");
    }

    public static void addEngineControlListener(IChargingEngineControl iChargingEngineControl) {
        chargingEngineControl = iChargingEngineControl;
        Log.d(TAG, "----addEngineControlListener");
    }

    public static void onExitAnimationFinished() {
    }

    public static void onFlashAnimationFinished() {
        if (chargingEngineControl == null) {
            Log.d(TAG, "onFlashAnimationFinished: chargingEngineControl is null");
        } else {
            Log.d(TAG, "FlashAnimationFinishedCallBack being executed");
            chargingEngineControl.onFlashAnimationFinishedCallBack();
        }
    }

    public static void onStartToShow() {
        Trace.beginSection("FirstFrame");
        IChargingEngineControl iChargingEngineControl = chargingEngineControl;
        if (iChargingEngineControl != null) {
            iChargingEngineControl.onStartToShow();
        } else {
            Log.d(TAG, "onStartToShow: chargingEngineControl is null");
        }
        Trace.endSection();
    }

    public static void removeEngineControlListener() {
        chargingEngineControl = null;
        Log.d(TAG, "----removeEngineControlListener-----");
    }
}
