package com.android.systemui.flags;

import android.util.Log;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.internal.statusbar.IStatusBarService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SystemExitRestarter implements Restarter {
    private final IStatusBarService barService;

    public SystemExitRestarter(IStatusBarService iStatusBarService) {
        this.barService = iStatusBarService;
    }

    @Override // com.android.systemui.flags.Restarter
    public void restartAndroid(String str) {
        Fragment$5$$ExternalSyntheticOutline0.m("Restarting Android: ", str, "SysUIFlags");
        this.barService.restart();
    }

    @Override // com.android.systemui.flags.Restarter
    public void restartSystemUI(String str) {
        Log.d("SysUIFlags", "Restarting SystemUI: " + str);
        System.exit(0);
    }
}
