package com.oplus.pip2;

import android.app.ActivityTaskManager;
import android.graphics.Rect;
import android.os.RemoteException;
import android.window.WindowContainerTransaction;
import com.oplus.pip.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusPipShellExt$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ OplusPipShellExt f$0;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ActivityTaskManager.RootTaskInfo rootTaskInfo = ActivityTaskManager.getService().getRootTaskInfo(2, 0);
            if (rootTaskInfo != null) {
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                windowContainerTransaction.setBounds(rootTaskInfo.getToken(), (Rect) null);
                windowContainerTransaction.setWindowingMode(rootTaskInfo.getToken(), 0);
                windowContainerTransaction.reorder(rootTaskInfo.getToken(), false);
                ActivityTaskManager.getService().getWindowOrganizerController().applyTransaction(windowContainerTransaction);
                LogUtil.logD("OplusPipShellExt", "exitPip taskInfo: " + rootTaskInfo);
            }
        } catch (RemoteException | IllegalArgumentException e) {
            LogUtil.logE("OplusPipShellExt", "exitPip catch exception: " + e.getMessage());
        }
    }
}
