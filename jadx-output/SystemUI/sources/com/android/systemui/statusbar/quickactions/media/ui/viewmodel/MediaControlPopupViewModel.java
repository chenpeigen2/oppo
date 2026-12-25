package com.android.systemui.statusbar.quickactions.media.ui.viewmodel;

import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaControlPopupViewModel implements StatusBarPopupViewModel {
    private final MediaHost mediaHost;
    private final MediaViewModel.Factory mediaViewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends StatusBarPopupViewModel.Factory.MediaControl {
        @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory.MediaControl, com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
        MediaControlPopupViewModel create();

        @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory.MediaControl, com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
        /* synthetic */ StatusBarPopupViewModel create();
    }

    public MediaControlPopupViewModel(MediaViewModel.Factory factory, MediaHost mediaHost) {
        this.mediaViewModelFactory = factory;
        this.mediaHost = mediaHost;
        mediaHost.setExpansion(1.0f);
        mediaHost.setExpandedMatchesParentHeight(true);
        mediaHost.setShowsOnlyActiveMedia(true);
        mediaHost.setFalsingProtectionNeeded(false);
        mediaHost.setDisableScrolling(true);
        mediaHost.init(5);
    }

    public final MediaHost getMediaHost() {
        return this.mediaHost;
    }

    public final MediaViewModel.Factory getMediaViewModelFactory() {
        return this.mediaViewModelFactory;
    }
}
