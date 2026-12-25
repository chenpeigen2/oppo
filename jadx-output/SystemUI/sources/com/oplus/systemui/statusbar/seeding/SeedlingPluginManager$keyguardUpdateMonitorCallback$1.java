package com.oplus.systemui.statusbar.seeding;

import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SeedlingPluginManager$keyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ SeedlingPluginManager this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        SeedlingPluginManager seedlingPluginManager = this.this$0;
        boolean zIsKeyguardVisible$1 = seedlingPluginManager.keyguardUpdateMonitor.isKeyguardVisible$1();
        boolean z2 = seedlingPluginManager.keyguardUpdateMonitor.mKeyguardOccluded;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(" isShowActivityOverLockscreen=", "SeedlingPluginManager-->", TextFieldImplKt$$ExternalSyntheticOutline0.m("onKeyguardVisibilityChanged visible=", " isKeyguardVisible=", " isKeyguardOccluded=", z, zIsKeyguardVisible$1), z2, seedlingPluginManager.isShowActivityOverLockscreen));
        }
        SeedlingPluginManager.access$onKeyguardStateChanged(seedlingPluginManager, zIsKeyguardVisible$1, z2);
        if (seedlingPluginManager.isShowActivityOverLockscreen) {
            seedlingPluginManager.setLaunchActivityOverLockscreen(false);
        }
    }
}
