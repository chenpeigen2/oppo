package com.android.systemui.doze;

import com.android.systemui.doze.DozeMachine;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DozeBrightnessHostForwarder extends DozeMachine.Service.Delegate {
    public DozeHost mHost;

    @Override // com.android.systemui.doze.DozeMachine.Service.Delegate, com.android.systemui.doze.DozeMachine.Service
    public void setDozeScreenBrightness(float f) {
        super.setDozeScreenBrightness(f);
        this.mHost.setDozeScreenBrightness(f);
    }
}
