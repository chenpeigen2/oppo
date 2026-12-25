package com.android.wm.shell.pip.phone;

import android.provider.DeviceConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipTouchHandler$$ExternalSyntheticLambda8 implements DeviceConfig.OnPropertiesChangedListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipTouchHandler f$0;

    public /* synthetic */ PipTouchHandler$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        int i = this.$r8$classId;
        PipTouchHandler pipTouchHandler = this.f$0;
        switch (i) {
            case 0:
                pipTouchHandler.lambda$onInit$1(properties);
                break;
            default:
                pipTouchHandler.lambda$onInit$2(properties);
                break;
        }
    }
}
