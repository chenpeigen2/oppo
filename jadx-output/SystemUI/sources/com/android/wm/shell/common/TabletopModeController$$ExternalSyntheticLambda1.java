package com.android.wm.shell.common;

import android.content.res.Resources;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class TabletopModeController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TabletopModeController f$0;

    public /* synthetic */ TabletopModeController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int i = this.$r8$classId;
        TabletopModeController tabletopModeController = this.f$0;
        switch (i) {
            case 0:
                tabletopModeController.lambda$new$0();
                break;
            default:
                tabletopModeController.onInit();
                break;
        }
    }
}
