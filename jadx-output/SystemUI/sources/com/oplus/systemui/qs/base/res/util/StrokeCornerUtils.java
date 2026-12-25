package com.oplus.systemui.qs.base.res.util;

import com.oplus.systemui.qs.base.res.SepQSResPool;
import com.oplus.systemui.qs.base.res.StdQSResPool;
import com.oplus.systemui.qs.base.util.QsColorUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StrokeCornerUtils {
    public static final StrokeCornerUtils INSTANCE = new StrokeCornerUtils();

    public static final boolean isSupportStroke() {
        return QsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS() ? SepQSResPool.isSupportStrokeCorner() : StdQSResPool.isSupportStrokeCorner();
    }
}
