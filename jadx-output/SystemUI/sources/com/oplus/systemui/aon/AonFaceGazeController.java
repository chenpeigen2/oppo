package com.oplus.systemui.aon;

import android.content.Context;
import com.aiunit.aon.AON.AONEventCallback;
import com.aiunit.aon.common.AONUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class AonFaceGazeController extends BaseAonController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AonFaceGazeController";
    private final IFaceGaze faceGaze;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AonFaceGazeController(Context context) {
        super(context.getApplicationContext());
        this.faceGaze = IFaceGaze.Companion.createFaceGaze(context);
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public AONUnit getAonUnit() {
        return this.faceGaze.getAonUnit();
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public int getTargetEventType() {
        return this.faceGaze.getTargetEventType();
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public int register(AONEventCallback aONEventCallback) {
        return this.faceGaze.register(aONEventCallback);
    }

    public void setPhoneOrientation(int i) {
        if (i == -1 || i == 0) {
            this.faceGaze.setPhoneOrientation(0);
            return;
        }
        if (i == 1) {
            this.faceGaze.setPhoneOrientation(2);
        } else if (i == 2) {
            this.faceGaze.setPhoneOrientation(1);
        } else {
            if (i != 3) {
                return;
            }
            this.faceGaze.setPhoneOrientation(3);
        }
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public final int start() {
        return this.faceGaze.start();
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public final int stop() {
        return this.faceGaze.stop();
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public final int unRegister() {
        return this.faceGaze.unRegister();
    }
}
