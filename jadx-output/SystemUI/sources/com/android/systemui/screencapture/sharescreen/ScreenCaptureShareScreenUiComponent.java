package com.android.systemui.screencapture.sharescreen;

import android.view.Display;
import android.view.Window;
import androidx.compose.animation.core.Transition;
import com.android.systemui.screencapture.common.ScreenCaptureUiComponent;
import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;
import com.android.systemui.screencapture.sharescreen.domain.interactor.ShareScreenUiInteractor;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ScreenCaptureShareScreenUiComponent extends ScreenCaptureUiComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Builder extends ScreenCaptureUiComponent.Builder {
        @Override // com.android.systemui.screencapture.common.ScreenCaptureUiComponent.Builder
        /* synthetic */ ScreenCaptureUiComponent build();

        @Override // com.android.systemui.screencapture.common.ScreenCaptureUiComponent.Builder
        ScreenCaptureShareScreenUiComponent build();

        @Override // com.android.systemui.screencapture.common.ScreenCaptureUiComponent.Builder
        /* synthetic */ ScreenCaptureUiComponent.Builder setDisplay(Display display);

        @Override // com.android.systemui.screencapture.common.ScreenCaptureUiComponent.Builder
        /* synthetic */ ScreenCaptureUiComponent.Builder setScope(CoroutineScope coroutineScope);

        @Override // com.android.systemui.screencapture.common.ScreenCaptureUiComponent.Builder
        /* synthetic */ ScreenCaptureUiComponent.Builder setVisibilityTransition(Transition transition);

        @Override // com.android.systemui.screencapture.common.ScreenCaptureUiComponent.Builder
        /* synthetic */ ScreenCaptureUiComponent.Builder setWindow(Window window);
    }

    @Override // com.android.systemui.screencapture.common.ScreenCaptureUiComponent
    /* synthetic */ ScreenCaptureContent getScreenCaptureContent();

    ShareScreenUiInteractor getShareScreenUiInteractor();
}
