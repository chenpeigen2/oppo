package com.android.wm.shell.pip.phone;

import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.pip.phone.PipController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda8 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PipController$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((PipController) obj2).lambda$onInit$9((OneHandedController) obj);
                break;
            default:
                ((PipController.IPipImpl) obj2).lambda$new$0((PipController) obj);
                break;
        }
    }
}
