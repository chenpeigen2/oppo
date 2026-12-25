package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import com.android.systemui.plugins.qs.TileSpecOperate;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.function.UnaryOperator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OperateTile$processOperator$1$2 implements UnaryOperator {
    public /* synthetic */ TileSpecOperate.TileMapper $operate;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        TileConfig tileConfig = (TileConfig) obj;
        return Intrinsics.areEqual(tileConfig.getTileSpec(), this.$operate.getFromSpec()) ? TileConfig.copy$default(tileConfig, this.$operate.getToSpec(), null, null, null, 14) : tileConfig;
    }
}
