package com.oplus.systemui.qs.base.seek;

import android.view.View;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsToggleSliderTouchExt$internalLongClickProxy$1 implements View.OnLongClickListener {
    public /* synthetic */ OplusQsToggleSliderTouchExt this$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQsToggleSliderTouchExt", "OnLongClickListener onLongClick", null, 8);
        View.OnLongClickListener onLongClickListener = this.this$0.longClickListener;
        return onLongClickListener != null && onLongClickListener.onLongClick(view);
    }
}
