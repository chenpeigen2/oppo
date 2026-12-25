package com.android.systemui.statusbar.quickactions.sharescreen.ui.viewmodel;

import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel;
import com.android.systemui.statusbar.quickactions.sharescreen.domain.interactor.ShareScreenPrivacyIndicatorInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ShareScreenPrivacyIndicatorPopupViewModel implements StatusBarPopupViewModel {
    private final ShareScreenPrivacyIndicatorInteractor interactor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends StatusBarPopupViewModel.Factory.ShareScreen {
        @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory.ShareScreen, com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
        /* synthetic */ StatusBarPopupViewModel create();

        @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory.ShareScreen, com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
        ShareScreenPrivacyIndicatorPopupViewModel create();
    }

    public ShareScreenPrivacyIndicatorPopupViewModel(ShareScreenPrivacyIndicatorInteractor shareScreenPrivacyIndicatorInteractor) {
        this.interactor = shareScreenPrivacyIndicatorInteractor;
    }

    public final void stopShare() {
        this.interactor.stopShare();
    }
}
