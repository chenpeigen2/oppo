package com.android.wm.shell.splitscreen;

import com.android.wm.shell.common.ClientFullscreenRequestController;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SplitScreenController$$ExternalSyntheticLambda4 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenController f$0;

    public /* synthetic */ SplitScreenController$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        SplitScreenController splitScreenController = this.f$0;
        switch (i) {
            case 0:
                splitScreenController.lambda$onInit$0((WindowDecorViewModel) obj);
                break;
            case 1:
                splitScreenController.lambda$onInit$1((DesktopTasksController) obj);
                break;
            default:
                splitScreenController.lambda$onInit$2((ClientFullscreenRequestController) obj);
                break;
        }
    }
}
