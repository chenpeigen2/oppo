package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureMarkupInteractor;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor;
import java.util.List;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordDetailsColorPickerViewModel extends HydratedActivatable implements DrawableLoaderViewModel {
    private final List<Integer> availableCameraColors;
    private final List<Integer> availableMarkupColors;
    private final State cameraColor$delegate;
    private final ScreenRecordCameraInteractor cameraInteractor;
    private final DrawableLoaderViewModel drawableLoaderViewModel;
    private final State markupColor$delegate;
    private final ScreenCaptureMarkupInteractor markupInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        RecordDetailsColorPickerViewModel create();
    }

    public RecordDetailsColorPickerViewModel(DrawableLoaderViewModel drawableLoaderViewModel, ScreenCaptureMarkupInteractor screenCaptureMarkupInteractor, ScreenRecordCameraInteractor screenRecordCameraInteractor) {
        super(3, null, false);
        this.drawableLoaderViewModel = drawableLoaderViewModel;
        this.markupInteractor = screenCaptureMarkupInteractor;
        this.cameraInteractor = screenRecordCameraInteractor;
        this.availableMarkupColors = screenCaptureMarkupInteractor.getAvailableColors();
        this.markupColor$delegate = hydratedStateOf(screenCaptureMarkupInteractor.getColor(), "RecordDetailsMarkupColorPickerViewModel#markupColor");
        this.availableCameraColors = screenRecordCameraInteractor.getCameraBackgroundColors();
        this.cameraColor$delegate = hydratedStateOf(screenRecordCameraInteractor.getCameraBackground(), "RecordDetailsMarkupColorPickerViewModel#cameraColor");
    }

    public final List<Integer> getAvailableCameraColors() {
        return this.availableCameraColors;
    }

    public final List<Integer> getAvailableMarkupColors() {
        return this.availableMarkupColors;
    }

    public final int getCameraColor() {
        return ((Number) this.cameraColor$delegate.getValue()).intValue();
    }

    public final int getMarkupColor() {
        return ((Number) this.markupColor$delegate.getValue()).intValue();
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel
    public Object loadDrawable(Context context, int i, Continuation continuation) {
        return this.drawableLoaderViewModel.loadDrawable(context, i, continuation);
    }

    public final void onCameraColorClicked(int i) {
        ScreenRecordCameraInteractor screenRecordCameraInteractor = this.cameraInteractor;
        if (i == getCameraColor()) {
            i = 0;
        }
        screenRecordCameraInteractor.setBackgroundColor(i);
    }

    public final void setMarkupColor(int i) {
        this.markupInteractor.setColor(i);
    }
}
