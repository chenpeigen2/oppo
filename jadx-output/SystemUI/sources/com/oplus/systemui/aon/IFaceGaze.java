package com.oplus.systemui.aon;

import android.content.Context;
import com.aiunit.aon.AON.AONEventCallback;
import com.aiunit.aon.common.AONUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IFaceGaze {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final IFaceGaze createFaceGaze(Context context) {
            return new FaceGazeImpl(context);
        }

        public final IFaceGaze createSmartAodV2(Context context) {
            return new SmartAodV2Impl(context);
        }
    }

    AONUnit getAonUnit();

    int getTargetEventType();

    int register(AONEventCallback aONEventCallback);

    void setPhoneOrientation(int i);

    int start();

    int stop();

    int unRegister();
}
