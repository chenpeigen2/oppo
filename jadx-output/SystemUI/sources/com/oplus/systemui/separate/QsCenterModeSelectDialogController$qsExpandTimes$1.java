package com.oplus.systemui.separate;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QsCenterModeSelectDialogController$qsExpandTimes$1 implements Runnable {
    public /* synthetic */ int $value;
    public /* synthetic */ QsCenterModeSelectDialogController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        LogUtil.i$default(LogUtil.TAG_QS, "QsCenterModeSelectDialogController", ListPopupWindow$$ExternalSyntheticOutline0.m(this.$value, " setQsExpandTimesBySp: "), null, 8);
        this.this$0.context.getSharedPreferences("qs_guide_sp", 0).edit().putInt("qs_expand_times", this.$value).apply();
    }
}
