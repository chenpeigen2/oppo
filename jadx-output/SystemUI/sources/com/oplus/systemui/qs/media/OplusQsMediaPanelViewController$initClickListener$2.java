package com.oplus.systemui.qs.media;

import android.view.View;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import com.oplusos.systemui.qs.util.QsStatisticUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsMediaPanelViewController$initClickListener$2 implements View.OnLongClickListener {
    public /* synthetic */ OplusQsMediaPanelViewController this$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_QS_SHOW_DIALOG)) {
            return true;
        }
        if (((OplusQsBaseMediaPanelView) this.this$0.mView).isHistoryListEmpty()) {
            OplusNotificationLogger.logMediaPanel("OplusQsMediaPanelViewController", "bindMediaCarouselController  historyList is empty");
            return true;
        }
        this.this$0.qsMediaDialogController.showPrompt(this.this$0.getView());
        QsStatisticUtil.collectMediaPanelActionClick(this.this$0.getContext(), "2");
        return true;
    }
}
