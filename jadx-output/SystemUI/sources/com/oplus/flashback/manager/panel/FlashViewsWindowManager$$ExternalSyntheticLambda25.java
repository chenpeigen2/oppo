package com.oplus.flashback.manager.panel;

import android.view.View;
import com.oplus.flashback.manager.OplusTrackManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashViewsWindowManager$$ExternalSyntheticLambda25 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlashViewsWindowManager f$0;

    public /* synthetic */ FlashViewsWindowManager$$ExternalSyntheticLambda25(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        FlashViewsWindowManager flashViewsWindowManager = this.f$0;
        switch (i) {
            case 0:
                if (!flashViewsWindowManager.mIsExpand) {
                    flashViewsWindowManager.expandPanelView();
                    OplusTrackManager.trackListOpsEvent("1");
                    break;
                } else {
                    flashViewsWindowManager.collapsePanelView();
                    OplusTrackManager.trackListOpsEvent("2");
                    break;
                }
            case 1:
                if (!flashViewsWindowManager.mIsExpand) {
                    flashViewsWindowManager.expandPanelView();
                    OplusTrackManager.trackListOpsEvent("1");
                    break;
                } else {
                    flashViewsWindowManager.collapsePanelView();
                    OplusTrackManager.trackListOpsEvent("2");
                    break;
                }
            default:
                if (!flashViewsWindowManager.mIsExpand) {
                    flashViewsWindowManager.expandPanelView();
                    OplusTrackManager.trackListOpsEvent("1");
                    break;
                } else {
                    flashViewsWindowManager.collapsePanelView();
                    OplusTrackManager.trackListOpsEvent("2");
                    break;
                }
        }
    }
}
