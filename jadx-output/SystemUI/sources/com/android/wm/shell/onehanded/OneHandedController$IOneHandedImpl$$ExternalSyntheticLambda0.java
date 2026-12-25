package com.android.wm.shell.onehanded;

import com.android.wm.shell.onehanded.OneHandedController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OneHandedController$IOneHandedImpl$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OneHandedController$IOneHandedImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        OneHandedController oneHandedController = (OneHandedController) obj;
        switch (this.$r8$classId) {
            case 0:
                OneHandedController.IOneHandedImpl.lambda$startOneHanded$0(oneHandedController);
                break;
            default:
                OneHandedController.IOneHandedImpl.lambda$stopOneHanded$1(oneHandedController);
                break;
        }
    }
}
