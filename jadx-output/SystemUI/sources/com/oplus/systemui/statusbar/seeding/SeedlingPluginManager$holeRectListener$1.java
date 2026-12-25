package com.oplus.systemui.statusbar.seeding;

import android.graphics.RectF;
import android.os.Bundle;
import android.util.Log;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.statusbar.phone.StatusBarPaddingProvider;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SeedlingPluginManager$holeRectListener$1 implements StatusBarPaddingProvider.IScreenHoleChanged {
    public /* synthetic */ SeedlingPluginManager this$0;

    @Override // com.oplus.systemui.statusbar.phone.StatusBarPaddingProvider.IScreenHoleChanged
    public final void onRectChanged(RectF rectF) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "SeedlingPluginManager-->".concat("onRectChanged: " + rectF));
        }
        Bundle bundle = new Bundle();
        bundle.putString("state", "onHoleRectChanged");
        bundle.putObject("rect", rectF);
        SeedlingPlugin seedlingPlugin = this.this$0.getSeedlingPlugin();
        if (seedlingPlugin != null) {
            seedlingPlugin.onStateChange(bundle);
        }
    }
}
