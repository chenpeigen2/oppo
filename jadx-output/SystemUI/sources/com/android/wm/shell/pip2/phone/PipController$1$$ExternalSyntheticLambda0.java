package com.android.wm.shell.pip2.phone;

import android.view.InsetsState;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.pip2.phone.PipController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class PipController$1$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PipController$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((DisplayInsetsController.OnInsetsChangedListener) obj).insetsChanged((InsetsState) obj2);
                break;
            default:
                ((PipController.IPipImpl) obj2).lambda$new$0((PipController) obj);
                break;
        }
    }
}
