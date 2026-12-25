package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.PowerManager;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.power.EnhancedEstimates;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AospPolicyModule {
    public static BatteryController provideBatteryController(Context context, EnhancedEstimates enhancedEstimates, PowerManager powerManager, BroadcastDispatcher broadcastDispatcher, DemoModeController demoModeController, DumpManager dumpManager, BatteryControllerLogger batteryControllerLogger, Handler handler, Handler handler2) {
        Intent intentRegisterReceiver;
        BatteryControllerImpl batteryControllerImpl = new BatteryControllerImpl(context, enhancedEstimates, powerManager, broadcastDispatcher, demoModeController, dumpManager, batteryControllerLogger, handler, handler2);
        batteryControllerImpl.mLogger.logBatteryControllerInit(batteryControllerImpl, batteryControllerImpl.mHasReceivedBattery);
        batteryControllerImpl.registerReceiver$3();
        batteryControllerImpl.mBatteryControllerExt.registerFastChargingBroadcastReceiver(batteryControllerImpl, batteryControllerImpl.mContext);
        if (!batteryControllerImpl.mHasReceivedBattery && (intentRegisterReceiver = batteryControllerImpl.mContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null && !batteryControllerImpl.mHasReceivedBattery) {
            batteryControllerImpl.onReceive(batteryControllerImpl.mContext, intentRegisterReceiver);
        }
        batteryControllerImpl.mDemoModeController.addCallback((DemoMode) batteryControllerImpl);
        batteryControllerImpl.mDumpManager.registerDumpable("BatteryController", batteryControllerImpl);
        batteryControllerImpl.updatePowerSave();
        if (batteryControllerImpl.mFetchingEstimate) {
            return batteryControllerImpl;
        }
        batteryControllerImpl.mFetchingEstimate = true;
        Handler handler3 = batteryControllerImpl.mBgHandler;
        BatteryControllerImpl$$ExternalSyntheticLambda0 batteryControllerImpl$$ExternalSyntheticLambda0 = new BatteryControllerImpl$$ExternalSyntheticLambda0(0);
        batteryControllerImpl$$ExternalSyntheticLambda0.f$0 = batteryControllerImpl;
        VarHandle.storeStoreFence();
        handler3.post(batteryControllerImpl$$ExternalSyntheticLambda0);
        return batteryControllerImpl;
    }
}
