package com.oplus.systemui.common.settings.hardwarenode;

import android.os.IBinder;
import android.os.ServiceManager;
import android.util.Log;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.keyguard.folder.OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ReflectionUtils;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class Charger {
    private static final String CHARGER_DEFAULT_NAME = "vendor.oplus.hardware.charger.ICharger/default";
    private static final String CHARGER_SERVICE_NAME = "vendor.oplus.hardware.charger.ICharger$Stub";
    public static final Companion Companion = new Companion();
    public static final String TAG = "Charger";
    private Object mService = getChargeService();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    private final Object getChargeService() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Class<?> cls = Class.forName(CHARGER_SERVICE_NAME);
            Method method = cls.getMethod("asInterface", IBinder.class);
            IBinder service = ServiceManager.getService(CHARGER_DEFAULT_NAME);
            if (service == null) {
                return null;
            }
            return method.invoke(cls, service);
        } catch (Exception e) {
            Log.w(TAG, "getChargeService failed", e);
            return null;
        }
    }

    public final int getPsyOtgOnline() {
        Object objMethodInvoke = ReflectionUtils.methodInvoke(this.mService, "getPsyOtgOnline", null, null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("getPsyOtgOnline: psyOtgOnline: ", objMethodInvoke, "Charger-->", "SystemUi--Common");
        }
        if (objMethodInvoke != null) {
            return ((Integer) objMethodInvoke).intValue();
        }
        return -1;
    }

    public final int getPsyOtgSwitch() {
        Object objMethodInvoke = ReflectionUtils.methodInvoke(this.mService, "getPsyOtgSwitch", null, null);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("getPsyOtgSwitch: psyOtgSwitch: ", objMethodInvoke, "Charger-->", "SystemUi--Common");
        }
        if (objMethodInvoke != null) {
            return ((Integer) objMethodInvoke).intValue();
        }
        return 0;
    }

    public final void setPsyOtgSwitch(String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("setPsyOtgSwitch data : ", str, "Charger-->", "SystemUi--Common");
        }
        ReflectionUtils.methodInvoke(this.mService, "setPsyOtgSwitch", new Class[]{String.class}, str);
    }
}
