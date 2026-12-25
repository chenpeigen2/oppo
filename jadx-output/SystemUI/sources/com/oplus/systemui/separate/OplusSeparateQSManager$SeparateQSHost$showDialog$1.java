package com.oplus.systemui.separate;

import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSeparateQSManager$SeparateQSHost$showDialog$1 implements Function {
    public /* synthetic */ OplusQSDetailInteractor $qsDetailInteractor;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Boolean.valueOf(this.$qsDetailInteractor.dismiss(((Boolean) obj).booleanValue()));
    }
}
