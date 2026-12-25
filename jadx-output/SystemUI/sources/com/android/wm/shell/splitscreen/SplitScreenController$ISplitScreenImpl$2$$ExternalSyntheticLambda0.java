package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0 implements SingleInstanceRemoteListener.RemoteCall {
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Rect f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ WindowContainerTransaction f$4;
    public /* synthetic */ AtomicBoolean f$5;

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public final void accept(Object obj) {
        SplitScreenController.ISplitScreenImpl.AnonymousClass2.lambda$onRequestEnterSplitSelect$0(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (ISplitSelectListener) obj);
    }
}
