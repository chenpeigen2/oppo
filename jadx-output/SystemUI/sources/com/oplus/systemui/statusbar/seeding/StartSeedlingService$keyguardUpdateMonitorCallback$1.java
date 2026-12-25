package com.oplus.systemui.statusbar.seeding;

import android.os.Bundle;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StartSeedlingService$keyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ StartSeedlingService this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        StartSeedlingService startSeedlingService = this.this$0;
        boolean z2 = startSeedlingService.keyguardUpdateMonitor.mKeyguardShowing;
        boolean z3 = startSeedlingService.keyguardUpdateMonitor.mKeyguardOccluded;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("StartSeedlingService-->", "SystemUi--Common", TextFieldImplKt$$ExternalSyntheticOutline0.m("onKeyguardVisibilityChanged visible=", ", isKeyguardShowing=", ", isKeyguardOccluded=", z, z2), z3);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("isKeyguardShowing", z2);
        bundle.putBoolean("isKeyguardOccluded", z3);
        startSeedlingService.sendMessage(bundle, true);
    }
}
