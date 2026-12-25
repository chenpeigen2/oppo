package com.oplus.splitscreen.observer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SplitScreenEnterpriseObserver extends BroadcastReceiver {
    public static final SplitScreenEnterpriseObserver sInstance = new SplitScreenEnterpriseObserver();

    public static SplitScreenEnterpriseObserver getInstance() {
        return sInstance;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        LogUtil.debugD("SplitScreenEnterpriseObserver", "split screen enterprise observer receive");
        boolean booleanExtra = intent.getBooleanExtra("disableStatus", false);
        SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
        if (!booleanExtra || splitToggleHelper == null) {
            return;
        }
        splitToggleHelper.exitSplitScreenMode$1(100);
    }
}
