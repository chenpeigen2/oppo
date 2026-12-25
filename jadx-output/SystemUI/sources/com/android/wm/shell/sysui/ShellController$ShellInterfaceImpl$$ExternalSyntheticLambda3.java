package com.android.wm.shell.sysui;

import com.android.wm.shell.sysui.ShellController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShellController.ShellInterfaceImpl f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$onOverviewHidden$6(this.f$1);
                break;
            default:
                this.f$0.lambda$onOverviewShown$5(this.f$1);
                break;
        }
    }
}
