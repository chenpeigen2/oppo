package com.android.systemui.statusbar.quickactions.screenrecord.ui.viewmodel;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LargeScreenStopRecordingPopupViewModel2 implements StatusBarPopupViewModel {
    private final ScreenCaptureUiInteractor screenCaptureUiInteractor;
    private final ScreenRecordingServiceInteractor screenRecordingServiceInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends StatusBarPopupViewModel.Factory.ScreenRecording {
        @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory.ScreenRecording, com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
        /* synthetic */ StatusBarPopupViewModel create();

        @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory.ScreenRecording, com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
        LargeScreenStopRecordingPopupViewModel2 create();
    }

    public LargeScreenStopRecordingPopupViewModel2(ScreenRecordingServiceInteractor screenRecordingServiceInteractor, ScreenCaptureUiInteractor screenCaptureUiInteractor) {
        this.screenRecordingServiceInteractor = screenRecordingServiceInteractor;
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
    }

    public final void onStopButtonTapped() {
        this.screenRecordingServiceInteractor.stopRecording(1);
        this.screenCaptureUiInteractor.hide(ScreenCaptureType.RECORD);
    }
}
