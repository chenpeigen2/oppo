package com.oplus.systemui.qs.detail.data;

import android.content.Context;
import com.oplus.systemui.qs.base.util.QsColorUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class QSDetailRepositoryKt {
    private static final String TAG = "QSDetailRepository";

    public static final boolean isQSDetailDarkTheme(Context context) {
        return QsColorUtil.isNeedDarkThemeColor(context, false);
    }
}
