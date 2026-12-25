package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import com.android.systemui.plugins.qs.TileSpecOperate;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OperateTile$processOperator$1$1 implements Predicate {
    public /* synthetic */ TileSpecOperate.TileFilter $operate;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return Intrinsics.areEqual(((TileConfig) obj).getTileSpec(), this.$operate.getFromSpec());
    }
}
