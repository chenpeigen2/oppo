package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch;

import android.content.Context;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchData;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.FpQLSetting;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.RomUpdateUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQuickLaunchHelper {
    public static final Companion Companion = new Companion();
    private static OplusQuickLaunchHelper sInstance;
    private final Context context;
    private final FingerSwitchHelper.FingerSwitchChangeCallback mFingerSwitchChangeCallback;
    private final KeyguardUpdateMonitorCallback mUpdateMonitorCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusQuickLaunchHelper getInstance(Context context) {
            OplusQuickLaunchHelper oplusQuickLaunchHelper;
            OplusQuickLaunchHelper oplusQuickLaunchHelper2 = OplusQuickLaunchHelper.sInstance;
            if (oplusQuickLaunchHelper2 != null) {
                return oplusQuickLaunchHelper2;
            }
            synchronized (OplusQuickLaunchHelper.class) {
                oplusQuickLaunchHelper = OplusQuickLaunchHelper.sInstance;
                if (oplusQuickLaunchHelper == null) {
                    oplusQuickLaunchHelper = new OplusQuickLaunchHelper(context);
                    OplusQuickLaunchHelper.sInstance = oplusQuickLaunchHelper;
                }
            }
            return oplusQuickLaunchHelper;
        }
    }

    public OplusQuickLaunchHelper(Context context) {
        this.context = context;
        OplusQuickLaunchHelper$mFingerSwitchChangeCallback$1 oplusQuickLaunchHelper$mFingerSwitchChangeCallback$1 = new OplusQuickLaunchHelper$mFingerSwitchChangeCallback$1();
        oplusQuickLaunchHelper$mFingerSwitchChangeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFingerSwitchChangeCallback = oplusQuickLaunchHelper$mFingerSwitchChangeCallback$1;
        OplusQuickLaunchHelper$mUpdateMonitorCallback$1 oplusQuickLaunchHelper$mUpdateMonitorCallback$1 = new OplusQuickLaunchHelper$mUpdateMonitorCallback$1();
        oplusQuickLaunchHelper$mUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateMonitorCallback = oplusQuickLaunchHelper$mUpdateMonitorCallback$1;
    }

    public static final OplusQuickLaunchHelper getInstance(Context context) {
        return Companion.getInstance(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFpQuickLaunchEnable(boolean z) {
        FpQLSetting fpQLSetting = FpQLSetting.getInstance(this.context);
        Context context = this.context;
        fpQLSetting.getClass();
        FpQLSetting.setFpQuickLaunchEnable(context, z);
    }

    public String getQuickLaunchData(int i) {
        return i != 0 ? i != 1 ? "" : QuickLaunchData.KGD_QUICK_LAUNCH_CONFIG_NAME : QuickLaunchData.KGD_QUICK_LAUNCH_CONFIG_KEY;
    }

    public void initialize(KeyguardUpdateMonitor keyguardUpdateMonitor) {
        keyguardUpdateMonitor.registerCallback(this.mUpdateMonitorCallback);
        FingerSwitchHelper.Companion.getInstance(this.context).addCallback(this.mFingerSwitchChangeCallback);
    }

    public void loadLocalXml(Context context) {
        RomUpdateUtils.loadLocalXml(context);
    }

    public final void qlmDismissQuickLaunchTips() {
        QuickLaunchManager.Companion.getInstance(this.context).getClass();
        QuickLaunchManager.dismissQuickLaunchTips();
    }

    public final void qlmRegisterInputEvent() {
        QuickLaunchManager.Companion.getInstance(this.context).registerInputEvent();
    }

    public final void qlmUnregisterInputEvent() {
        QuickLaunchManager.Companion.getInstance(this.context).unregisterInputEvent(true);
    }

    public final void qlmUnregisterInputEventDelayed() {
        QuickLaunchManager.Companion.getInstance(this.context).unregisterInputEventDelayed();
    }
}
