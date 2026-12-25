package com.aiunit.aon.AON;

import android.content.Context;
import android.util.Log;
import com.aiunit.aon.common.AONUnit;
import com.aiunit.aon.utils.IAONEventListener;
import com.aiunit.aon.utils.core.FaceInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class SmartAodHE extends AONUnit {
    public final IAONEventListener aonlistener;
    public AONEventCallback mAONEventCallback;

    public SmartAodHE(Context context) {
        super(context);
        this.mAONEventCallback = null;
        this.aonlistener = new IAONEventListener.Stub() { // from class: com.aiunit.aon.AON.SmartAodHE.1
            @Override // com.aiunit.aon.utils.IAONEventListener
            public void onEvent(int i, int i2) {
                AnswerPhoneGesture$1$$ExternalSyntheticOutline0.m(i2, "event = ", "SmartAodHE");
                AONEventCallback aONEventCallback = SmartAodHE.this.mAONEventCallback;
                if (aONEventCallback != null) {
                    aONEventCallback.onAONEvent(i, i2);
                }
            }

            @Override // com.aiunit.aon.utils.IAONEventListener
            public void onEventParam(int i, int i2, FaceInfo faceInfo) {
                AnswerPhoneGesture$1$$ExternalSyntheticOutline0.m(i2, "[event = ", "SmartAodHE");
                AONEventCallback aONEventCallback = SmartAodHE.this.mAONEventCallback;
                if (aONEventCallback != null) {
                    aONEventCallback.onAONEvent(i, i2);
                    AONEventCallback aONEventCallback2 = SmartAodHE.this.mAONEventCallback;
                    faceInfo.getExtraData();
                    aONEventCallback2.getClass();
                    Log.d("AONEventCallback", "default : not process");
                }
            }
        };
    }

    @Override // com.aiunit.aon.common.AONUnit
    public int getEngineType() {
        return 393229;
    }
}
