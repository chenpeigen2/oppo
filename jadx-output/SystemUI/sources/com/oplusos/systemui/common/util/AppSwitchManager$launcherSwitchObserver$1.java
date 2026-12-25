package com.oplusos.systemui.common.util;

import android.util.Log;
import com.oplus.app.OplusAppEnterInfo;
import com.oplus.app.OplusAppExitInfo;
import com.oplus.app.OplusAppSwitchManager;
import com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl;
import com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl$$ExternalSyntheticLambda1;
import com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl$$ExternalSyntheticLambda4;
import com.oplusos.systemui.common.util.AppSwitchManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AppSwitchManager$launcherSwitchObserver$1 implements OplusAppSwitchManager.OnAppSwitchObserver {
    public final void onActivityEnter(OplusAppEnterInfo oplusAppEnterInfo) {
        String str;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardOplusAppSwitchManager-->".concat("onActivityEnter , oplusAppEnterInfo : " + oplusAppEnterInfo));
        }
        AppSwitchManager appSwitchManager = AppSwitchManager.INSTANCE;
        if (oplusAppEnterInfo == null || (str = oplusAppEnterInfo.targetName) == null) {
            str = "";
        }
        AppSwitchManager.curTopActivityName = str;
        AppSwitchManager appSwitchManager2 = AppSwitchManager.INSTANCE;
        AppSwitchManager.isInLauncher = "com.android.launcher.Launcher".equals(appSwitchManager2.getCurTopActivityName()) || "com.android.launcher.powersave.SuperPowerSaveModeLauncher".equals(appSwitchManager2.getCurTopActivityName());
    }

    public final void onActivityExit(OplusAppExitInfo oplusAppExitInfo) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardOplusAppSwitchManager-->".concat("onActivityExit , oplusAppExitInfo : " + oplusAppExitInfo));
        }
        AppSwitchManager.curTopActivityName = "";
        if (oplusAppExitInfo == null) {
            return;
        }
        String str = oplusAppExitInfo.targetName;
        if ("com.android.launcher.Launcher".equals(str) || "com.android.launcher.powersave.SuperPowerSaveModeLauncher".equals(str)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardOplusAppSwitchManager-->launcher exit");
            }
            AppSwitchManager.isInLauncher = false;
            ArrayList arrayList = AppSwitchManager.launcherExitObservers;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ChargingAnimationImpl chargingAnimationImpl = ((ChargingAnimationImpl$$ExternalSyntheticLambda1) ((AppSwitchManager.LauncherExitObserver) obj)).f$0;
                ChargingAnimationImpl.AnonymousClass4 anonymousClass4 = chargingAnimationImpl.mHandler;
                ChargingAnimationImpl$$ExternalSyntheticLambda4 chargingAnimationImpl$$ExternalSyntheticLambda4 = new ChargingAnimationImpl$$ExternalSyntheticLambda4(0);
                chargingAnimationImpl$$ExternalSyntheticLambda4.f$0 = chargingAnimationImpl;
                VarHandle.storeStoreFence();
                anonymousClass4.post(chargingAnimationImpl$$ExternalSyntheticLambda4);
            }
        }
    }

    public final void onAppEnter(OplusAppEnterInfo oplusAppEnterInfo) {
    }

    public final void onAppExit(OplusAppExitInfo oplusAppExitInfo) {
    }
}
