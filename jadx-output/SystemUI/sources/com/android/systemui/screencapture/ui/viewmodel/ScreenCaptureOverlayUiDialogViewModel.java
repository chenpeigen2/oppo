package com.android.systemui.screencapture.ui.viewmodel;

import android.view.MotionEvent;
import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureOverlayUiDialogViewModel extends HydratedActivatable {
    private final ScreenCaptureUiInteractor screenCaptureUiInteractor;
    private final State shouldHideScreenCaptureUi$delegate;

    public ScreenCaptureOverlayUiDialogViewModel(ScreenCaptureUiInteractor screenCaptureUiInteractor, ScreenRecordingServiceInteractor screenRecordingServiceInteractor) {
        super(3, null, false);
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
        StateFlow status = screenRecordingServiceInteractor.getStatus();
        ScreenCaptureOverlayUiDialogViewModel$special$$inlined$map$1 screenCaptureOverlayUiDialogViewModel$special$$inlined$map$1 = new ScreenCaptureOverlayUiDialogViewModel$special$$inlined$map$1();
        screenCaptureOverlayUiDialogViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = status;
        VarHandle.storeStoreFence();
        this.shouldHideScreenCaptureUi$delegate = hydratedStateOf(screenCaptureOverlayUiDialogViewModel$special$$inlined$map$1, "ScreenCaptureOverlayUiDialogViewModel#shouldHideScreenCaptureUi", Boolean.FALSE);
    }

    private final boolean getShouldHideScreenCaptureUi() {
        return ((Boolean) this.shouldHideScreenCaptureUi$delegate.getValue()).booleanValue();
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 4 || !getShouldHideScreenCaptureUi()) {
            return false;
        }
        this.screenCaptureUiInteractor.hide(ScreenCaptureType.RECORD);
        return true;
    }
}
