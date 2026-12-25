package com.android.systemui.qs.deprecated;

import com.android.systemui.shade.NotificationShadeWindowView;
import com.oplus.systemui.qs.customize.OplusQSCustomizerController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSPanelController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ QSPanelController f$0;
    public /* synthetic */ NotificationShadeWindowView f$1;

    @Override // java.lang.Runnable
    public final void run() {
        QSPanelController qSPanelController = this.f$0;
        NotificationShadeWindowView notificationShadeWindowView = this.f$1;
        OplusQSCustomizerController oplusQSCustomizerController = (OplusQSCustomizerController) qSPanelController.mQsCustomizerController;
        if (oplusQSCustomizerController.isCustomizing()) {
            return;
        }
        int[] locationOnScreen = notificationShadeWindowView.getLocationOnScreen();
        oplusQSCustomizerController.show((notificationShadeWindowView.getWidth() / 2) + locationOnScreen[0], (notificationShadeWindowView.getHeight() / 2) + locationOnScreen[1], false);
    }
}
