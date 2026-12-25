package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.plugins.ActivityStarter;
import com.oplus.systemui.keyguard.data.quickaffordance.utils.AffordanceUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusShopeePayScanQuickAffordanceConfig$launchCallback$1 implements ActivityStarter.Callback {
    public /* synthetic */ OplusShopeePayScanQuickAffordanceConfig this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.Callback
    public final void onActivityStarted(int i) {
        this.this$0.statusBarKeyguardViewManager.readyForKeyguardDone();
        AffordanceUtils.INSTANCE.setNeedMultiAppChooser(false);
    }
}
