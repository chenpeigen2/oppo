package com.android.wm.shell.windowdecor;

import android.content.Context;
import android.view.Display;
import com.android.wm.shell.windowdecor.WindowDecoration;
import java.util.function.BiFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WindowDecoration$RelayoutParams$$ExternalSyntheticLambda0 implements BiFunction {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ WindowDecoration$RelayoutParams$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        Context context = (Context) obj;
        Display display = (Display) obj2;
        switch (this.$r8$classId) {
            case 0:
                return WindowDecoration.RelayoutParams.lambda$new$0(context, display);
            default:
                return WindowDecoration.RelayoutParams.lambda$reset$2(context, display);
        }
    }
}
