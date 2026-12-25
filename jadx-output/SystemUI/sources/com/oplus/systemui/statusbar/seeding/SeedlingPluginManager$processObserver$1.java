package com.oplus.systemui.statusbar.seeding;

import android.os.Bundle;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.android.systemui.statusbar.CommonProcessObserverEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SeedlingPluginManager$processObserver$1 implements CommonProcessObserverEx.ICommonProcessObserver {
    public /* synthetic */ SeedlingPluginManager this$0;

    @Override // com.android.systemui.statusbar.CommonProcessObserverEx.ICommonProcessObserver
    public final void onProcessDied(int i, int i2, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("state", "onProcessDied");
        bundle.putInt("pid", i);
        bundle.putInt("uid", i2);
        bundle.putString("pkgName", str);
        SeedlingPlugin seedlingPlugin = this.this$0.getSeedlingPlugin();
        if (seedlingPlugin != null) {
            seedlingPlugin.onStateChange(bundle);
        }
    }
}
