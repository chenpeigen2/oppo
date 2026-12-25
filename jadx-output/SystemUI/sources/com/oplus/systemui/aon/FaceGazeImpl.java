package com.oplus.systemui.aon;

import android.content.Context;
import com.aiunit.aon.AON.AONEventCallback;
import com.aiunit.aon.AON.FaceGaze;
import com.aiunit.aon.common.AONUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FaceGazeImpl implements IFaceGaze {
    private final FaceGaze faceGaze;

    public FaceGazeImpl(Context context) {
        this.faceGaze = new FaceGaze(context);
    }

    @Override // com.oplus.systemui.aon.IFaceGaze
    public AONUnit getAonUnit() {
        return this.faceGaze;
    }

    @Override // com.oplus.systemui.aon.IFaceGaze
    public int getTargetEventType() {
        return 393217;
    }

    @Override // com.oplus.systemui.aon.IFaceGaze
    public int register(AONEventCallback aONEventCallback) {
        return this.faceGaze.registerGaze(aONEventCallback);
    }

    @Override // com.oplus.systemui.aon.IFaceGaze
    public void setPhoneOrientation(int i) {
        this.faceGaze.setPhoneOrientation(i);
    }

    @Override // com.oplus.systemui.aon.IFaceGaze
    public final int start() {
        return this.faceGaze.start();
    }

    @Override // com.oplus.systemui.aon.IFaceGaze
    public final int stop() {
        return this.faceGaze.stop();
    }

    @Override // com.oplus.systemui.aon.IFaceGaze
    public final int unRegister() {
        return this.faceGaze.unRegisterGaze();
    }
}
