package com.android.systemui.kairos;

import com.android.systemui.kairos.util.MapPatchKt;
import com.android.systemui.kairos.util.WithPrev;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SwitchKt$$ExternalSyntheticLambda1 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TransactionScope transactionScope = (TransactionScope) obj;
        WithPrev withPrev = (WithPrev) obj2;
        Map mapMapPatchFromFullDiff = MapPatchKt.mapPatchFromFullDiff((Map) transactionScope.sample((Incremental) withPrev.previousValue), (Map) transactionScope.sample((Incremental) withPrev.newValue));
        if (mapMapPatchFromFullDiff.isEmpty()) {
            return null;
        }
        return mapMapPatchFromFullDiff;
    }
}
