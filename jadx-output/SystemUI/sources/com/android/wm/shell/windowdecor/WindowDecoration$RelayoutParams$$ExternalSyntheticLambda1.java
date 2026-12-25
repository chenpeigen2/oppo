package com.android.wm.shell.windowdecor;

import com.android.wm.shell.windowdecor.WindowDecoration;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WindowDecoration$RelayoutParams$$ExternalSyntheticLambda1 implements Supplier {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ WindowDecoration$RelayoutParams$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return WindowDecoration.RelayoutParams.lambda$new$1();
            default:
                return WindowDecoration.RelayoutParams.lambda$reset$3();
        }
    }
}
