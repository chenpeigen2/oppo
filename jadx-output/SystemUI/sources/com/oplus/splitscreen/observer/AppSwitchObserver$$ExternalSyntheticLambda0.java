package com.oplus.splitscreen.observer;

import com.android.wm.shell.splitscreen.tips.GestureGuideManager;
import com.oplus.app.OplusAppEnterInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AppSwitchObserver$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AppSwitchObserver f$0;
    public /* synthetic */ OplusAppEnterInfo f$1;

    @Override // java.lang.Runnable
    public final void run() {
        AppSwitchObserver appSwitchObserver = this.f$0;
        GestureGuideManager.getInstance(appSwitchObserver.mContext).showGestureGuideIfNeed(this.f$1);
    }
}
