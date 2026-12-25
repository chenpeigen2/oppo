package com.android.systemui.screencapture.common;

import android.view.Display;
import android.view.Window;
import androidx.compose.animation.core.Transition;
import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ScreenCaptureUiComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Builder {
        ScreenCaptureUiComponent build();

        Builder setDisplay(Display display);

        Builder setScope(CoroutineScope coroutineScope);

        Builder setVisibilityTransition(Transition transition);

        Builder setWindow(Window window);
    }

    ScreenCaptureContent getScreenCaptureContent();
}
