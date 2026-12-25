package com.android.systemui.complication;

import com.android.systemui.complication.Complication;
import java.util.Map;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComplicationHostViewController$$ExternalSyntheticLambda2 implements Function {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return (ComplicationId) ((Map.Entry) obj).getKey();
            case 1:
                boolean z = ComplicationHostViewController.DEBUG;
                return ((Complication.ViewHolder) ((Map.Entry) obj).getValue()).getLayoutParams();
            default:
                boolean z2 = ComplicationHostViewController.DEBUG;
                return ((ComplicationViewModel) obj).getId();
        }
    }
}
