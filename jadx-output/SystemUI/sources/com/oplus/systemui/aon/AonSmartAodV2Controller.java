package com.oplus.systemui.aon;

import android.content.Context;
import com.aiunit.aon.AON.AONEventCallback;
import com.aiunit.aon.common.AONUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class AonSmartAodV2Controller extends BaseAonController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AonSmartAodV2Controller";
    private final IFaceGaze smartAodV2;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AonSmartAodV2Controller(Context context) {
        super(context.getApplicationContext());
        this.smartAodV2 = IFaceGaze.Companion.createSmartAodV2(context);
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public AONUnit getAonUnit() {
        return this.smartAodV2.getAonUnit();
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public int getTargetEventType() {
        return this.smartAodV2.getTargetEventType();
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public int register(AONEventCallback aONEventCallback) {
        return this.smartAodV2.register(aONEventCallback);
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public final int start() {
        return this.smartAodV2.start();
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public final int stop() {
        return this.smartAodV2.stop();
    }

    @Override // com.oplus.systemui.aon.BaseAonController
    public final int unRegister() {
        return this.smartAodV2.unRegister();
    }
}
