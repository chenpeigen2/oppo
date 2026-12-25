package com.android.systemui.statusbar.quickactions.popups.ui.viewmodel;

import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsPopupViewModel;
import com.android.systemui.statusbar.quickactions.media.ui.viewmodel.MediaControlPopupViewModel;
import com.android.systemui.statusbar.quickactions.screenrecord.ui.viewmodel.LargeScreenStopRecordingPopupViewModel2;
import com.android.systemui.statusbar.quickactions.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorPopupViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface StatusBarPopupViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface AvControls extends Factory {
            @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
            AvControlsPopupViewModel create();

            @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
            /* synthetic */ StatusBarPopupViewModel create();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface MediaControl extends Factory {
            @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
            MediaControlPopupViewModel create();

            @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
            /* synthetic */ StatusBarPopupViewModel create();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface ScreenRecording extends Factory {
            @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
            /* synthetic */ StatusBarPopupViewModel create();

            @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
            LargeScreenStopRecordingPopupViewModel2 create();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface ShareScreen extends Factory {
            @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
            /* synthetic */ StatusBarPopupViewModel create();

            @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
            ShareScreenPrivacyIndicatorPopupViewModel create();
        }

        StatusBarPopupViewModel create();
    }
}
