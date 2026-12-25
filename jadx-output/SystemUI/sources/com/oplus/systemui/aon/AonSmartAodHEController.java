package com.oplus.systemui.aon;

import android.content.Context;
import android.os.RemoteException;
import com.aiunit.aon.AON.AONEventCallback;
import com.aiunit.aon.AON.SmartAodHE;
import com.aiunit.aon.common.AONUnit;
import com.aiunit.aon.utils.IAONService;
import com.aiunit.aon.utils.common.CVLog;
import com.oplus.channel.client.data.Action;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class AonSmartAodHEController extends BaseAonController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AonSmartAodHEController";
    private final SmartAodHE smartAodHE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AonSmartAodHEController(Context context) {
        super(context.getApplicationContext());
        this.smartAodHE = new SmartAodHE(context);
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public AONUnit getAonUnit() {
        return this.smartAodHE;
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public int getTargetEventType() {
        return 393229;
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public int register(AONEventCallback aONEventCallback) {
        SmartAodHE smartAodHE = this.smartAodHE;
        if (aONEventCallback == null) {
            smartAodHE.getClass();
            return 8193;
        }
        if (smartAodHE.service == null) {
            return 4099;
        }
        smartAodHE.mAONEventCallback = aONEventCallback;
        CVLog.i("SmartAodHE", "register");
        try {
            return smartAodHE.service.registerListener(smartAodHE.aonlistener, 393229);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 4100;
        }
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public final int start() {
        SmartAodHE smartAodHE = this.smartAodHE;
        smartAodHE.getClass();
        CVLog.i("SmartAodHE", Action.LIFE_CIRCLE_VALUE_START);
        IAONService iAONService = smartAodHE.service;
        if (iAONService == null) {
            return 4099;
        }
        try {
            return iAONService.start(393229);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 4100;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 4100;
        }
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public final int stop() {
        SmartAodHE smartAodHE = this.smartAodHE;
        smartAodHE.getClass();
        CVLog.i("SmartAodHE", Action.LIFE_CIRCLE_VALUE_STOP);
        IAONService iAONService = smartAodHE.service;
        if (iAONService == null) {
            return 4099;
        }
        try {
            return iAONService.stop(393229);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 4100;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 4100;
        }
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public final int unRegister() {
        SmartAodHE smartAodHE = this.smartAodHE;
        smartAodHE.getClass();
        CVLog.i("SmartAodHE", "unRegister");
        IAONService iAONService = smartAodHE.service;
        if (iAONService == null) {
            return 4099;
        }
        try {
            return iAONService.unRegisterListener(smartAodHE.aonlistener, 393229);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 4100;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 4100;
        }
    }
}
