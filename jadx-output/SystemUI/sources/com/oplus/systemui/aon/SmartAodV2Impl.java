package com.oplus.systemui.aon;

import android.content.Context;
import android.os.RemoteException;
import com.aiunit.aon.AON.AONEventCallback;
import com.aiunit.aon.AON.SmartAodV2;
import com.aiunit.aon.common.AONUnit;
import com.aiunit.aon.utils.IAONService;
import com.aiunit.aon.utils.common.CVLog;
import com.oplus.channel.client.data.Action;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SmartAodV2Impl implements IFaceGaze {
    private final SmartAodV2 faceGaze;

    public SmartAodV2Impl(Context context) {
        this.faceGaze = new SmartAodV2(context);
    }

    @Override // com.oplus.systemui.aon.IFaceGaze
    public AONUnit getAonUnit() {
        return this.faceGaze;
    }

    @Override // com.oplus.systemui.aon.IFaceGaze
    public int getTargetEventType() {
        return 393231;
    }

    @Override // com.oplus.systemui.aon.IFaceGaze
    public int register(AONEventCallback aONEventCallback) {
        SmartAodV2 smartAodV2 = this.faceGaze;
        if (aONEventCallback == null) {
            smartAodV2.getClass();
            return 8193;
        }
        if (smartAodV2.service == null) {
            return 4099;
        }
        smartAodV2.mAONEventCallback = aONEventCallback;
        CVLog.i("SmartAodV2", "register");
        try {
            return smartAodV2.service.registerListener(smartAodV2.mAonListener, smartAodV2.getEngineType());
        } catch (RemoteException e) {
            e.printStackTrace();
            return 4100;
        }
    }

    @Override // com.oplus.systemui.aon.IFaceGaze
    public void setPhoneOrientation(int i) {
    }

    @Override // com.oplus.systemui.aon.IFaceGaze
    public final int start() {
        SmartAodV2 smartAodV2 = this.faceGaze;
        smartAodV2.getClass();
        CVLog.i("SmartAodV2", Action.LIFE_CIRCLE_VALUE_START);
        IAONService iAONService = smartAodV2.service;
        if (iAONService == null) {
            CVLog.w("SmartAodV2", "start failed: service is null");
            return 4099;
        }
        try {
            return iAONService.start(smartAodV2.getEngineType());
        } catch (Exception e) {
            e.printStackTrace();
            return 4100;
        }
    }

    @Override // com.oplus.systemui.aon.IFaceGaze
    public final int stop() {
        SmartAodV2 smartAodV2 = this.faceGaze;
        smartAodV2.getClass();
        CVLog.i("SmartAodV2", Action.LIFE_CIRCLE_VALUE_STOP);
        IAONService iAONService = smartAodV2.service;
        if (iAONService == null) {
            CVLog.w("SmartAodV2", "stop failed: service is null");
            return 4099;
        }
        try {
            return iAONService.stop(smartAodV2.getEngineType());
        } catch (Exception e) {
            e.printStackTrace();
            return 4100;
        }
    }

    @Override // com.oplus.systemui.aon.IFaceGaze
    public final int unRegister() {
        SmartAodV2 smartAodV2 = this.faceGaze;
        smartAodV2.getClass();
        CVLog.i("SmartAodV2", "unregister");
        IAONService iAONService = smartAodV2.service;
        if (iAONService == null) {
            CVLog.w("SmartAodV2", "unregister failed: service is null");
            return 4099;
        }
        try {
            return iAONService.unRegisterListener(smartAodV2.mAonListener, smartAodV2.getEngineType());
        } catch (Exception e) {
            e.printStackTrace();
            return 4100;
        }
    }
}
