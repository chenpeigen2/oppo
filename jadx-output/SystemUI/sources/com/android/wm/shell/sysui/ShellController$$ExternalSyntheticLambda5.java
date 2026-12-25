package com.android.wm.shell.sysui;

import com.android.wm.shell.sysui.ShellController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ShellController$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ShellController$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((ShellController) obj).onInit();
                break;
            case 1:
                ((ShellController) obj).handleInit();
                break;
            default:
                ((ShellController.ShellInterfaceImpl) obj).lambda$onKeyguardDismissAnimationFinished$2();
                break;
        }
    }
}
