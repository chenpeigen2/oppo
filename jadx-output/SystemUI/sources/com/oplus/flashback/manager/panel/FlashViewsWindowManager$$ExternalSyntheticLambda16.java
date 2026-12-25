package com.oplus.flashback.manager.panel;

import android.content.Intent;
import android.graphics.Point;
import com.oplus.flashback.manager.ConfigurationManager;
import com.oplus.flashback.manager.DisplayConfigurationManager;
import com.oplus.flashback.utils.FlashViewUtil;
import com.oplus.flashback.view.ui.activity.GuidePanelActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashViewsWindowManager$$ExternalSyntheticLambda16 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlashViewsWindowManager f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ FlashViewsWindowManager$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                FlashViewsWindowManager flashViewsWindowManager = this.f$0;
                if (!this.f$1) {
                    flashViewsWindowManager.executeNextPendingAnimation();
                    break;
                }
                break;
            default:
                FlashViewsWindowManager flashViewsWindowManager2 = this.f$0;
                boolean z = this.f$1;
                if (!flashViewsWindowManager2.isResourceReleased() && ConfigurationManager.isFirstTimeShowFlashViews(flashViewsWindowManager2.mContext)) {
                    Point panelDefaultPosition = flashViewsWindowManager2.mLastPanelViewPosition;
                    if (panelDefaultPosition == null) {
                        panelDefaultPosition = DisplayConfigurationManager.getPanelDefaultPosition();
                    }
                    boolean z2 = panelDefaultPosition.x > FlashViewUtil.getRealSize(flashViewsWindowManager2.mContext).x / 3;
                    Intent intent = new Intent(flashViewsWindowManager2.mContext, (Class<?>) GuidePanelActivity.class);
                    intent.addFlags(268500992);
                    intent.putExtra(GuidePanelActivity.INTENT_EXTRA_KEY, 1);
                    intent.putExtra(GuidePanelActivity.INTENT_ALIGN_LEFT, z2);
                    intent.putExtra(GuidePanelActivity.INTENT_FROM_ACTIVITY, !z);
                    flashViewsWindowManager2.mContext.startActivity(intent);
                    break;
                }
                break;
        }
    }
}
