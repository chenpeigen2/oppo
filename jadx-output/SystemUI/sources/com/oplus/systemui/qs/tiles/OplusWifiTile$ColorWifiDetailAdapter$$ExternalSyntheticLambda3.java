package com.oplus.systemui.qs.tiles;

import com.oplus.systemui.qs.base.dialog.OplusQSDetailItems;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusWifiTile$ColorWifiDetailAdapter$$ExternalSyntheticLambda3 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return LogUtil.getLogSafeMessage(((OplusQSDetailItems.Item) obj).line1);
    }
}
