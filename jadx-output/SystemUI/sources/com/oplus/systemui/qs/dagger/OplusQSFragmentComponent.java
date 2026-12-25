package com.oplus.systemui.qs.dagger;

import android.view.View;
import com.android.systemui.qs.FooterActionsController;
import com.android.systemui.qs.IQSContainerImplController;
import com.android.systemui.qs.animator.IQSAnimator;
import com.android.systemui.qs.deprecated.QSPanelController;
import com.android.systemui.qs.deprecated.QuickQSPanelController;
import com.android.systemui.qs.deprecated.customize.IQSCustomizerController;
import com.android.systemui.qs.deprecated.dagger.QSComponent;
import com.oplus.systemui.qs.OplusQSBottomViewController;
import com.oplus.systemui.qs.OplusQSFooterViewController;
import com.oplus.systemui.qs.OplusQSPanelContainerController;
import com.oplus.systemui.qs.OplusQSTileMediaContainerController;
import com.oplus.systemui.qs.OplusQuickStatusBarHeaderController;
import com.oplus.systemui.qs.fake.OplusQSFakeStatusController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusQSFragmentComponent extends QSComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        OplusQSFragmentComponent create(View view);
    }

    @Override // com.android.systemui.qs.deprecated.dagger.QSComponent
    /* synthetic */ IQSAnimator getIQSAnimator();

    @Override // com.android.systemui.qs.deprecated.dagger.QSComponent
    /* synthetic */ IQSContainerImplController getIQSContainerImplController();

    @Override // com.android.systemui.qs.deprecated.dagger.QSComponent
    /* synthetic */ IQSCustomizerController getIQSCustomizerController();

    OplusQSFakeStatusController getQSFakeStatusController();

    @Override // com.android.systemui.qs.deprecated.dagger.QSComponent
    /* synthetic */ OplusQSFooterViewController getQSFooter();

    @Override // com.android.systemui.qs.deprecated.dagger.QSComponent
    /* synthetic */ FooterActionsController getQSFooterActionController();

    OplusQuickStatusBarHeaderController getQSHeaderController();

    @Override // com.android.systemui.qs.deprecated.dagger.QSComponent
    /* synthetic */ QSPanelController getQSPanelController();

    OplusQSTileMediaContainerController getQSTileMediaContainerController();

    OplusQSBottomViewController getQsBottomController();

    OplusQSPanelContainerController getQsPanelContainerController();

    @Override // com.android.systemui.qs.deprecated.dagger.QSComponent
    /* synthetic */ QuickQSPanelController getQuickQSPanelController();

    @Override // com.android.systemui.qs.deprecated.dagger.QSComponent
    /* synthetic */ View getRootView();
}
