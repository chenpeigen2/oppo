package com.oplus.keyguard.utils;

import android.os.ServiceManager;
import android.util.Log;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.oplus.vrr.IOPlusRefreshRate;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusAdfrRefreshRateController {
    private static final String TAG = "OplusAdfrRefreshRateController";
    private static final String VRR_SERVICE_NAME = "oplus_vrr_service";
    public static int curState;
    private static IOPlusRefreshRate vrrService;
    public static final OplusAdfrRefreshRateController INSTANCE = new OplusAdfrRefreshRateController();
    private static final Object lock = new Object();

    private final IOPlusRefreshRate getVrrService() {
        if (vrrService == null) {
            vrrService = IOPlusRefreshRate.Stub.asInterface(ServiceManager.getService(VRR_SERVICE_NAME));
        }
        return vrrService;
    }

    public static void setAdfrOtiPwState(int i, String str) {
        Object objM10817constructorimpl;
        synchronized (lock) {
            try {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusAdfrRefreshRateController-->".concat("setAdfrOtiPwState cur=" + curState + " write=" + i + " reson=" + str));
                }
                if (curState != i) {
                    OplusAdfrRefreshRateController oplusAdfrRefreshRateController = INSTANCE;
                    try {
                        curState = i;
                        IOPlusRefreshRate vrrService2 = oplusAdfrRefreshRateController.getVrrService();
                        if (vrrService2 != null) {
                            vrrService2.notifyDisableAdfrOtiPwStatus(i | 5120);
                        }
                    } catch (Throwable th) {
                        objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                    }
                    if (oplusAdfrRefreshRateController.getVrrService() == null) {
                        KgdLogUtil.e(TAG, "setAdfrOtiPwState vrrService is null");
                        return;
                    }
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                    Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                    if (thM10818exceptionOrNullimpl != null) {
                        KgdLogUtil.e(TAG, "setAdfrOtiPwState err=" + thM10818exceptionOrNullimpl.getMessage());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void disableAdfrOtiPw(String str) {
        setAdfrOtiPwState(1, str);
    }

    public final void enableAdfrOtiPw(String str) {
        setAdfrOtiPwState(0, str);
    }

    public final void notifyPanoramicAodMode(boolean z) {
        Object objM10817constructorimpl;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("notifyPanoramicAodMode enable = ", "OplusAdfrRefreshRateController-->", "SystemUi--Keyguard", z);
        }
        try {
            IOPlusRefreshRate vrrService2 = getVrrService();
            if (vrrService2 != null) {
                vrrService2.notifyPanoramicAODMode(z);
            }
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (getVrrService() == null) {
            KgdLogUtil.e(TAG, "setAdfrOtiPwState vrrService is null");
            return;
        }
        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("notifyPanoramicAodMode Error =", thM10818exceptionOrNullimpl.getMessage(), TAG);
        }
    }
}
