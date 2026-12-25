package com.android.systemui.screencapture.common;

import com.android.systemui.screencapture.common.ScreenCaptureUiComponent;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureOverlayStateInteractor;
import com.android.systemui.screencapture.ui.ScreenCaptureOverlayUi;
import com.android.systemui.screencapture.ui.ScreenCaptureUiDialogFactory;
import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ScreenCaptureComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Builder {
        ScreenCaptureComponent build();

        Builder setParameters(ScreenCaptureUiParameters screenCaptureUiParameters);

        Builder setScope(CoroutineScope coroutineScope);
    }

    CoroutineScope coroutineScope();

    ScreenCaptureOverlayStateInteractor screenCaptureOverlayStateInteractor();

    Set<ScreenCaptureReleasable> screenCaptureReleasableSet();

    Set<ScreenCaptureStartable> screenCaptureStartableSet();

    ScreenCaptureUiDialogFactory screenCaptureUiDialogFactory();

    ScreenCaptureOverlayUi screenRecordOverlayUi();

    Map<ScreenCaptureType, ScreenCaptureUiComponent.Builder> uiComponentBuilders();
}
