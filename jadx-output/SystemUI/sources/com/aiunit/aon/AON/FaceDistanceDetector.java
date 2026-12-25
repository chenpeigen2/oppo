package com.aiunit.aon.AON;

import android.content.Context;
import com.aiunit.aon.common.AONUnit;
import com.aiunit.aon.utils.IAONEventListener;
import com.aiunit.aon.utils.core.FaceInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class FaceDistanceDetector extends AONUnit {
    public FaceDistanceDetector(Context context) {
        super(context);
        new IAONEventListener.Stub() { // from class: com.aiunit.aon.AON.FaceDistanceDetector.1
            @Override // com.aiunit.aon.utils.IAONEventListener
            public void onEvent(int i, int i2) {
                AnswerPhoneGesture$1$$ExternalSyntheticOutline0.m(i2, "event=", "FaceDistanceDetector");
                FaceDistanceDetector.this.getClass();
            }

            @Override // com.aiunit.aon.utils.IAONEventListener
            public void onEventParam(int i, int i2, FaceInfo faceInfo) {
                AnswerPhoneGesture$1$$ExternalSyntheticOutline0.m(i2, "[event=", "FaceDistanceDetector");
                FaceDistanceDetector.this.getClass();
            }
        };
    }

    @Override // com.aiunit.aon.common.AONUnit
    public int getEngineType() {
        return 393228;
    }
}
