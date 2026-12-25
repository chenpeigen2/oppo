package com.aiunit.aon.AON;

import android.content.Context;
import android.os.RemoteException;
import com.aiunit.aon.common.AONUnit;
import com.aiunit.aon.utils.IAONEventListener;
import com.aiunit.aon.utils.IAONService;
import com.aiunit.aon.utils.common.CVLog;
import com.oplus.channel.client.data.Action;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class FaceGaze extends AONUnit {
    public final IAONEventListener aonlistener;
    public AONEventCallback mAONEventCallback;
    public int mOrientation;

    public FaceGaze(Context context) {
        super(context);
        this.mAONEventCallback = null;
        this.aonlistener = new IAONEventListener.Stub() { // from class: com.aiunit.aon.AON.FaceGaze.1
            @Override // com.aiunit.aon.utils.IAONEventListener
            public void onEvent(int i, int i2) {
            }

            /* JADX WARN: Removed duplicated region for block: B:62:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x00d4  */
            @Override // com.aiunit.aon.utils.IAONEventListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onEventParam(int r10, int r11, com.aiunit.aon.utils.core.FaceInfo r12) {
                /*
                    Method dump skipped, instructions count: 248
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.aiunit.aon.AON.FaceGaze.AnonymousClass1.onEventParam(int, int, com.aiunit.aon.utils.core.FaceInfo):void");
            }
        };
    }

    @Override // com.aiunit.aon.common.AONUnit
    public int getEngineType() {
        return 393217;
    }

    public final int registerGaze(AONEventCallback aONEventCallback) {
        if (aONEventCallback == null) {
            return 8193;
        }
        if (this.service == null) {
            return 4099;
        }
        this.mAONEventCallback = aONEventCallback;
        CVLog.i("FaceGaze", "register");
        try {
            return this.service.registerListener(this.aonlistener, 393217);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 4100;
        }
    }

    public void setPhoneOrientation(int i) {
        this.mOrientation = i;
    }

    public final int start() {
        CVLog.i("FaceGaze", Action.LIFE_CIRCLE_VALUE_START);
        IAONService iAONService = this.service;
        if (iAONService == null) {
            return 4099;
        }
        try {
            return iAONService.start(393217);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 4100;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 4100;
        }
    }

    public final int stop() {
        CVLog.i("FaceGaze", Action.LIFE_CIRCLE_VALUE_STOP);
        IAONService iAONService = this.service;
        if (iAONService == null) {
            return 4099;
        }
        try {
            return iAONService.stop(393217);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 4100;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 4100;
        }
    }

    public final int unRegisterGaze() {
        CVLog.i("FaceGaze", "unRegister");
        IAONService iAONService = this.service;
        if (iAONService == null) {
            return 4099;
        }
        try {
            return iAONService.unRegisterListener(this.aonlistener, 393217);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 4100;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 4100;
        }
    }
}
