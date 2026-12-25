package com.android.wm.shell.windowdecor;

import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ WindowDecorationWrapper f$1;

    public /* synthetic */ DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((DesktopModeWindowDecorViewModel) this.f$0).lambda$openHandleMenu$10(this.f$1);
                break;
            case 1:
                ((DesktopModeWindowDecorViewModel) this.f$0).lambda$onManageWindows$12(this.f$1);
                break;
            default:
                DesktopModeWindowDecorViewModel.lambda$onManageWindows$11(this.f$1, (ArrayList) this.f$0);
                break;
        }
    }
}
