package com.oplus.systemui.statusbar.seeding;

import android.view.Display;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.settings.DisplayTracker;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SeedlingPluginManager$displayChangedListener$1 implements DisplayTracker.Callback {
    public /* synthetic */ SeedlingPluginManager this$0;

    @Override // com.android.systemui.settings.DisplayTracker.Callback
    public final void onDisplayChanged(int i) {
        SeedlingPluginManager seedlingPluginManager = this.this$0;
        if (i != 0) {
            return;
        }
        Display display = seedlingPluginManager.displayTracker.getDisplay(0);
        int state = display != null ? display.getState() : 0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            KeyguardService$$ExternalSyntheticOutline0.m(state, "onDisplayChanged, state: ", "SeedlingPluginManager-->", "SystemUi--Statusbar");
        }
        if (state != seedlingPluginManager.lastDisplayState) {
            if (state == 2 || state == 1) {
                seedlingPluginManager.lastDisplayState = state;
                SeedlingPluginManager$displayChangedListener$1$onDisplayChanged$2 seedlingPluginManager$displayChangedListener$1$onDisplayChanged$2 = new SeedlingPluginManager$displayChangedListener$1$onDisplayChanged$2();
                seedlingPluginManager$displayChangedListener$1$onDisplayChanged$2.this$0 = seedlingPluginManager;
                seedlingPluginManager$displayChangedListener$1$onDisplayChanged$2.$state = state;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(seedlingPluginManager$displayChangedListener$1$onDisplayChanged$2);
            }
        }
    }
}
