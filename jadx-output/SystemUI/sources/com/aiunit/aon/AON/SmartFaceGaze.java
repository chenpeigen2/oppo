package com.aiunit.aon.AON;

import android.content.Context;
import com.aiunit.aon.common.AONUnit;
import com.aiunit.aon.utils.IAONEventListener;
import com.aiunit.aon.utils.core.FaceInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class SmartFaceGaze extends AONUnit {
    public int mOrientation;

    public SmartFaceGaze(Context context) {
        super(context);
        new IAONEventListener.Stub() { // from class: com.aiunit.aon.AON.SmartFaceGaze.1
            @Override // com.aiunit.aon.utils.IAONEventListener
            public void onEvent(int i, int i2) {
            }

            @Override // com.aiunit.aon.utils.IAONEventListener
            public void onEventParam(int i, int i2, FaceInfo faceInfo) {
                AnswerPhoneGesture$1$$ExternalSyntheticOutline0.m(i2, "[event = ", "SmartFaceGaze");
                if (i2 == 65540) {
                    SmartFaceGaze smartFaceGaze = SmartFaceGaze.this;
                    smartFaceGaze.getClass();
                    faceInfo.getmHeight();
                    faceInfo.getmWidth();
                    int i3 = smartFaceGaze.mOrientation;
                    if (i3 != 2 && i3 != 3 && i3 != 1) {
                        float f = faceInfo.getmPitch();
                        float f2 = faceInfo.getmYaw();
                        float f3 = faceInfo.getmRoll();
                        int i4 = smartFaceGaze.mOrientation;
                        if (i4 == 0) {
                            if (f > -10.0f && f < 25.0f && Math.abs(f2 + 5.0f) < 10.0f) {
                                Math.abs(f3 + 5.0f);
                            }
                        } else if (i4 == 2) {
                            if (f > -15.0f && f < 20.0f && f2 > -5.0f && f2 < 27.0f) {
                                Math.abs(f3);
                            }
                        } else if (i4 == 3) {
                            if (f > -20.0f && f < 15.0f && f2 > -32.0f && f2 < 2.0f) {
                                Math.abs(f3);
                            }
                        } else if (i4 == 1 && f > -25.0f && f < 10.0f && Math.abs(f2 + 1.0f) < 10.0f) {
                            Math.abs(f3);
                        }
                    }
                }
                SmartFaceGaze.this.getClass();
            }
        };
    }

    @Override // com.aiunit.aon.common.AONUnit
    public int getEngineType() {
        return 393223;
    }

    public void setPhoneOrientation(int i) {
        this.mOrientation = i;
    }
}
