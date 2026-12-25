package com.android.wm.shell.sysui;

import android.content.res.Configuration;
import android.os.Bundle;
import com.android.wm.shell.sysui.ShellController;
import java.io.PrintWriter;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShellController.ShellInterfaceImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$dump$9((PrintWriter) this.f$1);
                break;
            case 1:
                this.f$0.lambda$onUserProfilesChanged$4((List) this.f$1);
                break;
            case 2:
                this.f$0.lambda$createExternalInterfaces$8((Bundle) this.f$1);
                break;
            default:
                this.f$0.lambda$onConfigurationChanged$0((Configuration) this.f$1);
                break;
        }
    }
}
