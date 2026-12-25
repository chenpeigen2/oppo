package com.oplus.systemui.statusbar.seeding;

import android.os.Bundle;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SeedlingPluginManager$keyguardStyleServiceCallback$1$onCall$1 implements Runnable {
    public /* synthetic */ Bundle $bundle;
    public /* synthetic */ String $method;
    public /* synthetic */ SeedlingPluginManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        int i = 1;
        if (!Intrinsics.areEqual(this.$method, "onUiStateChanged")) {
            if (!Intrinsics.areEqual(this.$method, "onAODUiStateChanged") || (bundle = this.$bundle) == null) {
                return;
            }
            SeedlingPluginManager seedlingPluginManager = this.this$0;
            boolean z = bundle.getBoolean("shouldUpdateUi", true);
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "SeedlingPluginManager", KeyguardLogger$$ExternalSyntheticOutline0.m("shouldUpdateUi: ", z), null, 8);
            Bundle bundle2 = new Bundle();
            bundle2.putString("state", "onAODUiStateChanged");
            bundle2.putBoolean("aodUiState", z);
            SeedlingPlugin seedlingPlugin = seedlingPluginManager.getSeedlingPlugin();
            if (seedlingPlugin != null) {
                seedlingPlugin.onStateChange(bundle2);
                return;
            }
            return;
        }
        Bundle bundle3 = this.$bundle;
        if (bundle3 != null) {
            SeedlingPluginManager seedlingPluginManager2 = this.this$0;
            SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState = SmoothTransitionController.SmoothTransitionUiState.UNKNOW_STATE;
            int i2 = bundle3.getInt(LauncherMessenger.KEY_UI_STATE, 0);
            int i3 = i2 == 5 ? 1 : 0;
            if (i2 != 4 && i2 != 3) {
                i = 0;
            }
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onUiStateChanged, uiState=", i2, i3, " panoramicAod=", " normalAod=");
            sbM.append(i);
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, "SeedlingPluginManager", sbM.toString(), null, 8);
            Bundle bundle4 = new Bundle();
            bundle4.putString("state", "panoramicAodStateChange");
            bundle4.putInt("panoramicAodState", i3);
            bundle4.putInt("normalAodState", i);
            SeedlingPlugin seedlingPlugin2 = seedlingPluginManager2.getSeedlingPlugin();
            if (seedlingPlugin2 != null) {
                seedlingPlugin2.onStateChange(bundle4);
            }
        }
    }
}
