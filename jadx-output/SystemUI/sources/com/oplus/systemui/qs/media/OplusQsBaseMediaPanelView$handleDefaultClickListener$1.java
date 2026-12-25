package com.oplus.systemui.qs.media;

import android.view.View;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsBaseMediaPanelView$handleDefaultClickListener$1 implements View.OnClickListener {
    public /* synthetic */ OplusQsBaseMediaPanelView this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_QS_SHOW_DIALOG)) {
            return;
        }
        OplusQsBaseMediaPanelView.access$handleClickMediaOutputBtn(this.this$0, null);
    }
}
