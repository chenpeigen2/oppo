package com.android.systemui.qs.deprecated.dagger;

import android.view.View;
import com.android.systemui.qs.FooterActionsController;
import com.android.systemui.qs.IQSContainerImplController;
import com.android.systemui.qs.animator.IQSAnimator;
import com.android.systemui.qs.deprecated.QSPanelController;
import com.android.systemui.qs.deprecated.QuickQSPanelController;
import com.android.systemui.qs.deprecated.customize.IQSCustomizerController;
import com.oplus.systemui.qs.OplusQSFooterViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface QSComponent {
    IQSAnimator getIQSAnimator();

    IQSContainerImplController getIQSContainerImplController();

    IQSCustomizerController getIQSCustomizerController();

    OplusQSFooterViewController getQSFooter();

    FooterActionsController getQSFooterActionController();

    QSPanelController getQSPanelController();

    QuickQSPanelController getQuickQSPanelController();

    View getRootView();
}
