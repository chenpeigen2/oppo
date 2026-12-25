package com.android.wm.shell.splitscreen;

import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenController.ISplitScreenImpl f$0;

    public /* synthetic */ SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        SplitScreenController.ISplitScreenImpl iSplitScreenImpl = this.f$0;
        SplitScreenController splitScreenController = (SplitScreenController) obj;
        switch (i) {
            case 0:
                iSplitScreenImpl.lambda$unregisterSplitScreenListener$5(splitScreenController);
                break;
            case 1:
                iSplitScreenImpl.lambda$unregisterSplitSelectListener$7(splitScreenController);
                break;
            case 2:
                iSplitScreenImpl.lambda$new$0(splitScreenController);
                break;
            case 3:
                iSplitScreenImpl.lambda$new$1(splitScreenController);
                break;
            case 4:
                iSplitScreenImpl.lambda$new$2(splitScreenController);
                break;
            default:
                iSplitScreenImpl.lambda$new$3(splitScreenController);
                break;
        }
    }
}
