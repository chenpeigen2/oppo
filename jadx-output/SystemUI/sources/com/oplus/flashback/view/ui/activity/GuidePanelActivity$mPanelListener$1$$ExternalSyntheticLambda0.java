package com.oplus.flashback.view.ui.activity;

import com.coui.appcompat.tooltips.COUIToolTips;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GuidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GuidePanelActivity f$0;

    public /* synthetic */ GuidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        GuidePanelActivity guidePanelActivity = this.f$0;
        switch (i) {
            case 0:
                COUIToolTips cOUIToolTips = guidePanelActivity.mCOUIToolTips;
                if (cOUIToolTips != null) {
                    cOUIToolTips.setOnDismissListener(new GuidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda1());
                }
                COUIToolTips cOUIToolTips2 = guidePanelActivity.mCOUIToolTips;
                if (cOUIToolTips2 != null) {
                    cOUIToolTips2.dismiss();
                }
                guidePanelActivity.finish();
                break;
            default:
                COUIToolTips cOUIToolTips3 = guidePanelActivity.mCOUIToolTips;
                if (cOUIToolTips3 != null) {
                    cOUIToolTips3.setOnDismissListener(new GuidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda1());
                }
                COUIToolTips cOUIToolTips4 = guidePanelActivity.mCOUIToolTips;
                if (cOUIToolTips4 != null) {
                    cOUIToolTips4.dismiss();
                }
                guidePanelActivity.finish();
                break;
        }
    }
}
