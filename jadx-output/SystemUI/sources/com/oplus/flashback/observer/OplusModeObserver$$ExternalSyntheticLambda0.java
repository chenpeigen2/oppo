package com.oplus.flashback.observer;

import android.os.Message;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import com.oplus.flashback.observer.OplusModeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OplusModeObserver$$ExternalSyntheticLambda0 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        OplusModeObserver.Companion companion = OplusModeObserver.Companion;
        FlashViewsWindowManager flashViewsWindowManager = FlashViewsWindowManager.getInstance(null);
        flashViewsWindowManager.mLastPanelViewPosition = null;
        Message messageObtain = Message.obtain();
        messageObtain.what = 10002;
        messageObtain.arg1 = 0;
        messageObtain.arg2 = 1;
        flashViewsWindowManager.mHandler.sendMessage(messageObtain);
    }
}
