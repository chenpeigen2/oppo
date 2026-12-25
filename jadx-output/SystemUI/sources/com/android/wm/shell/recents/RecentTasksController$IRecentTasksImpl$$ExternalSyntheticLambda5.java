package com.android.wm.shell.recents;

import android.app.IApplicationThread;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.RemoteException;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ PendingIntent f$0;
    public /* synthetic */ Intent f$1;
    public /* synthetic */ Bundle f$2;
    public /* synthetic */ WindowContainerTransaction f$3;
    public /* synthetic */ IApplicationThread f$4;
    public /* synthetic */ IRecentsAnimationRunner f$5;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws Resources.NotFoundException, RemoteException {
        RecentTasksController.IRecentTasksImpl.lambda$startRecentsTransition$6(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (RecentTasksController) obj);
    }
}
