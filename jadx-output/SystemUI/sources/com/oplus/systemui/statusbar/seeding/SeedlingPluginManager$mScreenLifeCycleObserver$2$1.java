package com.oplus.systemui.statusbar.seeding;

import android.util.Log;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SeedlingPluginManager$mScreenLifeCycleObserver$2$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ SeedlingPluginManager this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOff() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "SeedlingPluginManager-->onScreenTurnedOff");
        }
        SeedlingPluginManager.dispatchScreenDisplayState$default(this.this$0, Boolean.FALSE, null, SeparateQSStatisicUtil.VALUE_KEYGUARD, 2);
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "SeedlingPluginManager-->onScreenTurnedOn");
        }
        SeedlingPluginManager.dispatchScreenDisplayState$default(this.this$0, Boolean.TRUE, null, SeparateQSStatisicUtil.VALUE_KEYGUARD, 2);
    }
}
