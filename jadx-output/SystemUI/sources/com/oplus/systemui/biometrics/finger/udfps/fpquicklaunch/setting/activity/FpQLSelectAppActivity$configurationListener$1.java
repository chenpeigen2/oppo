package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity;

import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLSelectAppActivity$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ FpQLSelectAppActivity this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        KgdLogUtil.i("FpQLSelectAppActivity", "onUiModeChanged");
        this.this$0.finish();
    }
}
