package com.oplus.systemui.qs.slider;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.util.QsColorUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailColorUtil {
    public static final OplusQsDetailColorUtil INSTANCE = new OplusQsDetailColorUtil();

    public final int getCurrentColor(Context context) {
        if (QsColorUtil.isTextNeedUseLightColorWhenLight(context, QsColorUtil.getQsColorState())) {
            return -1;
        }
        return context.getColor(R.color.status_bar_qs_footer_text_color);
    }
}
