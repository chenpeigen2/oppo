package com.oplus.systemui.aod.zenmode;

import android.content.Context;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.Log;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.stealthmode.AodStealthModeManager;
import com.oplus.systemui.scene.OplusSceneModeObserver;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.Random;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ZenAodUtils {
    public static final ZenAodUtils INSTANCE = new ZenAodUtils();
    private static final String TAG = "ZenAodUtils";
    private static final String WAKE_REASON = "zenAodChange";
    public static boolean isZenAodSwitchOn;

    public static final int dip2pixel(Context context, float f) {
        if (context == null) {
            return 0;
        }
        float f2 = context.getResources().getDisplayMetrics().density;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("dip2pixel: scale = ", f2, "ZenAodUtils-->", "SystemUi--Aod");
        }
        return (int) ((f * f2) + 0.5f);
    }

    public static final int getNextPositionNum() {
        return new Random(System.currentTimeMillis()).nextInt(6);
    }

    public static final int getNextZenAodPosition(int i, Context context) {
        ZenAodData companion;
        int aodTopRegionOne = 0;
        if (context != null && (companion = ZenAodData.Companion.getInstance(context)) != null) {
            aodTopRegionOne = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? companion.getAodTopRegionOne() : companion.getAodTopRegionFive() : companion.getAodTopRegionFour() : companion.getAodTopRegionThree() : companion.getAodTopRegionTwo() : companion.getAodTopRegionOne() : companion.getAodTopRegionZero();
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("getNextFocusPosition: topPosition is ", aodTopRegionOne, i, ", position is ", "ZenAodUtils-->"));
        }
        return aodTopRegionOne;
    }

    public static final long getZenDuration(Context context) {
        if (context != null) {
            return Settings.Secure.getLongForUser(context.getContentResolver(), ZenAodConstants.SETTINGS_KEY_ZEN_DURATION, 0L, -2);
        }
        return 0L;
    }

    public static final long getZenStartTime(Context context) {
        if (context != null) {
            return Settings.Secure.getLongForUser(context.getContentResolver(), ZenAodConstants.SETTINGS_KEY_ZEN_START_TIME, 0L, -2);
        }
        return 0L;
    }

    public static final boolean isInZenMode(Context context) {
        if (context != null) {
            return OplusSceneModeObserver.Companion.getInstance(context).isInBrickMode;
        }
        return false;
    }

    public static final boolean isZenAodSwitchOn(Context context) {
        return isZenAodSwitchOn;
    }

    public static final void setZenAodSwitchOff(Context context) {
        if (context != null) {
            isZenAodSwitchOn = false;
            MultiUserContentHelper.Companion.setSecureIntValue(context, ZenAodConstants.SETTINGS_KEY_ZEN_AOD_SWITCH, 0);
        }
    }

    public static final void setZenAodSwitchState(Context context) {
        int i = 1;
        int i2 = 0;
        isZenAodSwitchOn = context != null && MultiUserContentHelper.Companion.getSecureIntValue(context, ZenAodConstants.SETTINGS_KEY_ZEN_AOD_SWITCH, 0) == 1;
        if (context != null) {
            ZenAodUtils$setZenAodSwitchState$2$1 zenAodUtils$setZenAodSwitchState$2$1 = new ZenAodUtils$setZenAodSwitchState$2$1(i2);
            zenAodUtils$setZenAodSwitchState$2$1.$it = context;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(zenAodUtils$setZenAodSwitchState$2$1);
        }
        if (context != null) {
            ZenAodUtils$setZenAodSwitchState$2$1 zenAodUtils$setZenAodSwitchState$2$12 = new ZenAodUtils$setZenAodSwitchState$2$1(i);
            zenAodUtils$setZenAodSwitchState$2$12.$it = context;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(zenAodUtils$setZenAodSwitchState$2$12);
        }
    }

    public static final boolean shouldShowZenAod(Context context) {
        if (!isZenAodSwitchOn(context)) {
            return false;
        }
        AodStealthModeManager.INSTANCE.getClass();
        return !AodStealthModeManager.isStealthSecurityModeEnable();
    }

    public static final void wakeUpDevices(Context context) {
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) (context != null ? context.getSystemService("power") : null)).newWakeLock(805306394, "ZenAodUtils:zenAodChange");
        wakeLockNewWakeLock.acquire(5000L);
        wakeLockNewWakeLock.release();
    }
}
