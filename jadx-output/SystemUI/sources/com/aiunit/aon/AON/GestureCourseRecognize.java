package com.aiunit.aon.AON;

import android.content.Context;
import android.os.RemoteException;
import com.aiunit.aon.common.AONUnit;
import com.aiunit.aon.utils.IAONEventListener;
import com.aiunit.aon.utils.core.FaceInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class GestureCourseRecognize extends AONUnit {
    public GestureCourseRecognize(Context context) {
        super(context);
        new IAONEventListener.Stub() { // from class: com.aiunit.aon.AON.GestureCourseRecognize.1
            @Override // com.aiunit.aon.utils.IAONEventListener
            public void onEvent(int i, int i2) {
                AnswerPhoneGesture$1$$ExternalSyntheticOutline0.m(i2, "event=", "GestureCourseRecognize");
                GestureCourseRecognize.this.getClass();
            }

            @Override // com.aiunit.aon.utils.IAONEventListener
            public void onEventParam(int i, int i2, FaceInfo faceInfo) {
                AnswerPhoneGesture$1$$ExternalSyntheticOutline0.m(i2, "[event=", "GestureCourseRecognize");
                GestureCourseRecognize.this.getClass();
            }
        };
    }

    @Override // com.aiunit.aon.common.AONUnit
    public int getEngineType() {
        return 393222;
    }

    public void setGestureCourseStateOuter(int i) {
        try {
            this.service.setGestureCourseState(i);
        } catch (RemoteException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
