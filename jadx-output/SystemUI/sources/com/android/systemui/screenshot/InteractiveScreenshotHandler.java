package com.android.systemui.screenshot;

import android.view.Display;
import com.android.systemui.screenshot.TakeScreenshotService;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface InteractiveScreenshotHandler extends ScreenshotHandler {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        InteractiveScreenshotHandler create(Display display);
    }

    Display getDisplay();

    @Override // com.android.systemui.screenshot.ScreenshotHandler
    /* synthetic */ void handleScreenshot(ScreenshotData screenshotData, Consumer consumer, TakeScreenshotService.RequestCallback requestCallback);

    void requestDismissal(ScreenshotEvent screenshotEvent);
}
