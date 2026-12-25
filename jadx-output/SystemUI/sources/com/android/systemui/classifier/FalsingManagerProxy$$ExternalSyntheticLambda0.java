package com.android.systemui.classifier;

import android.provider.DeviceConfig;
import com.android.systemui.plugins.FalsingManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FalsingManagerProxy$$ExternalSyntheticLambda0 implements DeviceConfig.OnPropertiesChangedListener {
    public /* synthetic */ FalsingManagerProxy f$0;

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        FalsingManagerProxy falsingManagerProxy = this.f$0;
        if ("systemui".equals(properties.getNamespace())) {
            falsingManagerProxy.cleanupAndReattachListeners(falsingManagerProxy.mInternalFalsingManager, (FalsingManager) falsingManagerProxy.mBrightLineFalsingManagerProvider.get());
        }
    }
}
