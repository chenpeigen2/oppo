package com.oplus.systemui.qs.media;

import android.view.View;
import com.android.systemui.util.JankUtils;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import com.oplusos.systemui.qs.util.QsStatisticUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQsMediaPanelViewController$initClickListener$1 implements View.OnClickListener {
    public /* synthetic */ OplusQsMediaPanelViewController this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_QS_SHOW_DIALOG)) {
            OplusNotificationLogger.logMediaPanel("OplusQsMediaPanelViewController", "bindMediaCarouselController  fastclick is return");
            return;
        }
        if (((OplusQsBaseMediaPanelView) this.this$0.mView).isHistoryListEmpty()) {
            OplusNotificationLogger.logMediaPanel("OplusQsMediaPanelViewController", "bindMediaCarouselController  historyList is empty");
            return;
        }
        JankUtils.latencySceneBegin(this.this$0.getContext(), 335, JankUtils.MUSIC_PANEL_L1_DESC, 500L);
        JankUtils.latencySceneBegin(this.this$0.getContext(), 436, JankUtils.MUSIC_PANEL_L2_DESC, 1000L);
        this.this$0.qsMediaDialogController.showPrompt(this.this$0.getView());
        QsStatisticUtil.collectMediaPanelActionClick(this.this$0.getContext(), "1");
    }
}
