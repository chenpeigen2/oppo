package com.oplus.systemui.shutdown.subdisplay;

import com.android.internal.statusbar.IStatusBarService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShutdownWindowView$onRebootListener$1$onReboot$action$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShutdownWindowView this$0;

    public /* synthetic */ ShutdownWindowView$onRebootListener$1$onReboot$action$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                IStatusBarService statusBarService = this.this$0.getStatusBarService();
                if (statusBarService != null) {
                    statusBarService.reboot(false);
                    break;
                }
                break;
            case 1:
                this.this$0.animateBack(-1.0f);
                break;
            case 2:
                IStatusBarService statusBarService2 = this.this$0.getStatusBarService();
                if (statusBarService2 != null) {
                    statusBarService2.shutdown();
                    break;
                }
                break;
            default:
                this.this$0.animateBack(1.0f);
                break;
        }
    }
}
