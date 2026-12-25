package com.oplus.systemui.qs.customize;

import android.text.TextUtils;
import com.android.systemui.plugins.qs.QSTileQueryHelper;
import java.util.function.Predicate;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusTileQueryHelper$addStockAndPackageTiles$2$3 implements Predicate {
    public /* synthetic */ String $spec;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        QSTileQueryHelper.OplusTileInfo oplusTileInfo = (QSTileQueryHelper.OplusTileInfo) obj;
        String spec = oplusTileInfo != null ? oplusTileInfo.getSpec() : null;
        return spec != null && StringsKt__StringsKt.contains((CharSequence) TextUtils.emptyIfNull(this.$spec), (CharSequence) spec, false);
    }
}
