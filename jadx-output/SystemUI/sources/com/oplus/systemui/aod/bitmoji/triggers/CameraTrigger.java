package com.oplus.systemui.aod.bitmoji.triggers;

import android.hardware.camera2.CameraManager;
import com.android.internal.util.IndentingPrintWriter;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CameraTrigger extends DelayTrigger {
    public AnonymousClass1 mCameraCallback;
    public CameraManager mCameraManager;
    public boolean mCameraOpenBack;

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void dumpDetail(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        super.dumpDetail(indentingPrintWriter, strArr);
        indentingPrintWriter.println("cameraOpenBack=" + this.mCameraOpenBack);
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String[] getCategories() {
        return new String[]{"camera"};
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String getCurrentCategory() {
        return "camera";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getMdmLabel() {
        return "camera";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public int getPriority() {
        return 3;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public String getTriggerId() {
        return "camera";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void init() {
        super.init();
        CameraTrigger$$ExternalSyntheticLambda0 cameraTrigger$$ExternalSyntheticLambda0 = new CameraTrigger$$ExternalSyntheticLambda0();
        cameraTrigger$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(cameraTrigger$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public final boolean isActiveInner() {
        return this.mCameraOpenBack;
    }
}
