package com.android.systemui.screenshot;

import android.net.Uri;
import com.android.systemui.screenshot.TakeScreenshotService;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ScreenshotHandler {
    void handleScreenshot(ScreenshotData screenshotData, Consumer<Uri> consumer, TakeScreenshotService.RequestCallback requestCallback);
}
