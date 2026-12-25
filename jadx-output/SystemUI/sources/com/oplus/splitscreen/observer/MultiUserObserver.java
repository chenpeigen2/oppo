package com.oplus.splitscreen.observer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.splitscreen.SplitScreenGuideManager;
import com.oplus.splitscreen.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MultiUserObserver extends BroadcastReceiver {
    public static final MultiUserObserver sInstance = new MultiUserObserver();

    public static MultiUserObserver getInstance() {
        return sInstance;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        LogUtil.debugD("MultiUserObserver", "multi user switch");
        SplitScreenObserver splitScreenObserver = SplitScreenObserver.getInstance();
        splitScreenObserver.getClass();
        SplitScreenObserver.checkValidity(context);
        splitScreenObserver.updateSplitScreenValue();
        SplitScreenFingersObserver splitScreenFingersObserver = SplitScreenFingersObserver.getInstance();
        splitScreenFingersObserver.getClass();
        SplitScreenFingersObserver.checkValidity(context);
        splitScreenFingersObserver.updateSplitScreenFingersValue();
        SplitScreenGuideManager.getInstance().dismissGuidDialog("ACTION_USER_SWITCHED");
    }
}
