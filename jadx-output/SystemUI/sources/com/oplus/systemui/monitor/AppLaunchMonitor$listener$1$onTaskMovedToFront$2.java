package com.oplus.systemui.monitor;

import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.notification.headsup.windowframe.SnackbarWindow;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AppLaunchMonitor$listener$1$onTaskMovedToFront$2 implements Runnable {
    public /* synthetic */ AppLaunchMonitor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.monitor.AppLaunchMonitor$listener$1$onTaskMovedToFront$2$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ AppLaunchMonitor this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws PackageManager.NameNotFoundException {
            AppLaunchMonitor.access$openAppStore(this.this$0);
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        SnackbarWindow snackbarWindow = (SnackbarWindow) this.this$0.snackbarWindow.get();
        String string = this.this$0.context.getString(R.string.pls_goto_app_store);
        String string2 = this.this$0.context.getString(R.string.to_update);
        AppLaunchMonitor appLaunchMonitor = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = appLaunchMonitor;
        VarHandle.storeStoreFence();
        snackbarWindow.show(string, string2, 5000, anonymousClass1, false);
    }
}
